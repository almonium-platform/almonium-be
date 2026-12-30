package com.almonium.learning.almo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.util.List;

/** Only confirmed notes live here. A stale editor cannot restore something the learner has forgotten. */
public record AlmoMemory(
        @NotNull @PositiveOrZero Long revision,
        @NotNull Boolean enabled,
        @NotNull @Size(max = MAX_NOTES) List<@NotBlank @Size(max = MAX_LENGTH) String> notes) {
    public static final int MAX_NOTES = 8;
    public static final int MAX_LENGTH = 140;
    public static final AlmoMemory EMPTY = new AlmoMemory(0L, true, List.of());

    public boolean canSuggest() {
        return enabled && notes.size() < MAX_NOTES;
    }
}
