package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.dto.*;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class FrenchSixPronunciationTest {
    private final Dictionary dictionary = mock(Dictionary.class);
    private static final UUID NUM = UUID.randomUUID();
    private final List<DiscoverSenseResponse> senses =
            List.of(new DiscoverSenseResponse(3, NUM, "six", "NUM", null, List.of(), null, null, List.of()));
    private final List<DiscoverPronunciationResponse> readings = List.of("/ˈsi/", "/ˈsiz/", "/ˈsis/").stream()
            .map(ipa -> new DiscoverPronunciationResponse("fr-FR", ipa, null, null, null, null, List.of(3)))
            .toList();

    @ParameterizedTest
    @CsvSource({
        "six à huit,",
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
        var actual = FrenchSixPronunciation.mark(dictionary, Language.FR, "six", passage, NUM, senses, readings);
        assertThat(actual.stream()
                        .filter(DiscoverPronunciationResponse::matchesContext)
                        .map(DiscoverPronunciationResponse::ipa)
                        .findFirst()
                        .orElse(null))
                .isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
        "oranges,orange,ɔ.ʁɑ̃ʒ,,/ˈsiz/",
        "abricots,abricot,a.bʁi.ko,,/ˈsiz/",
        "livres,livre,livʁ,,/ˈsi/",
        "héros,héros,e.ʁo,Cons,/ˈsi/",
        "heures,heure,œʁ,Vowel,/ˈsiz/",
        "hublots,hublot,y.blo,,",
        "yaourts,yaourt,ja.uʁ,,",
        "yaourts,yaourt,ja.uʁ,Cons,/ˈsi/",
        "ouistitis,ouistiti,wis.ti.ti,Cons,/ˈsi/",
        "oies,oie,wa,Vowel,/ˈsiz/",
        "uhlans,uhlan,y.lɑ̃,Cons,/ˈsi/",
        "onzièmes,onzième,ɔ̃.zjɛm,Cons,/ˈsi/",
        "hyènes,hyène,jɛn,Both,"
    })
    void usesWhatTheNounsEntrySaysOfItsStart(
            String surface, String lemma, String ipa, String initial, String expected) {
        var word = noun(lemma, ipa);
        if (initial != null) when(word.grammar()).thenReturn(Map.of("initial", initial));
        when(dictionary.lookup("fr", lemma))
                .thenReturn(Optional.of(new LexiconEntryResponse("fr", lemma, List.of(word))));
        assertThat(selected("six " + surface)).isEqualTo(expected);
    }

    @Test
    void homographsWithConflictingOnsetsStayUnmarked() {
        var words = List.of(noun("test", "ist"), noun("test", "test"));
        when(dictionary.lookup("fr", "tests")).thenReturn(Optional.of(new LexiconEntryResponse("fr", "tests", words)));
        assertThat(selected("six tests")).isNull();
    }

    @Test
    void anExampleIsNotReadWhereTheEntryHasNotSaid() {
        var word = noun("homme", "ɔm");
        var sense = mock(SenseView.class);
        when(sense.examples()).thenReturn(List.of(new ExampleView("L’homme arrive.", null, Map.of())));
        when(word.senses()).thenReturn(List.of(sense));
        when(dictionary.lookup("fr", "hommes"))
                .thenReturn(Optional.of(new LexiconEntryResponse("fr", "hommes", List.of(word))));
        assertThat(selected("six hommes")).isNull();
    }

    @Test
    void aFormThatBeginsUnlikeItsLemmaGoesByItsOwnSound() {
        var word = noun("œil", "œj");
        when(word.grammar()).thenReturn(Map.of("initial", "Vowel"));
        var plural = mock(FormView.class);
        var id = UUID.randomUUID();
        when(plural.id()).thenReturn(id);
        when(plural.form()).thenReturn("yeux");
        when(plural.features()).thenReturn(Map.of("Number", "Plur"));
        when(word.matchedForm()).thenReturn(plural);
        var sound = mock(PronunciationView.class);
        when(sound.variety()).thenReturn("fr-FR");
        when(sound.phonemic()).thenReturn("/ˈjø/");
        when(sound.formId()).thenReturn(id);
        when(word.pronunciations()).thenReturn(List.of(sound));
        when(dictionary.lookup("fr", "yeux"))
                .thenReturn(Optional.of(new LexiconEntryResponse("fr", "yeux", List.of(word))));
        assertThat(selected("six yeux")).isNull();
    }

    @Test
    void theNumeralStandsAloneBeforeAnInfinitiveComplement() {
        var venir = mock(LexemeView.class);
        when(venir.pos()).thenReturn("VERB");
        when(venir.lemma()).thenReturn("venir");
        when(dictionary.lookup("fr", "venir"))
                .thenReturn(Optional.of(new LexiconEntryResponse("fr", "venir", List.of(venir))));
        assertThat(selected("ils sont six à venir")).isEqualTo("/ˈsis/");
    }

    @Test
    void aMissingNeighborServiceLeavesTheExistingSheetAvailable() {
        when(dictionary.lookup("fr", "objets"))
                .thenThrow(new com.almonium.analyzer.client.exception.ApiIntegrationException("offline"));
        assertThat(selected("six objets")).isNull();
    }

    private String selected(String passage) {
        return FrenchSixPronunciation.mark(dictionary, Language.FR, "six", passage, NUM, senses, readings).stream()
                .filter(DiscoverPronunciationResponse::matchesContext)
                .map(DiscoverPronunciationResponse::ipa)
                .findFirst()
                .orElse(null);
    }

    private LexemeView noun(String lemma, String ipa) {
        var word = mock(LexemeView.class);
        when(word.lemma()).thenReturn(lemma);
        when(word.pos()).thenReturn("NOUN");
        var sound = mock(PronunciationView.class);
        when(sound.variety()).thenReturn("fr-FR");
        when(sound.phonemic()).thenReturn(ipa);
        when(word.pronunciations()).thenReturn(List.of(sound));
        return word;
    }

    @Test
    void respectsLanguageSenseAndAmbiguousRecordings() {
        assertThat(FrenchSixPronunciation.mark(dictionary, Language.EN, "six", "six amis", NUM, senses, readings))
                .isEqualTo(readings);
        assertThat(FrenchSixPronunciation.mark(
                        dictionary, Language.FR, "six", "six amis", UUID.randomUUID(), senses, readings))
                .isEqualTo(readings);
        var duplicates = List.of(readings.get(2), readings.get(2));
        assertThat(FrenchSixPronunciation.mark(dictionary, Language.FR, "six", "page six", null, senses, duplicates))
                .isEqualTo(duplicates);
    }
}
