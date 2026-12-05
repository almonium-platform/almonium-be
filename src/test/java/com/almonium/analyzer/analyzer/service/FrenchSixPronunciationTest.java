package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.dto.*;
import com.almonium.analyzer.translator.model.enums.Language;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class FrenchSixPronunciationTest {
    private static final UUID NUM = UUID.randomUUID();
    private final List<DiscoverSenseResponse> senses =
            List.of(new DiscoverSenseResponse(3, NUM, "six", "NUM", null, List.of(), null, null, List.of()));
    private final List<DiscoverPronunciationResponse> readings = List.of("/ˈsi/", "/ˈsiz/", "/ˈsis/").stream()
            .map(ipa -> new DiscoverPronunciationResponse("fr-FR", ipa, null, null, null, null, List.of(3)))
            .toList();

    @ParameterizedTest
    @CsvSource({
        "Six amis.,/ˈsiz/",
        "SIX HEURES,/ˈsiz/",
        "six livres,/ˈsi/",
        "six héros,/ˈsi/",
        "Page six.,/ˈsis/",
        "Six !,/ˈsis/",
        "six,",
        "six arrivent,",
        "six huitièmes,",
        "six amis et six livres,",
        "vingt-six amis,",
        "six-mille,",
        "soixante-six,"
    })
    void selectsOnlyAnEstablishedReading(String passage, String expected) {
        var actual = FrenchSixPronunciation.mark(Language.FR, "six", passage, NUM, senses, readings);
        assertThat(actual.stream()
                        .filter(DiscoverPronunciationResponse::matchesContext)
                        .map(DiscoverPronunciationResponse::ipa)
                        .findFirst()
                        .orElse(null))
                .isEqualTo(expected);
    }

    @Test
    void respectsLanguageSenseAndAmbiguousRecordings() {
        assertThat(FrenchSixPronunciation.mark(Language.EN, "six", "six amis", NUM, senses, readings))
                .isEqualTo(readings);
        assertThat(FrenchSixPronunciation.mark(Language.FR, "six", "six amis", UUID.randomUUID(), senses, readings))
                .isEqualTo(readings);
        var duplicates = List.of(readings.get(1), readings.get(1));
        assertThat(FrenchSixPronunciation.mark(Language.FR, "six", "six amis", null, senses, duplicates))
                .isEqualTo(duplicates);
    }
}
