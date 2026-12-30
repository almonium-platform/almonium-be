package com.almonium.learning.daily.dto;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public final class DailyRead {
    private DailyRead() {}

    public record Issue(UUID id, LocalDate day, boolean bookmarked, Passage passage) {}

    public record Passage(
            String title,
            CEFR level,
            String interest,
            boolean queueRequested,
            List<String> paragraphs,
            List<String> words) {}

    public record Summary(UUID id, LocalDate day, String title, boolean bookmarked) {}

    public record Shelf(LocalDate day, CEFR level, List<String> interests, int candidates, Issue today) {}

    public record History(List<Summary> items, boolean more) {}

    public record Candidate(String entry, String meaning) {}

    public record Usage(String model, long requests, long input, long output) {}
}
