package com.almonium.analyzer.analyzer.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DiscoverFrequencyResponseTest {
    @ParameterizedTest
    @CsvSource({
        "7.73, 100, Very common",
        "5.00, 75, Very common",
        "4.31, 58, Common",
        "4.00, 50, Common",
        "3.00, 25, Less common",
        "2.87, 22, Rare",
        "2.00, 1, Rare",
        "1.99, 0, Super rare",
        "1.04, 0, Super rare"
    })
    void namesEachStepOfZipf(double zipf, int score, String band) {
        var frequency = of(word("word", zipf));

        assertThat(frequency.score()).isEqualTo(score);
        assertThat(frequency.band()).isEqualTo(band);
    }

    @Test
    void takesTheMostCommonOfTheWordsAnEntryHolds() {
        assertThat(of(word("word", null), word("word", 3.1), word("word", 5.2)).provenance())
                .isEqualTo("wordfreq · Zipf 5.2");
    }

    @Test
    void claimsNothingWithoutAMeasure() {
        assertThat(of()).isNull();
        assertThat(of(word("word", null))).isNull();
        assertThat(of(word("word", 0.0))).isNull();
        assertThat(of(word("phrase", 5.0))).isNull();
    }

    private static DiscoverFrequencyResponse of(LexemeView... lexemes) {
        return DiscoverFrequencyResponse.of(new LexiconEntryResponse("en", "text", Arrays.asList(lexemes)));
    }

    private static LexemeView word(String kind, Double zipf) {
        return new LexemeView(
                null, "text", "text", "NOUN", 1, kind, null, null, null, null, zipf, null, null, List.of(), List.of(),
                List.of(), List.of(), List.of(), List.of(), null, null);
    }
}
