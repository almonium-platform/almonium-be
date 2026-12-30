package com.almonium.learning.review.service;

import static com.almonium.analyzer.translator.model.enums.Language.EN;
import static com.almonium.card.core.model.enums.LearningIntent.PRODUCE;
import static com.almonium.card.core.model.enums.LearningIntent.UNDERSTAND;
import static java.time.temporal.ChronoUnit.DAYS;
import static java.time.temporal.ChronoUnit.MINUTES;

import com.almonium.card.core.model.entity.Example;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.repository.ExampleRepository;
import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.learning.review.dto.ReviewAnswerRequest;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.repository.LearnerRepository;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnglishReviewSeedService {
    private final LearnerRepository learners;
    private final LearningItemRepository items;
    private final ExampleRepository examples;
    private final ReviewService reviews;

    public record Result(int added, int skipped, int reviews) {}

    private record Sample(String entry, String meaning, String sentence) {
        static Sample parse(String row) {
            String[] fields = row.split("\t");
            return new Sample(fields[0], fields[1], fields[2]);
        }
    }

    private record Round(Instant at, boolean reveal, boolean hint) {
        Round(Instant at) {
            this(at, false, false);
        }
    }

    // Each column takes one word from every topic through the same sessions.
    private List<List<Round>> histories(Instant now) {
        Round first = new Round(now.minus(80, DAYS));
        Round second = new Round(first.at().plus(15, MINUTES));
        Round third = new Round(now.minus(73, DAYS));
        Round fourth = new Round(now.minus(40, DAYS));
        List<Round> stuck = List.of(
                new Round(now.minus(5, DAYS), true, false),
                new Round(now.minus(4, DAYS), true, false),
                new Round(now.minus(3, DAYS), true, false),
                new Round(now.minus(1, DAYS), true, false));
        return List.of(
                List.of(), // new
                List.of(new Round(now.minus(45, MINUTES))), // learning
                List.of(new Round(now.minus(30, MINUTES), false, true)), // hinted
                List.of(first, second), // overdue
                List.of(first, second, third, new Round(now.minus(2, DAYS))), // established
                List.of(first, second, third, fourth, new Round(now.minus(1, DAYS))), // long interval
                List.of(first, second, new Round(now.minus(2, DAYS), true, false)), // relearning
                stuck); // leeches
    }

    @Transactional
    public Result seed(UUID userId, UUID operatorId) {
        Learner learner = learners.findForUpdateByUserIdAndLanguage(userId, EN)
                .filter(Learner::isActive)
                .orElseThrow(() -> new BadUserRequestActionException(
                        "Make English active on this account before adding sample reviews."));
        var words = samples();
        var existing =
                items
                        .findAllByOwnerAndNormalizedFormIn(
                                learner, words.stream().map(Sample::entry).toList())
                        .stream()
                        .map(LearningItem::getNormalizedForm)
                        .toList();
        Instant now = Instant.now();
        var histories = histories(now);
        int added = 0;
        int events = 0;
        for (int column = 0; column < histories.size(); column++) {
            // Leave time for the previous group to finish even when two histories start on the same day.
            int offset = column * 2;
            var rounds = histories.get(column).stream()
                    .map(round -> new Round(round.at().plus(offset, MINUTES), round.reveal(), round.hint()))
                    .toList();
            Instant saved = rounds.isEmpty() ? now : rounds.getFirst().at().minus(5, MINUTES);
            List<LearningItem> group = new ArrayList<>();
            for (int i = column; i < words.size(); i += histories.size()) {
                var word = words.get(i);
                if (!existing.contains(word.entry())) {
                    group.add(addWord(learner, word, saved, i / histories.size() % 2 == 0));
                }
            }
            if (group.isEmpty()) continue;
            added += group.size();
            for (var round : rounds) {
                replay(learner, group, round);
                events += group.size();
            }
        }
        log.info(
                "Operator {} seeded {} English items and {} reviews for {}",
                operatorId,
                added,
                events,
                learner.getUser().getId());
        return new Result(added, words.size() - added, events);
    }

    private LearningItem addWord(Learner learner, Sample word, Instant saved, boolean produce) {
        LearningItem item = items.save(LearningItem.builder()
                .owner(learner)
                .legacyOwnerId(learner.getUser().getId())
                .language(EN)
                .entry(word.entry())
                .normalizedForm(word.entry())
                .lemma(word.entry())
                .selectedSense(word.meaning())
                .sourceContext(word.sentence())
                .learningIntents(new HashSet<>(List.of(produce ? PRODUCE : UNDERSTAND)))
                .dueAt(saved)
                .build());
        // The auditing listener stamped it at persist time. Its first review must follow the save.
        item.setCreatedAt(saved);
        examples.save(Example.builder().card(item).example(word.sentence()).build());
        return item;
    }

    private void replay(Learner learner, List<LearningItem> group, Round round) {
        var user = learner.getUser();
        var session = reviews.openSession(user, EN, group, round.at(), group.size());
        for (int i = 0; i < group.size(); i++) {
            var prompt = session.items().get(i);
            var item = group.get(i);
            String answer = prompt.intent() == PRODUCE ? item.getEntry() : item.getSelectedSense();
            var request = new ReviewAnswerRequest(
                    prompt.promptId(),
                    round.reveal() ? "" : answer,
                    round.hint() ? List.of("LETTERS") : List.of(),
                    round.reveal());
            reviews.answerAt(
                    user, session.sessionId(), item.getId(), request, round.at().plusSeconds(10L * (i + 1)));
        }
    }

    private List<Sample> samples() {
        try {
            return new ClassPathResource("review/english-samples.tsv")
                    .getContentAsString(StandardCharsets.UTF_8)
                    .lines()
                    .map(Sample::parse)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
