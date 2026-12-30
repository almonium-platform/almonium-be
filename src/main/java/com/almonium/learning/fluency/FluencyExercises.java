package com.almonium.learning.fluency;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.fluency.FluencyService.Exercise;
import com.almonium.learning.fluency.FluencyService.Prompts;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/** Only generic exercises are shared. No learner text, feedback or account data goes into a batch. */
final class FluencyExercises {
    record Profile(Language target, Language bridge, CEFR level, String instructions) {}

    private record Reader(UUID id, Profile profile) {}

    private record Batch(Profile profile, LocalDate day, int number) {}

    private final Cache<Reader, AtomicInteger> positions = CacheBuilder.newBuilder()
            .maximumSize(10000)
            .expireAfterAccess(Duration.ofDays(7))
            .build();
    private final Cache<Batch, CompletableFuture<Prompts>> ready = CacheBuilder.newBuilder()
            .maximumSize(2000)
            .expireAfterWrite(Duration.ofHours(24))
            .build();

    Prompts next(UUID id, Profile profile, Supplier<Prompts> write) {
        int index = positions
                .asMap()
                .computeIfAbsent(new Reader(id, profile), ignored -> new AtomicInteger())
                .getAndIncrement();
        LocalDate day = LocalDate.now(ZoneOffset.UTC);
        Prompts current = index == 0 ? starter(profile) : null;
        if (current == null) {
            try {
                current = prepare(new Batch(profile, day, index), write).join();
            } catch (CompletionException e) {
                if (e.getCause() instanceof RuntimeException cause) throw cause;
                throw e;
            }
        }
        // Start just one set ahead, while the reader is working through the current three.
        prepare(new Batch(profile, day, index + 1), write);
        return current;
    }

    private CompletableFuture<Prompts> prepare(Batch key, Supplier<Prompts> write) {
        var previous = ready.getIfPresent(key);
        if (previous != null && previous.isCompletedExceptionally())
            ready.asMap().remove(key, previous);
        return ready.asMap()
                .computeIfAbsent(key, ignored -> CompletableFuture.supplyAsync(write, Thread::startVirtualThread));
    }

    // The first visit has no previous exercise to hide generation behind.
    private static Prompts starter(Profile profile) {
        if (profile.target() != Language.EN || (profile.bridge() != Language.UK && profile.bridge() != Language.EN))
            return null;
        boolean uk = profile.bridge() == Language.UK;
        return new Prompts(
                switch (profile.level()) {
                    case A1 ->
                        List.of(
                                new Exercise(
                                        uk ? "Де моя сумка?" : "I can’t find my bag. Ask where it is.",
                                        "Where’s my bag?"),
                                new Exercise(uk ? "Я люблю чай." : "Say you like tea.", "I like tea."),
                                new Exercise(uk ? "Мені холодно." : "Say you feel cold.", "I’m cold."));
                    case A2 ->
                        List.of(
                                new Exercise(uk ? "Можна сісти тут?" : "Ask if this seat is free.", "Can I sit here?"),
                                new Exercise(
                                        uk ? "Ми щойно повернулися додому." : "Say you got home a moment ago.",
                                        "We just got home."),
                                new Exercise(
                                        uk ? "Зустріньмося о шостій." : "Suggest meeting at six.",
                                        "Let’s meet at six."));
                    case B1 ->
                        List.of(
                                new Exercise(
                                        uk ? "Можеш мене підвезти?" : "Ask a friend to take you in their car.",
                                        "Can you give me a lift?"),
                                new Exercise(
                                        uk ? "Вибач, я трохи запізнююся." : "Apologise for being a little late.",
                                        "Sorry, I’m running a bit late."),
                                new Exercise(
                                        uk ? "Я напишу тобі, коли приїду." : "Promise to send a message on arrival.",
                                        "I’ll text you when I get there."));
                    case B2 ->
                        List.of(
                                new Exercise(
                                        uk
                                                ? "Може, якось разом пообідаємо?"
                                                : "Suggest a casual lunch together without setting a date.",
                                        "Want to grab lunch sometime?"),
                                new Exercise(
                                        uk
                                                ? "Я б із радістю, але вже маю плани."
                                                : "Decline warmly because you already have plans.",
                                        "I’d love to, but I’ve already got plans."),
                                new Exercise(
                                        uk ? "Давай вирішимо на місці." : "Suggest deciding as things unfold.",
                                        "Let’s play it by ear."));
                    case C1 ->
                        List.of(
                                new Exercise(
                                        uk
                                                ? "Можна я поділюся з тобою однією ідеєю?"
                                                : "Ask someone informally for their thoughts on an idea.",
                                        "Could I run an idea by you?"),
                                new Exercise(
                                        uk
                                                ? "Я розумію твою думку, але маю певні сумніви."
                                                : "Acknowledge their point while expressing reservations.",
                                        "I see where you’re coming from, but I have my doubts."),
                                new Exercise(
                                        uk
                                                ? "Ми випустили з уваги головне."
                                                : "Say the discussion has drifted away from what matters.",
                                        "We’ve lost sight of the main issue."));
                    case C2 ->
                        List.of(
                                new Exercise(
                                        uk
                                                ? "Чи не забагато ми в цьому вбачаємо?"
                                                : "Gently question whether the group is overinterpreting the evidence.",
                                        "Might we be reading too much into this?"),
                                new Exercise(
                                        uk
                                                ? "Його мовчання аж ніяк не означало згоди."
                                                : "Stress that his silence could hardly be taken as assent.",
                                        "His silence was a far cry from an endorsement."),
                                new Exercise(
                                        uk
                                                ? "Це, м’яко кажучи, несподівано."
                                                : "Convey surprise through understatement.",
                                        "That’s unexpected, to put it mildly."));
                });
    }
}
