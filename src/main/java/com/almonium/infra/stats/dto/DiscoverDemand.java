package com.almonium.infra.stats.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record DiscoverDemand(LocalDate today, List<Day> daily, List<Expression> rows, boolean more) {
    public record Day(LocalDate day, String language, long lookups, long misses) {}

    public record Expression(
            String language, String query, long requesters, long misses, String outcome, Instant lastMiss) {}

    public enum Outcome {
        ALL,
        APPROVED,
        INDEX_ONLY,
        ON_DEMAND,
        UNKNOWN,
        SPELLING,
        NAME,
        FRAGMENT,
        UNEXPLAINED,
        SERVED
    }

    public record Filter(int days, String language, Outcome outcome, boolean repeated, int page) {}
}
