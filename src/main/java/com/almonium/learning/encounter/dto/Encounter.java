package com.almonium.learning.encounter.dto;

import com.almonium.analyzer.translator.model.enums.Language;
import jakarta.validation.constraints.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public final class Encounter {
    private Encounter() {}

    public enum Source {
        DISCOVER,
        READER,
        ALMO
    }

    public enum Kind {
        DISPLAYED,
        INSPECTED,
        TRANSLATED
    }

    /** Only observations can come from the client. Saves and grades have their own authoritative records. */
    public record Observation(
            @NotNull Language language,
            @NotNull Source source,
            @NotNull Kind kind,
            @NotEmpty @Size(max = 50) List<@NotBlank @Size(max = 255) String> entries,
            @Size(max = 2000) String context,
            @Size(max = 500) String bookTitle,
            @PositiveOrZero Integer chapter,
            UUID visit) {}

    public record Event(
            UUID id,
            Instant at,
            String entry,
            String source,
            String kind,
            String context,
            String bookTitle,
            Integer chapter,
            String outcome,
            String intent,
            String confusedWith) {}

    public record Page(List<Event> events, boolean more) {}
}
