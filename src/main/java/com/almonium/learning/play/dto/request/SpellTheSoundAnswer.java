package com.almonium.learning.play.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * A word's last attempt. {@code secondTry} when the first was wrong; {@code hints} names the hints that cost a grade
 * ({@code hear}, {@code ipa}, {@code meaning}): hearing the word in By ear, or its free homophone meaning, is not one.
 */
public record SpellTheSoundAnswer(
        @NotNull @Size(max = 200) String answer,
        boolean secondTry,
        @Size(max = 3) List<@Size(max = 16) String> hints) {}
