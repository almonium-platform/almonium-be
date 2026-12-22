package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.FormView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** One rule marks the reading a passage calls for, from what each reading says of itself in code. */
class ReadingInPassageTest {
    private final Dictionary dictionary = mock(Dictionary.class);

    private final LexiconEntryResponse six = entry(
            "fr",
            "six",
            lexeme(
                    "six",
                    "NUM",
                    said("fr-FR", "/ˈsis/", "Pause", null),
                    said("fr-FR", "/ˈsi/", "Cons", null),
                    said("fr-FR", "/ˈsiz/", "Vowel", null)),
            lexeme("six", "NOUN", said("fr-FR", "/ˈsis/", null, null)));

    @ParameterizedTest
    @CsvSource({
        "Page six.,/ˈsis/",
        "Six !,/ˈsis/",
        "six,",
        "six à huit,",
        "six arrivent,",
        "six et demi,",
        "six amis et six livres,",
        "vingt-six amis,",
        "six-mille,",
        "soixante-six,"
    })
    void marksOnlyWhatThePassageTells(String passage, String expected) {
        follows("fr", "à", word("à", "ADP", "a"));
        follows("fr", "arrivent", word("arriver", "VERB", "a.ʁi.ve"));
        follows("fr", "et", word("et", "CONJ", "e"));
        follows("fr", "amis", word("ami", "NOUN", "a.mi"));
        assertThat(marked(six, "six", passage, null)).isEqualTo(expected == null ? "" : expected);
    }

