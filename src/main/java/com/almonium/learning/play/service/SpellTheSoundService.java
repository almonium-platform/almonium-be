package com.almonium.learning.play.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.analyzer.translator.model.enums.LanguageVariety;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.model.enums.LearningIntent;
import com.almonium.card.core.model.enums.LearningItemType;
import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.Dictionary.WordDetail;
import com.almonium.learning.play.dto.request.SpellTheSoundAnswer;
import com.almonium.learning.play.dto.response.SpellTheSoundGrade;
import com.almonium.learning.play.dto.response.SpellTheSoundRound;
import com.almonium.learning.play.dto.response.SpellTheSoundStatus;
import com.almonium.learning.play.dto.response.SpellTheSoundWord;
import com.almonium.learning.play.spelling.SoundSpellingIndex;
import com.almonium.learning.play.spelling.SoundSpellingIndex.Word;
import com.almonium.learning.play.spelling.SpellingAligner;
import com.almonium.learning.review.model.ReviewOutcome;
import com.almonium.learning.review.model.ReviewPromptType;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Spell the sound (design T): a deck word shown as its IPA, or played, and the learner types the spelling. A round
 * asks the deck words whose spelling departs from their sound, due words first and the furthest departures first
 * within each, ten at most; a learner with fewer than ten is told how many more to save (T5) rather than padded with
 * words from outside the deck. Each answer is graded the way review grades it and moves the word's schedule.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SpellTheSoundService {
    public static final int ROUND_SIZE = 10;
    private static final Set<String> HINTS = Set.of("hear", "ipa", "meaning");
    private static final String CLIP_PATH = "/public/lexicon/clips/";
    /** The varieties the lexicon transcribes, per language; a learner's other variety reads the first one. */
    private static final Map<String, List<String>> LEXICON_VARIETIES = Map.of("en", List.of("en-GB", "en-US"));

    private final LearnerFinder learnerFinder;
    private final LearningItemRepository learningItemRepository;
    private final SoundSpellingIndex index;
    private final Dictionary dictionary;
    private final ReviewService reviewService;

    public SpellTheSoundStatus status(User user, Language language) {
        String lexiconLanguage = lexiconLanguage(language);
        if (!SpellingAligner.supports(lexiconLanguage)) {
            return new SpellTheSoundStatus(false, null, 0, ROUND_SIZE);
        }
        Learner learner = learnerFinder.findLearner(user, language);
        String variety = variety(learner, lexiconLanguage);
        int words = candidates(learner, lexiconLanguage, variety).size();
        return new SpellTheSoundStatus(true, variety, words, ROUND_SIZE);
    }

    public SpellTheSoundRound round(User user, Language language) {
        String lexiconLanguage = lexiconLanguage(language);
        if (!SpellingAligner.supports(lexiconLanguage)) {
            return new SpellTheSoundRound(null, List.of());
        }
        Learner learner = learnerFinder.findLearner(user, language);
        String variety = variety(learner, lexiconLanguage);
        List<SpellTheSoundWord> words = new ArrayList<>();
        Set<String> asked = new HashSet<>();
        for (Candidate candidate : candidates(learner, lexiconLanguage, variety)) {
            if (words.size() == ROUND_SIZE) {
                break;
            }
            List<String> homophones =
                    index.homophones(lexiconLanguage, variety, candidate.word().lemma());
            // Of two homophones both in the deck, only the first (the due one, when one is) is asked.
            if (asked.contains(candidate.word().lemma()) || homophones.stream().anyMatch(asked::contains)) {
                continue;
            }
            Optional<WordDetail> detail = dictionary.detail(
                    lexiconLanguage,
                    variety,
                    candidate.word().lemma(),
                    candidate.item().getSenseKey());
            if (detail.isEmpty()) {
                continue;
            }
            asked.add(candidate.word().lemma());
            words.add(word(candidate, detail.get(), homophones, lexiconLanguage));
        }
        return new SpellTheSoundRound(variety, words);
    }

    @Transactional
    public SpellTheSoundGrade answer(User user, UUID itemId, SpellTheSoundAnswer request) {
        LearningItem item = learningItemRepository
                .findByIdAndOwnerUserId(itemId, user.getId())
                .orElseThrow(() -> new EntityNotFoundException("Learning item not found"));
        String lexiconLanguage = lexiconLanguage(item.getLanguage());
        String lemma = lemma(item);
        String variety = variety(item.getOwner(), lexiconLanguage);
        List<String> accepted = dictionary
                .detail(lexiconLanguage, variety, lemma, item.getSenseKey())
                .map(detail -> accepted(detail))
                .orElse(List.of(lemma));
        List<String> hints = Optional.ofNullable(request.hints()).orElseGet(List::of).stream()
                .filter(HINTS::contains)
                .distinct()
                .toList();
        boolean right = matches(request.answer(), accepted);
        ReviewOutcome outcome = !right
                ? ReviewOutcome.INCORRECT
                : request.secondTry() || !hints.isEmpty() ? ReviewOutcome.RECOVERED_WITH_HINT : ReviewOutcome.CORRECT;
        List<String> recorded = new ArrayList<>(hints);
        if (request.secondTry()) {
            recorded.add("second-try");
        }
        Instant due = reviewService.recordGameAnswer(
                user,
                item,
                LearningIntent.PRODUCE,
                ReviewPromptType.SPELL_FROM_SOUND,
                request.answer().trim(),
                accepted.getFirst(),
                outcome,
                recorded);
        String grade =
                switch (outcome) {
                    case CORRECT -> "GOOD";
                    case RECOVERED_WITH_HINT -> "HARD";
                    default -> "AGAIN";
                };
        return new SpellTheSoundGrade(grade, right, due);
    }

    /**
     * Case and outer spaces are ignored; diacritics, hyphens and apostrophes are the spelling, so they count. Any
     * accepted spelling of the word counts (colour, color).
     */
    static boolean matches(String answer, List<String> accepted) {
        String typed = answer == null ? "" : answer.strip().toLowerCase(Locale.ROOT);
        return !typed.isEmpty()
                && accepted.stream()
                        .anyMatch(spelling -> spelling.toLowerCase(Locale.ROOT).equals(typed));
    }

    private record Candidate(LearningItem item, Word word, boolean due) {}

    /** The deck words a round may ask: aligned, departing from their sound, due first, furthest first. */
    private List<Candidate> candidates(Learner learner, String lexiconLanguage, String variety) {
        Instant now = Instant.now();
        Set<String> seen = new HashSet<>();
        return learningItemRepository.findAllByOwnerAndLanguage(learner, learner.getLanguage()).stream()
                .filter(item -> item.getItemType() == LearningItemType.WORD && !item.isLeech())
                .sorted(Comparator.comparing(LearningItem::getDueAt, Comparator.nullsFirst(Comparator.naturalOrder())))
                .map(item -> index.word(lexiconLanguage, variety, lemma(item))
                        .filter(word -> word.departure() > 0)
                        .map(word -> new Candidate(
                                item,
                                word,
                                item.getDueAt() == null || !item.getDueAt().isAfter(now)))
                        .orElse(null))
                .filter(candidate ->
                        candidate != null && seen.add(candidate.word().lemma()))
                .sorted(Comparator.comparing((Candidate candidate) -> !candidate.due())
                        .thenComparing(candidate -> -candidate.word().departure()))
                .toList();
    }

    private SpellTheSoundWord word(
            Candidate candidate, WordDetail detail, List<String> homophones, String lexiconLanguage) {
        LearningItem item = candidate.item();
        List<String> accepted = accepted(detail);
        List<SpellTheSoundWord.Homophone> alike = homophones.stream()
                .filter(other -> accepted.stream().noneMatch(other::equalsIgnoreCase))
                .limit(3)
                .map(other -> new SpellTheSoundWord.Homophone(
                        other, dictionary.definition(lexiconLanguage, other).orElse(null)))
                .toList();
        boolean hasContext = item.getSourceContext() != null
                && item.getEntry() != null
                && item.getSourceContext()
                        .toLowerCase(Locale.ROOT)
                        .contains(item.getEntry().toLowerCase(Locale.ROOT));
        return new SpellTheSoundWord(
                item.getId(),
                display(candidate.word().ipa()),
                detail.clipId() == null ? null : CLIP_PATH + detail.clipId(),
                detail.pos(),
                detail.definition(),
                accepted,
                candidate.word().cells().stream()
                        .map(cell -> new SpellTheSoundWord.Cell(cell.letters(), cell.sound(), cell.unusual()))
                        .toList(),
                hasContext ? item.getSourceContext() : null,
                hasContext ? item.getEntry() : null,
                hasContext ? item.getSourceBookTitle() : null,
                hasContext ? item.getSourceChapter() : null,
                hasContext ? item.getSourcePlace() : null,
                alike);
    }

    /** The lemma first, then its other spellings, each once. */
    private static List<String> accepted(WordDetail detail) {
        Set<String> spellings = new LinkedHashSet<>();
        spellings.add(detail.lemma());
        spellings.addAll(detail.spellings());
        return List.copyOf(spellings);
    }

    /** The transcription as the card shows it: in slashes, stress kept, syllable dots dropped. */
    private static String display(String ipa) {
        return ipa.replace(".", "");
    }

    private static String lemma(LearningItem item) {
        String lemma = item.getLemma() == null || item.getLemma().isBlank() ? item.getEntry() : item.getLemma();
        return lemma == null ? "" : lemma.strip().toLowerCase(Locale.ROOT);
    }

    private static String lexiconLanguage(Language language) {
        return language.name().toLowerCase(Locale.ROOT);
    }

    private static String variety(Learner learner, String lexiconLanguage) {
        List<String> transcribed = LEXICON_VARIETIES.getOrDefault(lexiconLanguage, List.of());
        String chosen = learner.getVariety().map(LanguageVariety::getTag).orElse(null);
        if (chosen != null && transcribed.contains(chosen)) {
            return chosen;
        }
        return transcribed.isEmpty() ? chosen : transcribed.getFirst();
    }
}
