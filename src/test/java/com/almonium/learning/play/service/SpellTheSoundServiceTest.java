package com.almonium.learning.play.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SpellTheSoundServiceTest {

    @Test
    @DisplayName("Ignores case and outer spaces, accepts every spelling, and counts diacritics and hyphens")
    void matches() {
        List<String> colour = List.of("colour", "color");
        assertThat(SpellTheSoundService.matches("  Colour ", colour)).isTrue();
        assertThat(SpellTheSoundService.matches("color", colour)).isTrue();
        assertThat(SpellTheSoundService.matches("collor", colour)).isFalse();
        assertThat(SpellTheSoundService.matches("", colour)).isFalse();
        assertThat(SpellTheSoundService.matches("cafe", List.of("café"))).isFalse();
        assertThat(SpellTheSoundService.matches("email", List.of("e-mail"))).isFalse();
    }
}