    @ParameterizedTest
    @CsvSource({
        "oranges,orange,ɔ.ʁɑ̃ʒ,,/ˈsiz/",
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
    void theNextWordsEntrySaysHowItBegins(String surface, String lemma, String ipa, String initial, String expected) {
        var noun = word(lemma, "NOUN", ipa);
        if (initial != null) when(noun.grammar()).thenReturn(Map.of("initial", initial));
        follows("fr", surface, noun);
        assertThat(marked(six, "six", "six " + surface, null)).isEqualTo(expected == null ? "" : expected);
    }

    @Test
    void homographsThatBeginDifferentlyLeaveItUnmarked() {
        follows("fr", "tests", word("test", "NOUN", "ist"), word("test", "NOUN", "test"));
        assertThat(marked(six, "six", "six tests", null)).isEmpty();
    }

    @Test
    void aFormThatBeginsUnlikeItsLemmaGoesByItsOwnSound() {
        var eye = word("œil", "NOUN", "œj");
        when(eye.grammar()).thenReturn(Map.of("initial", "Vowel"));
        var plural = mock(FormView.class);
        var id = UUID.randomUUID();
        when(plural.id()).thenReturn(id);
        when(plural.form()).thenReturn("yeux");
        when(eye.matchedForm()).thenReturn(plural);
        var sound = new PronunciationView(
                UUID.randomUUID(),
                id,
                "fr-FR",
                1,
                "/ˈjø/",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "x",
                List.of());
        when(eye.pronunciations()).thenReturn(List.of(sound));
        follows("fr", "yeux", eye);
        assertThat(marked(six, "six", "six yeux", null)).isEmpty();
    }

    @Test
    void aWordChangesOnlyBeforeTheWordItGoesWith() {
        var grand = entry(
                "fr",
                "grand",
                lexeme("grand", "ADJ", said("fr-FR", "/ˈɡʁɑ̃/", null, null), said("fr-FR", "/ˈɡʁɑ̃t/", "Vowel", null)),
                lexeme("grand", "NOUN", said("fr-FR", "/ˈɡʁɑ̃/", null, null)));
        var homme = word("homme", "NOUN", "ɔm");
        when(homme.grammar()).thenReturn(Map.of("initial", "Vowel"));
        follows("fr", "homme", homme);
        follows("fr", "et", word("et", "CONJ", "e"));
        assertThat(marked(grand, "grand", "un grand homme", null)).isEqualTo("/ˈɡʁɑ̃t/");
        assertThat(marked(grand, "grand", "il est grand et fort", null)).isEmpty();
        // a form of the word has its own sound: the lemma's readings are not its readings
        assertThat(marked(grand, "grands", "de grands hommes", null)).isEmpty();

        var vous = entry(
                "fr",
                "vous",
                lexeme("vous", "PRON", said("fr-FR", "/ˈvu/", null, null), said("fr-FR", "/ˈvuz/", "Vowel", null)));
        follows("fr", "êtes", word("être", "VERB", "ɛtʁ"));
        assertThat(marked(vous, "vous", "vous êtes ici", null)).isEqualTo("/ˈvuz/");
        assertThat(marked(vous, "vous", "avec vous et moi", null)).isEmpty();

        var tres = entry(
                "fr",
                "très",
                lexeme("très", "ADV", said("fr-FR", "/ˈtʁɛ/", null, null), said("fr-FR", "/ˈtʁɛz/", "Vowel", null)));
        follows("fr", "utile", word("utile", "ADJ", "y.til"));
        assertThat(marked(tres, "très", "c'est très utile", null)).isEqualTo("/ˈtʁɛz/");
    }

    @Test
    void aWordCutByAnApostropheIsReadOnBothSidesOfIt() {
        var que = entry(
                "fr",
                "que",
                lexeme("que", "SCONJ", said("fr-FR", "/ˈkə/", "Cons", null), said("fr-FR", "/k/", "Vowel", null)));
        var homme = word("homme", "NOUN", "ɔm");
        when(homme.grammar()).thenReturn(Map.of("initial", "Vowel"));
        follows("fr", "l'homme", homme);
        follows("fr", "l'", word("le", "DET", "lə"));
        follows("fr", "il", word("il", "PRON", "il"));
        // the next word is l', not homme: the vowel of que stays
        assertThat(marked(que, "que", "je sais que l’homme arrive", null)).isEqualTo("/ˈkə/");
        assertThat(marked(que, "qu'", "je sais qu’il arrive", null)).isEqualTo("/k/");
    }

    @Test
    void englishGoesByTheFirstSoundInEachVariety() {
        var the = entry(
                "en",
                "the",
                lexeme(
                        "the",
                        "DET",
                        said("en-GB", "/ˈðiː/", null, null),
                        said("en-GB", "/ðə/", "Cons", true),
                        said("en-GB", "/ði/", "Vowel", true),
                        said("en-US", "/ðə/", "Cons", true),
                        said("en-US", "/ði/", "Vowel", true)));
        follows("en", "apple", word("apple", "NOUN", "en-GB", "ˈæp.əl", "en-US", "ˈæp.əl"));
        follows(
                "en",
                "university",
                word("university", "NOUN", "en-GB", "ˌjuː.nɪ.ˈvɜː.sə.ti", "en-US", "ˌjuː.nə.ˈvɝ.sə.ti"));
        follows("en", "hour", word("hour", "NOUN", "en-GB", "ˈaʊ.ə", "en-US", "ˈaʊ.ɚ"));
        follows("en", "herb", word("herb", "NOUN", "en-GB", "ˈhɜːb", "en-US", "ˈɝb"));
        assertThat(marked(the, "the", "She ate the apple.", null)).isEqualTo("/ði/ /ði/");
        assertThat(marked(the, "The", "The university is old.", null)).isEqualTo("/ðə/ /ðə/");
        assertThat(marked(the, "the", "within the hour", null)).isEqualTo("/ði/ /ði/");
        assertThat(marked(the, "the", "add the herb", null)).isEqualTo("/ðə/ /ði/");
        assertThat(marked(the, "the", "the zzyx", null)).isEmpty();
    }

    @Test
    void aWeakFormIsSaidWhenAnotherWordFollowsAndTheLexemeIsKnown() {
        var modal = lexeme("can", "AUX", said("en-GB", "/ˈkæn/", null, null), said("en-GB", "/kən/", null, true));
        var tin = lexeme("can", "NOUN", said("en-GB", "/ˈkæn/", null, null));
        var can = entry("en", "can", modal, tin);
        UUID modalSense = modal.senses().getFirst().key();
        assertThat(marked(can, "can", "I can swim.", modalSense)).isEqualTo("/kən/");
        assertThat(marked(can, "can", "Yes, I can.", modalSense)).isEmpty();
        assertThat(marked(can, "can", "a can of beans", tin.senses().getFirst().key()))
                .isEmpty();
        // the passage does not say which can it holds
        assertThat(marked(can, "can", "I can swim.", null)).isEmpty();
        // a word with one lexeme leaves no doubt
        var and = entry(
                "en",
                "and",
                lexeme("and", "CONJ", said("en-GB", "/ˈænd/", null, null), said("en-GB", "/ənd/", null, true)));
        assertThat(marked(and, "and", "bread and butter", null)).isEqualTo("/ənd/");
    }

    @Test
    void thePassageHasToTellWhichLexemeItHolds() {
        var adjective = lexeme(
                "petit", "ADJ", said("fr-FR", "/pə.ˈti/", null, null), said("fr-FR", "/pə.ˈtit/", "Vowel", null));
        var child = lexeme("petit", "NOUN", said("fr-FR", "/pə.ˈti/", null, null));
        var petit = entry("fr", "petit", adjective, child);
        follows("fr", "ami", word("ami", "NOUN", "a.mi"), word("ami", "ADJ", "a.mi"));
        // a has a verb and the name of a letter: it does not say that petit is the adjective
        follows("fr", "a", word("avoir", "VERB", "a"), word("a", "NOUN", "a"));
        assertThat(marked(petit, "petit", "son petit ami", null)).isEqualTo("/pə.ˈtit/");
        assertThat(marked(petit, "petit", "le petit a faim", null)).isEmpty();
        assertThat(marked(
                        petit,
                        "petit",
                        "le petit a faim",
                        child.senses().getFirst().key()))
                .isEmpty();

        // a word that follows anything says nothing of its lexeme: a the article, a the letter
        var article = lexeme("a", "DET", said("en-GB", "/ˈeɪ/", null, null), said("en-GB", "/ə/", "Cons", true));
        var letter = lexeme("a", "NOUN", said("en-GB", "/ˈeɪ/", null, null));
        var a = entry("en", "a", article, letter);
        follows("en", "book", word("book", "NOUN", "en-GB", "ˈbʊk", "en-US", "ˈbʊk"));
        assertThat(marked(a, "a", "She read a book.", null)).isEmpty();
        assertThat(marked(
                        a, "a", "She read a book.", article.senses().getFirst().key()))
                .isEqualTo("/ə/");
    }

    @Test
    void aReadingSomeSpeakersUseIsNotTheReadingOfThePassage() {
        var casual = new PronunciationView(
                UUID.randomUUID(),
                null,
                "fr-FR",
                2,
                "/ˈi/",
                null,
                null,
                null,
                null,
                "casual",
                null,
                "Cons",
                null,
                "x",
                List.of());
        var il = entry("fr", "il", lexeme("il", "PRON", said("fr-FR", "/ˈil/", null, null), casual));
        follows("fr", "mange", word("manger", "VERB", "mɑ̃.ʒe"));
        assertThat(marked(il, "il", "il mange", null)).isEmpty();
    }

    @Test
    void aMissingNeighbourLeavesTheSheetAsItIs() {
        when(dictionary.lookup("fr", "objets")).thenThrow(new ApiIntegrationException("offline"));
        assertThat(marked(six, "six", "six objets", null)).isEmpty();
        assertThat(ReadingInPassage.said(dictionary, six, "six", null, null)).isEmpty();
    }

    private String marked(LexiconEntryResponse found, String surface, String passage, UUID senseId) {
        Set<UUID> said = ReadingInPassage.said(dictionary, found, surface, passage, senseId);
        return found.lexemes().stream()
                .flatMap(lexeme -> lexeme.pronunciations().stream())
                .filter(reading -> said.contains(reading.id()))
                .map(PronunciationView::phonemic)
                .collect(Collectors.joining(" "));
    }

    private void follows(String language, String surface, LexemeView... lexemes) {
        when(dictionary.lookup(language, surface))
                .thenReturn(Optional.of(new LexiconEntryResponse(language, surface, List.of(lexemes))));
    }

    private static LexiconEntryResponse entry(String language, String text, LexemeView... lexemes) {
        return new LexiconEntryResponse(language, text, List.of(lexemes));
    }

    private static PronunciationView said(String variety, String ipa, String before, Boolean weak) {
        return new PronunciationView(
                UUID.randomUUID(),
                null,
                variety,
                1,
                ipa,
                null,
                null,
                null,
                null,
                null,
                null,
                before,
                weak,
                "x",
                List.of());
    }

    private static LexemeView lexeme(String lemma, String pos, PronunciationView... readings) {
        var word = mock(LexemeView.class);
        when(word.lemma()).thenReturn(lemma);
        when(word.headword()).thenReturn(lemma);
        when(word.pos()).thenReturn(pos);
        when(word.pronunciations()).thenReturn(Arrays.asList(readings));
        var sense = mock(SenseView.class);
        UUID key = UUID.randomUUID();
        when(sense.key()).thenReturn(key);
        when(word.senses()).thenReturn(List.of(sense));
        return word;
    }

    /** A following word: its transcription in fr-FR, or pairs of variety and transcription. */
    private static LexemeView word(String lemma, String pos, String... sounds) {
        var readings = sounds.length == 1
                ? new PronunciationView[] {said("fr-FR", "/" + sounds[0] + "/", null, null)}
                : new PronunciationView[] {
                    said(sounds[0], "/" + sounds[1] + "/", null, null),
                    said(sounds[2], "/" + sounds[3] + "/", null, null)
                };
        return lexeme(lemma, pos, readings);
    }
}
