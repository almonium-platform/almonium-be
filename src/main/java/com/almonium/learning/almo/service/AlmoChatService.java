package com.almonium.learning.almo.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.config.properties.AlmoProperties;
import com.almonium.learning.almo.dto.AlmoChatDto;
import com.almonium.learning.almo.dto.AlmoMemory;
import com.almonium.learning.almo.dto.AlmoPreferencesDto;
import com.almonium.learning.almo.dto.AlmoReplyDto;
import com.almonium.learning.almo.model.AlmoPreferences;
import com.almonium.learning.almo.model.AlmoTurn;
import com.almonium.learning.almo.repository.AlmoMemoryStore;
import com.almonium.learning.almo.repository.AlmoQueueRepository;
import com.almonium.learning.almo.repository.AlmoTurnRepository;
import com.almonium.learning.inference.InferenceClient;
import com.almonium.learning.inference.LearnerGuardrails;
import com.almonium.learning.review.model.ConfusionEdge;
import com.almonium.learning.review.repository.ConfusionEdgeRepository;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.LearnerRepository;
import io.getstream.chat.java.models.Message;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * 11: chat with Almo. One channel per target language, and a reply generated on request from the words in
 * the learner's queue. The clients own the sending; this owns the answering, the ceiling and the evidence.
 *
 * <p>No class-level transaction: a turn holds an HTTP call to the model for seconds, and a database connection has no
 * business waiting on it. The saves that need a transaction get one of their own.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class AlmoChatService {
    static final String WORDS_FIELD = "almoWords";
    static final String CONTRAST_FIELD = "almoContrast";
    static final String TRANSLATION_FIELD = "almoTranslation";
    private static final String ASSISTANT = "assistant";
    private static final String LEARNER = "user";

    AlmoAllowanceService allowances;
    LearnerRepository learnerRepository;
    LearnerFinder learnerFinder;
    AlmoQueueRepository queueRepository;
    ConfusionEdgeRepository confusionEdgeRepository;
    AlmoTurnRepository turnRepository;
    AlmoMemoryStore memories;
    AlmoFluency fluency;
    AlmoStreamGateway stream;
    InferenceClient model;
    AlmoPromptBuilder prompts;
    AlmoLanguageCopy copy;
    ReviewService reviewService;
    AlmoProperties properties;
    ObjectMapper objectMapper;

    public AlmoPreferencesDto preferences(User user, Language language) {
        return AlmoPreferencesDto.from(learnerFinder.findActiveLearner(user, language));
    }

    @Transactional
    public AlmoPreferencesDto savePreferences(User user, Language language, AlmoPreferencesDto preferences) {
        var learner = learnerFinder.findActiveLearner(user, language);
        var account = learner.getUser();
        if (preferences.useSharedPersonality()) {
            if (account.getAlmoPersonality() != preferences.sharedPersonality()) {
                throw new ResourceConflictException("Almo’s shared personality changed. Reload before saving.");
            }
            account.setAlmoPersonality(preferences.personality());
        }
        learner.setAlmoPersonalityOverride(!preferences.useSharedPersonality());
        learner.setAlmoPreferences(
                new AlmoPreferences(preferences.personality(), preferences.corrections(), preferences.replyLength()));
        return AlmoPreferencesDto.from(learner);
    }

    /**
     * One channel per active target language, created on demand and idempotent, so a client asks on every load and a
     * new language or a new plan needs no event of its own.
     */
    public List<AlmoChatDto> ensureChats(User user) {
        var allowance = allowances.current(user);

        stream.ensureAlmoUser();
        return learnerRepository.findAllByUserIdOrderByLanguage(user.getId()).stream()
                .filter(Learner::isActive)
                .map(learner -> {
                    Language language = learner.getLanguage();
                    String cid = stream.ensureChannel(user.getId(), language, copy.channelName(language));
                    Optional<String> word = queueRepository.words(learner, Instant.now(), 1).stream()
                            .map(LearningItem::getEntry)
                            .findFirst();
                    return new AlmoChatDto(
                            cid,
                            language,
                            copy.channelName(language),
                            copy.placeholder(language),
                            copy.openers(language, word),
                            allowance);
                })
                .toList();
    }

    /**
     * Answers the learner's message. Keyed by that message, so two clients asking for the same reply buy one.
     */
    @SkipLogging
    public AlmoReplyDto reply(User user, Language language, String userMessageId) {
        return reply(user, language, userMessageId, null, null);
    }

    @SkipLogging
    public AlmoReplyDto reply(
            User user, Language language, String userMessageId, Language bridge, Consumer<String> preview) {
        Optional<AlmoTurn> answered = turnRepository.findByUserMessageId(userMessageId);
        if (answered.isPresent()
                && (!user.getId().equals(answered.get().getUserId())
                        || language != answered.get().getLanguage())) {
            throw new EntityNotFoundException("That message is not in this chat");
        }
        var allowance = allowances.current(user);
        if (answered.isPresent() && answered.get().getReplyMessageId() != null) {
            return new AlmoReplyDto(answered.get().getReplyMessageId(), false, allowance);
        }

        if (allowance.nextReplyAt() != null) {
            return new AlmoReplyDto(null, true, allowance);
        }

        Instant now = Instant.now();
        Learner learner = learnerFinder.findLearner(user, language);
        String channelId = stream.channelId(user.getId(), language);
        List<InferenceClient.Turn> history =
                history(stream.recentMessages(channelId, properties.getHistorySize()), userMessageId, user.getId());

        String learnerText = history.getLast().content();
        boolean redirect = AlmoScope.redirect(learnerText);
        List<LearningItem> queue = redirect
                ? List.of()
                : queueRepository.words(learner, now, properties.getPromptWords()).stream()
                        .filter(item -> LearnerGuardrails.prose(item.getEntry(), 80))
                        .toList();
        List<ConfusionEdge> confusions = queue.isEmpty()
                ? List.of()
                : confusionEdgeRepository.findAllByOwnerAndSourceItemLanguage(user, language).stream()
                        .filter(pair -> queue.contains(pair.getSourceItem()) && queue.contains(pair.getTargetItem()))
                        .limit(12)
                        .toList();

        UUID claim = UUID.randomUUID();
        var existing = allowances.reserve(claim, user.getId(), language, userMessageId, allowance.dailyLimit());
        if (existing.isPresent()) return existing.get();
        String suggestion = null;
        AlmoDraft draft;
        AlmoFluency.Context practice = null;
        String replyId;
        CompletableFuture<Void> typing = CompletableFuture.completedFuture(null);
        try {
            // Send the typing event in parallel with inference. Stop it after the start has settled.
            typing = CompletableFuture.runAsync(() -> stream.typing(channelId, true), Thread::startVirtualThread)
                    .exceptionally(ignored -> null);
            String fallback = copy.redirect(language);
            InferenceClient.Completion completion;
            if (redirect) {
                draft = AlmoDraft.redirect(fallback);
                completion = new InferenceClient.Completion("", "local-redirect", 0, 0);
            } else {
                AlmoMemory memory = memories.read(learner.getId());
                if (memory.enabled()
                        && (!memory.personalNotes().isEmpty() || !memory.notes().isEmpty())) {
                    history.addFirst(new InferenceClient.Turn(
                            "memory",
                            objectMapper.writeValueAsString(
                                    Map.of("personal", memory.personalNotes(), "language", memory.notes()))));
                }
                if (memory.enabled() && learner.isActive()) {
                    practice = fluency.prepare(user.getId(), learner, bridge);
                }
                history.addFirst(
                        prompts.vocabulary(queue, confusions, practice == null ? List.of() : practice.patterns()));
                var system = prompts.system(
                                language,
                                learner.getSelfReportedLevel(),
                                learner.effectiveAlmoPreferences(),
                                memory.canSuggest())
                        + prompts.fluency(practice);
                completion = preview == null
                        ? model.complete(InferenceClient.Job.ALMO_CHAT, userMessageId, system, history)
                        : model.complete(
                                InferenceClient.Job.ALMO_CHAT,
                                userMessageId,
                                system,
                                history,
                                frame -> showReply(frame, preview));
                draft = parse(completion.content(), learnerText, queue, confusions, fallback);
                suggestion = AlmoMemoryService.suggestion(memory, draft, learnerText);
            }
            replyId = stream.sendReply(channelId, userMessageId, draft.reply(), replyFields(draft));
            if (turnRepository.finish(
                            claim,
                            replyId,
                            completion.model(),
                            completion.promptTokens(),
                            completion.completionTokens())
                    != 1) {
                throw new ApiIntegrationException("Almo reply claim expired");
            }
        } catch (RuntimeException e) {
            turnRepository.release(claim);
            throw e;
        } finally {
            typing.join();
            stream.typing(channelId, false);
        }

        if (!"redirect".equals(draft.intent())) {
            recordEvidence(user, queue, draft);
            if (practice != null && draft.mistake() != null) {
                fluency.record(practice, learnerText, history, draft.mistake());
            }
        }

        List<String> learnerSurfaces = draft.learnerWords().stream()
                .map(AlmoDraft.WordUse::surface)
                .distinct()
                .toList();
        if (!learnerSurfaces.isEmpty()) {
            stream.annotateMessage(userMessageId, user.getId(), Map.of(WORDS_FIELD, learnerSurfaces));
        }

        return new AlmoReplyDto(
                replyId, false, allowances.current(user), suggestion, suggestion == null ? null : draft.memoryScope());
    }

    /** The thread up to and including the message being answered; anything the learner typed after it waits its turn. */
    private List<InferenceClient.Turn> history(List<Message> messages, String userMessageId, UUID sender) {
        List<InferenceClient.Turn> turns = new ArrayList<>();
        boolean found = false;
        for (Message message : messages) {
            String text = message.getText();
            var author = message.getUser();
            boolean current = userMessageId.equals(message.getId());
            boolean fromLearner = author != null && sender.toString().equals(author.getId());
            if (current) {
                found = fromLearner && text != null && !text.isBlank();
                if (found) turns.add(new InferenceClient.Turn(LEARNER, text.strip()));
                break;
            }
            if (text == null || text.isBlank() || author == null || AlmoScope.redirect(text)) continue;
            if (fromLearner || stream.almoUserId().equals(author.getId())) {
                turns.add(new InferenceClient.Turn(fromLearner ? LEARNER : ASSISTANT, text.strip()));
            }
        }
        if (!found) {
            throw new EntityNotFoundException("That message is not in this chat");
        }
        int remaining = 8000;
        for (int i = turns.size() - 1; i >= 0; i--) {
            remaining -= turns.get(i).content().length();
            if (remaining < 0 && i < turns.size() - 1) {
                turns.subList(0, i + 1).clear();
                break;
            }
        }
        return turns;
    }

    private static void showReply(JsonNode frame, Consumer<String> preview) {
        var intent = frame.path("intent");
        var reply = frame.path("reply");
        if (intent.isString() && reply.isString() && AlmoDraft.canShow(intent.asString(), reply.asString())) {
            preview.accept(reply.asString().strip());
        }
    }

    private AlmoDraft parse(
            String content, String learnerText, List<LearningItem> queue, List<ConfusionEdge> pairs, String fallback) {
        if (content == null || content.length() > 12000) return AlmoDraft.redirect(fallback);
        try {
            AlmoDraft draft = objectMapper.readValue(content, AlmoDraft.class);
            if (draft != null) return draft.checked(learnerText, queue, pairs, fallback);
        } catch (JacksonException ignored) {
            // Do not log learner text or echo an invalid provider payload into the conversation.
        }
        return AlmoDraft.redirect(fallback);
    }

    private Map<String, Object> replyFields(AlmoDraft draft) {
        Map<String, Object> fields = new HashMap<>();
        List<String> words = draft.replyWords().stream()
                .map(AlmoDraft.WordUse::surface)
                .distinct()
                .toList();
        if (!words.isEmpty()) {
            fields.put(WORDS_FIELD, words);
        }
        if (!draft.contrast().isEmpty()) {
            fields.put(CONTRAST_FIELD, draft.contrast());
        }
        if (!draft.translation().isBlank()) {
            fields.put(TRANSLATION_FIELD, draft.translation());
        }
        return fields;
    }

    /**
     * Production is evidence. A queue word the learner wrote correctly is retrieval without a prompt, and pushes its
     * next review further out than a review pass would; a misused member of a confusion pair writes the pair down.
     * The scheduler update is the half that matters; the client's dotted line is only the visible half.
     */
    private void recordEvidence(User user, List<LearningItem> queue, AlmoDraft draft) {
        Map<String, LearningItem> byEntry = new HashMap<>();
        queue.forEach(item -> byEntry.putIfAbsent(key(item.getEntry()), item));

        List<LearningItem> produced = draft.learnerWords().stream()
                .map(use -> byEntry.get(key(use.entry())))
                .filter(item -> item != null)
                .distinct()
                .toList();

        AlmoDraft.Confusion confusion = draft.confusion();
        LearningItem intended = confusion == null ? null : byEntry.get(key(confusion.intended()));
        LearningItem misused = confusion == null ? null : byEntry.get(key(confusion.misused()));
        if (intended != null && misused != null && !intended.getId().equals(misused.getId())) {
            produced = produced.stream()
                    .filter(item -> !item.getId().equals(intended.getId())
                            && !item.getId().equals(misused.getId()))
                    .toList();
        }

        try {
            if (!produced.isEmpty()) {
                reviewService.recordProduction(produced);
            }
            if (intended != null && misused != null && !intended.getId().equals(misused.getId())) {
                reviewService.recordMisuse(user, intended, misused);
            }
        } catch (RuntimeException e) {
            // The reply is already on screen; losing one scheduler update is cheaper than a failed request for it.
            log.error("Could not record Almo's evidence for user {}: {}", user.getId(), e.getMessage(), e);
        }
    }

    private static String key(String entry) {
        return entry == null ? "" : entry.trim().toLowerCase(Locale.ROOT);
    }
}
