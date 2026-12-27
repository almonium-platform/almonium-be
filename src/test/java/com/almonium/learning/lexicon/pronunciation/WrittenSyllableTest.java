package com.almonium.learning.lexicon.pronunciation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class WrittenSyllableTest {
    @ParameterizedTest
    @CsvSource({
        "stressful,/ˈstɹɛs.fəl/,stress·ful,stress",
        "happy,/ˈhæ.pi/,hap·py,hap",
        "happiness,/ˈhæp.i.nəs/,hap·pi·ness,hap",
        "photograph,/ˈfoʊ.tə.ɡɹæf/,pho·to·graph,pho",
        "photography,/fə.ˈtɒɡ.ɹə.fi/,pho·tog·ra·phy,tog",
        "banana,/bəˈnɑː.nə/,ba·na·na,na",
        "beautiful,/ˈbjuː.tə.fəl/,beau·ti·ful,beau",
        "comfortable,/ˈkʌm.fɚ.tə.bəl/,com·for·ta·ble,com"
    })
    void followsTheSyllablesOfTheReading(String word, String ipa, String divided, String stressed) {
        var parts = WrittenSyllable.of("en", word, ipa);
        assertThat(parts).extracting(WrittenSyllable::text).containsExactly(divided.split("·"));
        assertThat(parts)
                .filteredOn("stress", "primary")
                .extracting(WrittenSyllable::text)
                .containsExactly(stressed);
    }

    @Test
    void preservesCaseAndSecondaryStress() {
        assertThat(WrittenSyllable.of("en", "International", "/ˌɪn.tɚ.ˈnæʃ.ə.nəl/"))
                .containsExactly(
                        new WrittenSyllable("In", "secondary"),
                        new WrittenSyllable("ter", null),
                        new WrittenSyllable("na", "primary"),
                        new WrittenSyllable("tio", null),
                        new WrittenSyllable("nal", null));
    }

    @Test
    void leavesOutUncertainOrUnnecessaryDivisions() {
        assertThat(WrittenSyllable.of("en", "business", "/ˈbɪz.nəs/")).isNull();
        assertThat(WrittenSyllable.of("en", "comfortable", "/ˈkʌmf.tɚ.bəl/")).isNull();
        assertThat(WrittenSyllable.of("en", "hello", null)).isNull();
        assertThat(WrittenSyllable.of("en", "book", "/ˈbʊk/")).isNull();
        assertThat(WrittenSyllable.of("en", "banana", "/bə.nɑː.nə/")).isNull();
        assertThat(WrittenSyllable.of("en", "banana", "/bə.ˈnɑːnə/")).isNull();
        assertThat(WrittenSyllable.of("en", "ice cream", "/ˈaɪs.kɹiːm/")).isNull();
        assertThat(WrittenSyllable.of("de", "Banane", "/ba.ˈnaː.nə/")).isNull();
    }
}
