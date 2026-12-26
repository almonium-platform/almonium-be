package com.almonium.learning.catalog.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

/** The year of first publication the studio found for a catalogue work that has none. */
public record FoundYearRequest(
        @NotNull UUID catalogWorkId,
        @NotNull @Min(1) @Max(9999) Integer publicationYear) {}
