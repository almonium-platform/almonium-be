package com.almonium.learning.almo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.util.List;

/** The language's notes and pause switch, plus personal notes shared by the account. */
public record AlmoMemory(
        @NotNull @PositiveOrZero Long revision,
        @NotNull Boolean enabled,
        @NotNull @Size(max = MAX_NOTES) List<@NotBlank @Size(max = MAX_LENGTH) String> notes,
        @NotNull @PositiveOrZero Long personalRevision,
        @NotNull @Size(max = MAX_NOTES) List<@NotBlank @Size(max = MAX_LENGTH) String> personalNotes) {
    public static final int MAX_NOTES = 8;
    public static final int MAX_LENGTH = 140;
    public static final AlmoMemory EMPTY = new AlmoMemory(0L, true, List.of(), 0L, List.of());

    public boolean canSuggest() {
        return enabled && (notes.size() < MAX_NOTES || personalNotes.size() < MAX_NOTES);
    }
}
