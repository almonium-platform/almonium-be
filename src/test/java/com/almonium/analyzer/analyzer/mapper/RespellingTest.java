package com.almonium.analyzer.analyzer.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RespellingTest {
    @Test
    void aTranscriptionIsWrittenOutInTheReadersLettersWithTheStressedSyllableInCapitals() {
        assertThat(Respelling.of("/ʃɪ.ˈbuː.kə/", "en", "uk")).isEqualTo("ши-БУ-ке");
        assertThat(Respelling.of("/kʁwa.ˈsɑ̃/", "fr", "en")).isEqualTo("krwah-SAHN");
        assertThat(Respelling.of("/ˈʃpʁaː.xə/", "DE", "EN")).isEqualTo("SHPRAH-khuh");
        assertThat(Respelling.of("/ru.ˈkɑ/", "uk", "en")).isEqualTo("roo-KAH");
    }

    @Test
    void aWordOfOneSyllableHasNoStressToMark() {
        assertThat(Respelling.of("/bʊk/", "en", "uk")).isEqualTo("бук");
        assertThat(Respelling.of("/ˈxlʲep/", "ru", "en")).isEqualTo("khlyep");
    }

    @Test
    void aSoundIsWrittenByItsPlaceInTheSyllableAndByTheLanguageOfTheWord() {
        // the vowel of "night" alone, at the end of a syllable and before a consonant
        assertThat(Respelling.of("/aɪ.ˈdɪə/", "en", "uk")).isEqualTo("ай-ДІЕ");
        assertThat(Respelling.of("/ˈaɪ/", "de", "en")).isEqualTo("eye");
        assertThat(Respelling.of("/ˈbaɪ/", "de", "en")).isEqualTo("by");
        assertThat(Respelling.of("/ˈnaɪn/", "de", "en")).isEqualTo("nighn");
        // one symbol, two sounds: Russian ч and Polish ć
        assertThat(Respelling.of("/ˈtɕaj/", "ru", "uk")).isEqualTo("чай");
        assertThat(Respelling.of("/ˈtɕɛɕtɕ/", "pl", "uk")).isEqualTo("цєсьць");
        // letters that English spelling would misread where they meet
        assertThat(Respelling.of("/ɟel.ˈmec/", "tr", "en")).isEqualTo("ghel-MEK");
    }

    @Test
    void thereIsNoneForTheReadersOwnLanguageAReaderWithoutATableOrASoundTheTableLacks() {
        assertThat(Respelling.of("/ru.ˈkɑ/", "uk", "uk")).isNull();
        assertThat(Respelling.of("/ˈhaʊs/", "en", "de")).isNull();
        assertThat(Respelling.of("/pɐ.ˈtrʲe.sKʲɪ/", "ru", "en")).isNull();
        assertThat(Respelling.of(null, "en", "uk")).isNull();
        assertThat(Respelling.of("/ˈhaʊs/", "en", null)).isNull();
        assertThat(Respelling.of("//", "en", "uk")).isNull();
    }

    /**
     * Real transcriptions of every written language, each as the rule's first writing (a script the tables were
     * tried with) respelled it: the two must agree to the letter.
     */
    @Test
    void realTranscriptionsOfEveryLanguageAreRespelledAsTheTablesWereTried() throws IOException {
        List<Map<String, String>> cases;
        try (var file = getClass().getResourceAsStream("/respelling/cases.json")) {
            cases = new ObjectMapper().readValue(file, new TypeReference<List<Map<String, String>>>() {});
        }
        assertThat(cases).hasSizeGreaterThan(300);
        assertThat(cases)
                .allSatisfy(each -> assertThat(
                                Respelling.of(each.get("transcription"), each.get("language"), each.get("reader")))
                        .as(
                                "%s (%s) for a reader of %s",
                                each.get("transcription"), each.get("language"), each.get("reader"))
                        .isEqualTo(each.get("respelling")));
    }
}
