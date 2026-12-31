package com.almonium.learning.fluency;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.fluency.FluencyService.Prompts;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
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
    private final Cache<Batch, Prompts> ready = CacheBuilder.newBuilder()
            .maximumSize(2000)
            .expireAfterWrite(Duration.ofHours(24))
            .build();

    Prompts next(UUID id, Profile profile, Supplier<Prompts> write) {
        int index = positions
                .asMap()
                .computeIfAbsent(new Reader(id, profile), ignored -> new AtomicInteger())
                .getAndIncrement();
        LocalDate day = LocalDate.now(ZoneOffset.UTC);
        // Generate only the requested set, including the first after a restart. A failed write is never cached.
        try {
            return ready.get(new Batch(profile, day, index), write::get);
        } catch (ExecutionException | UncheckedExecutionException failure) {
            if (failure.getCause() instanceof RuntimeException cause) throw cause;
            throw new IllegalStateException(failure);
        }
    }
}
