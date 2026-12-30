package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.dto.DiscoverExampleResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverFrequencyResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverPronunciationResponse;
import com.almonium.analyzer.analyzer.dto.IpaSegmentResponse;
import com.almonium.analyzer.analyzer.mapper.DiscoverLexiconMapper;
import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog.AnsweredBy;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages.MemberLanguages;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.Capabilities;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ClipView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ExampleView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.FormView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.GlossView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import com.almonium.learning.lexicon.model.enums.WantedState;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DiscoverLookupServiceTest {
    @Mock
    Dictionary dictionary;

    @Mock
    DiscoverLookupRecorder lookupRecorder;

    @Mock
    DiscoverMemberLanguages memberLanguages;

    @Mock
    DiscoverEntryWait entryWait;

    DiscoverLookupService service;

    @BeforeEach
    void setUp() {
        service = new DiscoverLookupService(
                dictionary, new DiscoverLexiconMapper(), lookupRecorder, memberLanguages, entryWait);
    }

    @Test
    void eachUsageParentHasItsOwnFrequencySoundsAndSenseNumbers() {
        String phrase = "marry into the aristocracy";
        var marry = lexeme(
                "marry into",
                "VERB",
                List.of(pronunciation(null, "en-US", 1, "/mæɹi/", List.of())),
                List.of(sense(1, "join a family", null, Map.of(), List.of())));
        var aristocracy = lexeme(
                "aristocracy",
                "NOUN",
                3.2,
                List.of(pronunciation(null, "en-US", 1, "/æɹ/", List.of())),
                List.of(sense(1, "a social class", null, Map.of(), List.of())));
        String typed = "to " + phrase;
        when(dictionary.lookup("en", typed))
                .thenReturn(Optional.of(
                        new LexiconEntryResponse("en", phrase, List.of(marry, aristocracy), "transcription", true)));
        var sheet = service.lookup(typed, null, Language.EN, Language.UK);
        assertThat(sheet.entry()).isEqualTo(typed);
        assertThat(sheet.matchedText()).isEqualTo(phrase);
        assertThat(sheet.frequency()).isNull();
        assertThat(sheet.senses())
                .singleElement()
                .satisfies(sense -> assertThat(sense.headword()).isEqualTo("marry into"));
        assertThat(sheet.pronunciations())
                .singleElement()
                .satisfies(sound -> assertThat(sound.ipa()).isEqualTo("/mæɹi/"));
        assertThat(sheet.additionalEntries()).singleElement().satisfies(other -> {
            assertThat(other.entry()).isEqualTo(typed);
            assertThat(other.matchedText()).isEqualTo(phrase);
            assertThat(other.frequency().score()).isEqualTo(30);
            assertThat(other.additionalEntries()).isEmpty();
            assertThat(other.senses()).singleElement().satisfies(sense -> {
                assertThat(sense.headword()).isEqualTo("aristocracy");
                assertThat(sense.index()).isOne();
                assertThat(sense.lexeme()).isOne();
            });
            assertThat(other.pronunciations()).singleElement().satisfies(sound -> {
                assertThat(sound.ipa()).isEqualTo("/æɹ/");
                assertThat(sound.senses()).containsExactly(1);
            });
        });
    }

    @Test
    void batchesDistinctSenseKeysWithoutCombiningDifferentMeaningsOfOneWord() {
        UUID land = UUID.randomUUID();
        UUID money = UUID.randomUUID();
        var translations = Map.of(land, List.of("берег"), money, List.of("банк"));
        when(dictionary.senseTranslations("en", "uk", List.of(land, money))).thenReturn(translations);

        assertThat(service.translations(Language.EN, Language.UK, List.of(land, money, land)))
                .isEqualTo(translations);
    }

    @Test
    void writtenStressFollowsThePronunciationOfEachMeaning() {
        var noun = lexeme(
                "record",
                "NOUN",
                List.of(pronunciation(null, "en-US", 1, "/ˈɹɛk.ɚd/", List.of())),
                List.of(sense(1, "an account", null, Map.of(), List.of())));
        var verb = lexeme(
                "record",
                "VERB",
                List.of(pronunciation(null, "en-US", 1, "/ɹɪ.ˈkɔːɹd/", List.of())),
                List.of(sense(1, "to store", null, Map.of(), List.of())));
        when(dictionary.lookup("en", "record"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "record", List.of(noun, verb))));
        var readings = service.lookup("record", null, Language.EN, Language.UK).pronunciations();
        assertThat(readings).hasSize(2);
        assertThat(readings)
                .extracting(r -> r.syllables().stream()
                        .filter(s -> "primary".equals(s.stress()))
                        .findFirst()
                        .orElseThrow()
                        .text())
                .containsExactlyInAnyOrder("rec", "cord");
    }

    @Test
    void missingEntryKeepsContextAndClaimsNoFrequency() {
        when(dictionary.lookup("de", "Ausgabe")).thenReturn(Optional.empty());

        var result = service.lookup("  Ausgabe  ", " Die zweite Ausgabe erschien. ", Language.DE, Language.EN);

        assertThat(result.entry()).isEqualTo("Ausgabe");
        assertThat(result.sourceContext()).isEqualTo("Die zweite Ausgabe erschien.");
        assertThat(result.provider()).isNull();
        assertThat(result.senses()).isEmpty();
        verify(lookupRecorder).record("Ausgabe", Language.DE, Language.EN, AnsweredBy.NOTHING, null);
        assertThat(result.frequency()).isNull();
        assertThat(result.pronunciations()).isEmpty();
    }

    @Test
    void saysWhatAWordWithoutAnEntryIsAsTheDictionaryExplainsIt() {
        LexiconMiss misspelled = new LexiconMiss(
                LexiconMissKind.SHORTENED_OR_MISSPELLED,
                null,
                List.of(new LexiconSuggestion("program", "NOUN", null, null, 4.9)));
        when(dictionary.lookup("en", "progarm")).thenReturn(Optional.empty());
        when(dictionary.explain("en", "progarm")).thenReturn(misspelled);

        var result = service.lookup("progarm", null, Language.EN, Language.UK);

        assertThat(result.senses()).isEmpty();
        assertThat(result.miss()).isEqualTo(misspelled);
        verify(lookupRecorder).record("progarm", Language.EN, Language.UK, AnsweredBy.NOTHING, misspelled);
    }

    @Test
    void queuesAnApprovedEntry() {
        LexiconMiss unwritten =
                new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "flânerie", List.of(), LexiconMiss.Generation.APPROVED);
        when(dictionary.lookup("fr", "flâneries")).thenReturn(Optional.empty());
        when(dictionary.explain("fr", "flâneries")).thenReturn(unwritten);
        when(dictionary.want("fr", "flâneries")).thenReturn(new Wanted("flânerie", WantedState.QUEUED));

        var result = service.lookup("flâneries", null, Language.FR, Language.EN);

        assertThat(result.miss()).isEqualTo(unwritten);
        assertThat(result.wanted()).isEqualTo(new Wanted("flânerie", WantedState.QUEUED));
        verify(lookupRecorder).record("flâneries", Language.FR, Language.EN, AnsweredBy.NOTHING, unwritten);
        verify(dictionary).want("fr", "flâneries");
    }

    @Test
    void anIndexOnlySelectionReturnsTheMissWithoutRequestingAWriter() {
        LexiconMiss miss = new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "to the", List.of());
        when(dictionary.explain("en", "to the")).thenReturn(miss);
        var result = service.lookup("to the", null, Language.EN, Language.UK, false);
        assertThat(result.miss()).isEqualTo(miss);
        assertThat(result.wanted()).isNull();
        verify(dictionary, never()).want(anyString(), anyString());
    }

    @Test
    void aTypedIndexOnlyWordOffersTheExplicitActionWithoutRequestingAWriter() {
        var miss =
                new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "look upon", List.of(), LexiconMiss.Generation.ON_DEMAND);
        when(dictionary.explain("en", "look upon")).thenReturn(miss);
        var result = service.lookup("look upon", null, Language.EN, Language.UK);
        assertThat(result.miss()).isEqualTo(miss);
        assertThat(result.wanted()).isNull();
        verify(dictionary, never()).want(anyString(), anyString());
    }

    @Test
    void asksForNoEntryOfANameOrAMisspelling() {
        when(dictionary.lookup("en", "progarm")).thenReturn(Optional.empty());
        when(dictionary.explain("en", "progarm"))
                .thenReturn(new LexiconMiss(LexiconMissKind.SHORTENED_OR_MISSPELLED, null, List.of()));

        var result = service.lookup("progarm", null, Language.EN, Language.UK);

        assertThat(result.wanted()).isNull();
        verify(dictionary, never()).want(anyString(), anyString());
    }

    @Test
    void keepsTheMissWhenTheEntryCouldNotBeAskedFor() {
        LexiconMiss unwritten =
                new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "doomscroll", List.of(), LexiconMiss.Generation.APPROVED);
        when(dictionary.lookup("en", "doomscroll")).thenReturn(Optional.empty());
        when(dictionary.explain("en", "doomscroll")).thenReturn(unwritten);
        when(dictionary.want("en", "doomscroll")).thenThrow(new IllegalStateException("the dictionary is away"));

        var result = service.lookup("doomscroll", null, Language.EN, Language.UK);

        assertThat(result.miss()).isEqualTo(unwritten);
        assertThat(result.wanted()).isNull();
    }

    @Test
    void tellsAWaitingSheetHowTheRequestStandsWithoutLookingTheWordUp() {
        when(entryWait.standing("fr", "flâneries", Duration.ofSeconds(20)))
                .thenReturn(new Wanted("flânerie", WantedState.WRITING));

        assertThat(service.wanted(" flâneries ", Language.FR, 20))
                .isEqualTo(new Wanted("flânerie", WantedState.WRITING));
        assertThat(service.wanted("слово", Language.FR, 20)).isEqualTo(new Wanted(null, WantedState.NOT_WANTED));
        verify(dictionary, never()).want(anyString(), anyString());
        verify(dictionary, never()).lookup(anyString(), anyString());
        verify(lookupRecorder, never()).record(anyString(), any(), any(), any(), any());
    }

    @Test
    void keepsTheSheetWhenTheDictionaryDoesNotAnswer() {
        when(dictionary.lookup("en", "progarm")).thenReturn(Optional.empty());
        when(dictionary.explain("en", "progarm")).thenThrow(new IllegalStateException("the dictionary is away"));

        var result = service.lookup("progarm", null, Language.EN, Language.UK);

        assertThat(result.senses()).isEmpty();
        assertThat(result.miss()).isNull();
    }

    @Test
    void servesMeaningsFromTheLexicon() {
        UUID verifiedClip = UUID.randomUUID();
        UUID doubtfulClip = UUID.randomUUID();
        UUID pluralForm = UUID.randomUUID();
        PronunciationView british = pronunciation(
                null,
                "en-GB",
                1,
                "/ˈbləʊk/",
                List.of(clip(verifiedClip, "verified"), clip(doubtfulClip, "unverified")));
        PronunciationView american = pronunciation(null, "en-US", 1, "/ˈbloʊk/", List.of());
        PronunciationView americanAgain =
                pronunciation(null, "en-US", 2, "/ˈblɔʊk/", List.of(clip(doubtfulClip, "unverified")));
        PronunciationView plural = pronunciation(pluralForm, "en-GB", 1, "/ˈbləʊks/", List.of());
        SenseView man = sense(
                1,
                "a man, especially an ordinary one",
                "B2",
                Map.of(
                        "uk",
                        List.of(
                                new GlossView("чолов'яга", false, null, null),
                                new GlossView("мужик", true, null, null)),
                        "de",
                        List.of(new GlossView("Kerl", true, null, null))),
                List.of(new ExampleView(
                        "He seems like a nice bloke.", "generated", Map.of("uk", "Він гарний мужик."))));
        SenseView boyfriend = sense(2, "a woman's partner", null, Map.of(), List.of());
        LexemeView noun = lexeme("bloke", "NOUN", List.of(american, british, americanAgain, plural), List.of(man));
        LexemeView verb = lexeme(
                "bloke", "VERB", List.of(pronunciation(null, "en-GB", 1, "/bləʊk/", List.of())), List.of(boyfriend));
        when(dictionary.lookup("en", "bloke"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "bloke", List.of(noun, verb), "transcription")));

        var result = service.lookup("bloke", "A nice bloke.", Language.EN, Language.UK);

        assertThat(result.provider()).isEqualTo("lexicon");
        assertThat(result.lexemes()).extracting(word -> word.id()).containsExactly(noun.id(), verb.id());
        assertThat(result.frequency()).isNull();
        assertThat(result.senses()).hasSize(2);
        assertThat(result.senses().get(0)).satisfies(sense -> {
            assertThat(sense.index()).isEqualTo(1);
            assertThat(sense.headword()).isEqualTo("bloke");
            assertThat(sense.partOfSpeech()).isEqualTo("NOUN");
            assertThat(sense.transcription()).isEqualTo("/ˈbloʊk/");
            assertThat(sense.translations()).containsExactly("мужик", "чолов'яга");
            assertThat(sense.definition()).isEqualTo("a man, especially an ordinary one");
            assertThat(sense.cefr()).isEqualTo("B2");
            assertThat(sense.examples())
                    .containsExactly(new DiscoverExampleResponse("He seems like a nice bloke.", "Він гарний мужик."));
        });
        assertThat(result.senses().get(1)).satisfies(sense -> {
            assertThat(sense.index()).isEqualTo(2);
            assertThat(sense.partOfSpeech()).isEqualTo("VERB");
            assertThat(sense.translations()).isEmpty();
            assertThat(sense.cefr()).isNull();
        });
        assertThat(withoutSegments(result.pronunciations()))
                .containsExactly(
                        new DiscoverPronunciationResponse(
                                        "en-GB",
                                        "/ˈbləʊk/",
                                        null,
                                        "/public/lexicon/clips/" + verifiedClip,
                                        "verified",
                                        null,
                                        List.of(1))
                                .withRespelling("блоук"),
                        new DiscoverPronunciationResponse("en-GB", "/bləʊk/", null, null, null, null, List.of(2))
                                .withRespelling("блоук"),
                        new DiscoverPronunciationResponse("en-US", "/ˈbloʊk/", null, null, null, null, List.of(1))
                                .withRespelling("блоук"),
                        new DiscoverPronunciationResponse(
                                        "en-US",
                                        "/ˈblɔʊk/",
                                        null,
                                        "/public/lexicon/clips/" + doubtfulClip,
                                        "unverified",
                                        null,
                                        List.of(1))
                                .withRespelling("блоук"));
        // what tells a learner how an English word is said is the dictionary's to say, and reaches the sheet
        assertThat(result.pronunciationGuide()).isEqualTo("transcription");
        verify(lookupRecorder).record("bloke", Language.EN, Language.UK, AnsweredBy.LEXICON, null);
    }

    @Test
    void showsOnePronunciationPerVarietyAndIpaWhenEveryLexemeRecordsIt() {
        UUID verifiedClip = UUID.randomUUID();
        UUID doubtfulClip = UUID.randomUUID();
        LexemeView adjective = lexeme(
                "clear",
                "ADJ",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈklɪə/", List.of(clip(doubtfulClip, "unverified"))),
                        pronunciation(null, "en-US", 1, "/ˈklɪɹ/", List.of())),
                List.of(sense(1, "easy to understand", "A2", Map.of(), List.of())));
        LexemeView verb = lexeme(
                "clear",
                "VERB",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈklɪə/", List.of(clip(verifiedClip, "verified"))),
                        pronunciation(null, "en-US", 1, "/ˈklɪɹ/", List.of())),
                List.of(sense(1, "to remove what is in the way", "B1", Map.of(), List.of())));
        LexemeView adverb = lexeme(
                "clear",
                "ADV",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈklɪə/", List.of()),
                        pronunciation(null, "en-US", 1, "/ˈklɪɹ/", List.of())),
                List.of(sense(1, "away from something", "B2", Map.of(), List.of())));
        when(dictionary.lookup("en", "clear"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "clear", List.of(adjective, verb, adverb))));

        var result = service.lookup("clear", null, Language.EN, Language.UK);

        assertThat(withoutSegments(result.pronunciations()))
                .containsExactly(
                        new DiscoverPronunciationResponse(
                                        "en-GB",
                                        "/ˈklɪə/",
                                        null,
                                        "/public/lexicon/clips/" + verifiedClip,
                                        "verified",
                                        null,
                                        List.of(1, 2, 3))
                                .withRespelling("кліе"),
                        new DiscoverPronunciationResponse("en-US", "/ˈklɪɹ/", null, null, null, null, List.of(1, 2, 3))
                                .withRespelling("клир"));
        assertThat(result.pronunciations().get(0).segments())
                .containsExactly(
                        new IpaSegmentResponse("/ˈklɪ", false),
                        new IpaSegmentResponse("ə", true),
                        new IpaSegmentResponse("/", false));
        assertThat(result.pronunciations().get(1).segments())
                .containsExactly(
                        new IpaSegmentResponse("/ˈklɪ", false),
                        new IpaSegmentResponse("ɹ", true),
                        new IpaSegmentResponse("/", false));
    }

    @Test
    void resolvesTheSavedSenseOfASeparatedExpressionAndFallsBackForARetiredKey() {
        var meaning = sense(1, "get out of bed", "A1", Map.of(), List.of());
        var verb = lexeme("aufstehen", "VERB", List.of(), List.of(meaning));
        var entry = new LexiconEntryResponse("de", "aufstehen", List.of(verb));
        when(dictionary.senseTarget("de", meaning.key()))
                .thenReturn(Optional.of(new com.almonium.learning.lexicon.repository.EntryReportStore.Target(
                        verb.id(), "aufstehen", 1)));
        when(dictionary.lookup("de", "aufstehen")).thenReturn(Optional.of(entry));
        assertThat(service.lookup("auf", "steht früh auf", Language.DE, Language.EN, true, meaning.key())
                        .entry())
                .isEqualTo("aufstehen");
        when(dictionary.lookup("de", "auf")).thenReturn(Optional.of(entry));
        assertThat(service.lookup("auf", "steht früh auf", Language.DE, Language.EN, true, UUID.randomUUID())
                        .entry())
                .isEqualTo("auf");
    }

    @Test
    void keepsAntonymPartsOfSpeechInLinkOrder() {
        var meaning = org.mockito.Mockito.spy(sense(1, "near the top", "A2", Map.of(), List.of()));
        when(meaning.antonyms())
                .thenReturn(List.of(Map.of("lemma", "low", "pos", "ADJ"), Map.of("lemma", "below", "pos", "ADV")));
        var word = lexeme("high", "ADJ", List.of(), List.of(meaning));
        var entry = new LexiconEntryResponse("en", "high", List.of(word));

        var result = new DiscoverLexiconMapper().toSenses(entry, "de").getFirst();

        assertThat(result.antonyms()).containsExactly("low", "below");
        assertThat(result.antonymPartsOfSpeech()).containsExactly("ADJ", "ADV");
    }

    @Test
    void prefersTheUniqueFormSenseAndItsOwnClipUnlessTheBookOverridesIt() {
        var first = sense(1, "unit", "A1", Map.of(), List.of());
        var second = sense(2, "speech", "A2", Map.of(), List.of());
        var formId = UUID.randomUUID();
        var noun = org.mockito.Mockito.spy(lexeme(
                "Wort",
                "NOUN",
                List.of(
                        pronunciation(null, "de-DE", 1, "/vɔʁt/", List.of()),
                        pronunciation(
                                formId,
                                "de-DE",
                                1,
                                "/vɔʁtə/",
                                List.of(new ClipView(
                                        UUID.randomUUID(), "engine", "voice", null, "mp3", 1, "verified", "/plural")))),
                List.of(first, second)));
        var form = new FormView(formId, "Worte", Map.of(), null, List.of(second.key()), null, null, null, null);
        org.mockito.Mockito.doReturn(List.of(form)).when(noun).forms();
        var entry = new LexiconEntryResponse("de", "Wort", List.of(noun));
        when(dictionary.lookup("de", "Worte")).thenReturn(Optional.of(entry));
        when(dictionary.lookup("de", "Wort")).thenReturn(Optional.of(entry));
        var nounId = noun.id();
        when(dictionary.senseTarget("de", first.key()))
                .thenReturn(Optional.of(
                        new com.almonium.learning.lexicon.repository.EntryReportStore.Target(nounId, "Wort", 1)));
        var sheet = service.lookup("Worte", null, Language.DE, Language.EN);
        assertThat(sheet.senses().getFirst().key()).isEqualTo(second.key());
        assertThat(sheet.pronunciations().getLast().form()).isEqualTo("Worte");
        assertThat(sheet.pronunciations().getLast().clipUrl()).isEqualTo("/plural");
        assertThat(service.lookupSurface("Wort", "Worte", "meine Worte", Language.DE, Language.EN, false)
                        .pronunciations())
                .isEqualTo(sheet.pronunciations());
        var saved = service.lookup("Worte", "meine Worte", Language.DE, Language.EN, false, first.key());
        assertThat(saved.senses().getFirst().key()).isEqualTo(first.key());
        assertThat(saved.pronunciations()).hasSize(1);
        var otherId = UUID.randomUUID();
        var sounds = new java.util.ArrayList<>(noun.pronunciations());
        sounds.add(pronunciation(otherId, "de-DE", 1, "/other/", List.of()));
        org.mockito.Mockito.doReturn(sounds).when(noun).pronunciations();
        org.mockito.Mockito.doReturn(List.of(
                        form,
                        new FormView(otherId, "Worte", Map.of(), null, List.of(first.key()), null, null, null, null)))
                .when(noun)
                .forms();
        assertThat(service.lookup("Worte", null, Language.DE, Language.EN).pronunciations())
                .hasSize(1);
        assertThat(service.lookup("Worte", "meine Worte", Language.DE, Language.EN, false, first.key())
                        .pronunciations()
                        .getLast()
                        .ipa())
                .isEqualTo("/other/");
        assertThat(service.lookup("Worte", null, Language.DE, Language.EN)
                        .senses()
                        .getFirst()
                        .key())
                .isEqualTo(first.key());
    }

    @Test
    void keepsPluralIpaOnThePluralForm() {
        var formId = UUID.randomUUID();
        var noun = org.mockito.Mockito.spy(lexeme(
                "œuf",
                "NOUN",
                List.of(
                        pronunciation(null, "fr-FR", 1, "/œf/", List.of()),
                        pronunciation(formId, "fr-FR", 1, "/ø/", List.of())),
                List.of()));
        org.mockito.Mockito.doReturn(List.of(
                        new FormView(formId, "œufs", Map.of("Number", "Plur"), null, null, null, null, null, "mainly")))
                .when(noun)
                .forms();
        var entry = new LexiconEntryResponse("fr", "œuf", List.of(noun));
        var form =
                new DiscoverLexiconMapper().toLexemes(entry).getFirst().forms().getFirst();
        assertThat(form.ipa()).containsExactlyEntriesOf(Map.of("fr-FR", "/ø/"));
        // How often the form is the one used is passed on as the dictionary says it.
        assertThat(form.frequency()).isEqualTo("mainly");
    }

    @Test
    void tellsWhichFormOfItsBaseWordAWordIs() {
        var them = org.mockito.Mockito.spy(lexeme(
                "them",
                "PRON",
                List.of(pronunciation(null, "en-GB", 1, "/ˈðɛm/", List.of())),
                List.of(sense(1, "object", "A1", Map.of(), List.of()))));
        org.mockito.Mockito.doReturn(List.of(new LexiconEntryResponse.RelationView(
                        "form_of", "they", "PRON", null, null, null, Map.of("Case", "Acc", "Person", "3"))))
                .when(them)
                .relations();
        var relation = new DiscoverLexiconMapper()
                .toLexemes(new LexiconEntryResponse("en", "them", List.of(them)))
                .getFirst()
                .relations()
                .getFirst();
        assertThat(relation.type()).isEqualTo("form_of");
        assertThat(relation.lemma()).isEqualTo("they");
        assertThat(relation.features()).containsExactlyInAnyOrderEntriesOf(Map.of("Case", "Acc", "Person", "3"));
    }

    @Test
    void readsOnlyTheWordItselfWhereItHasAnEntryAndIsAlsoAFormOfAnother() {
        var them = lexeme(
                "them",
                "PRON",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈðem/", List.of()),
                        pronunciation(null, "en-GB", 2, "/ðəm/", List.of())),
                List.of(sense(1, "object", "A1", Map.of(), List.of())));
        var formId = UUID.randomUUID();
        var they = org.mockito.Mockito.spy(lexeme(
                "they",
                "PRON",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈðeɪ/", List.of()),
                        pronunciation(formId, "en-GB", 1, "/ˈðem/", List.of())),
                List.of(sense(2, "subject", "A1", Map.of(), List.of()))));
        org.mockito.Mockito.doReturn(List.of(
                        new FormView(formId, "them", Map.of("Case", "Acc"), null, null, null, null, null, null)))
                .when(they)
                .forms();
        var entry = new LexiconEntryResponse("en", "them", List.of(them, they));
        when(dictionary.lookup("en", "them")).thenReturn(Optional.of(entry));

        // the sound of they is not a way them is said, and the form row under they repeats what them says itself
        assertThat(service.lookup("them", null, Language.EN, Language.DE).pronunciations())
                .extracting(DiscoverPronunciationResponse::ipa)
                .containsExactly("/ˈðem/", "/ðəm/");
        // looked at as an entry, with no word tapped, every lexeme is read
        assertThat(new DiscoverLexiconMapper().toPronunciations(entry))
                .extracting(DiscoverPronunciationResponse::ipa)
                .containsExactly("/ˈðem/", "/ˈðeɪ/", "/ðəm/");
    }

    @Test
    void readsAFormThatHasOnlyItsStressedSpelling() {
        var live = sense(1, "live", "A1", Map.of(), List.of());
        var verb = org.mockito.Mockito.spy(lexeme(
                "abitare",
                "VERB",
                List.of(pronunciation(null, "it-IT", 1, "/a.bi.ˈta.re/", List.of())),
                List.of(live)));
        org.mockito.Mockito.doReturn(List.of(new FormView(
                        UUID.randomUUID(),
                        "abitano",
                        Map.of("Person", "3"),
                        null,
                        null,
                        "àbitano",
                        "stress",
                        null,
                        null)))
                .when(verb)
                .forms();
        var match = new DiscoverLexiconMapper()
                .matchForm(new LexiconEntryResponse("it", "abitano", List.of(verb)), "abitano", null);
        assertThat(match.sense()).isEqualTo(live.key());
        assertThat(match.readings()).hasSize(1);
        var reading = match.readings().getFirst();
        assertThat(reading.variety()).isEqualTo("it-IT");
        assertThat(reading.ipa()).isNull();
        assertThat(reading.form()).isEqualTo("abitano");
        assertThat(reading.details().reading()).isEqualTo("àbitano");
        assertThat(reading.details().notation()).isEqualTo("stress");
        assertThat(reading.matchesContext()).isTrue();
    }

    @Test
    void distinguishesRepeatedVerbFormsByGrammarEvenWhenTheSenseAndSpellingAreIdentical() {
        var reading = sense(1, "understand writing", "A1", Map.of(), List.of());
        var formId = UUID.randomUUID();
        var verb = org.mockito.Mockito.spy(lexeme(
                "read",
                "VERB",
                List.of(
                        pronunciation(null, "en-US", 1, "/ɹiːd/", List.of()),
                        pronunciation(formId, "en-US", 1, "/ɹɛd/", List.of())),
                List.of(reading)));
        org.mockito.Mockito.doReturn(List.of(new FormView(
                        formId,
                        "read",
                        Map.of("Tense", "Past", "VerbForm", "Fin,Part"),
                        null,
                        null,
                        null,
                        null,
                        null,
                        null)))
                .when(verb)
                .forms();
        var entry = new LexiconEntryResponse("en", "read", List.of(verb));
        var mapper = new DiscoverLexiconMapper();
        for (var form : List.of("past", "participle")) {
            var sound = mapper.matchForm(entry, "read", reading.key(), form)
                    .readings()
                    .getFirst();
            assertThat(sound.ipa()).isEqualTo("/ɹɛd/");
            assertThat(sound.matchesContext()).isTrue();
        }
        assertThat(mapper.matchForm(entry, "read", reading.key(), "present").readings())
                .isEmpty();
        assertThat(mapper.matchForm(entry, "read", null, "past").readings()).isEmpty();

        var noun = lexeme(
                "read",
                "NOUN",
                List.of(pronunciation(null, "en-US", 1, "/ɹiːd/", List.of())),
                List.of(sense(2, "something to read", "A2", Map.of(), List.of())));
        var verbId = verb.id();
        when(dictionary.senseTarget("en", reading.key()))
                .thenReturn(Optional.of(
                        new com.almonium.learning.lexicon.repository.EntryReportStore.Target(verbId, "read", 1)));
        when(dictionary.lookup("en", "read"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "read", List.of(verb, noun))));
        var sounds = service.lookup(
                        "read",
                        "I read yesterday what I usually read.",
                        Language.EN,
                        Language.UK,
                        false,
                        reading.key(),
                        "past")
                .pronunciations();
        assertThat(sounds.getFirst().ipa()).isEqualTo("/ɹɛd/");
        assertThat(sounds)
                .filteredOn(r -> r.senses().contains(1))
                .singleElement()
                .satisfies(r -> {
                    assertThat(r.ipa()).isEqualTo("/ɹɛd/");
                    assertThat(r.matchesContext()).isTrue();
                });
        assertThat(sounds)
                .filteredOn(r -> r.senses().contains(2))
                .singleElement()
                .satisfies(r -> assertThat(r.ipa()).isEqualTo("/ɹiːd/"));
    }

    @Test
    void givesTheFormOfAnotherWordItsSoundWithoutSayingThePassageHoldsIt() {
        var convent = sense(1, "convent", "B1", Map.of(), List.of());
        var brood = sense(2, "brood", "B2", Map.of(), List.of());
        var noun = lexeme(
                "couvent", "NOUN", List.of(pronunciation(null, "fr-FR", 1, "/ku.ˈvɑ̃/", List.of())), List.of(convent));
        var formId = UUID.randomUUID();
        var verb = org.mockito.Mockito.spy(lexeme(
                "couver",
                "VERB",
                List.of(
                        pronunciation(null, "fr-FR", 1, "/ku.ˈve/", List.of()),
                        pronunciation(formId, "fr-FR", 1, "/ˈkuv/", List.of())),
                List.of(brood)));
        org.mockito.Mockito.doReturn(List.of(
                        new FormView(formId, "couvent", Map.of("Person", "3"), null, null, null, null, null, null)))
                .when(verb)
                .forms();
        var entry = new LexiconEntryResponse("fr", "couvent", List.of(noun, verb));
        var mapper = new DiscoverLexiconMapper();

        var unknown = mapper.matchForm(entry, "couvent", null);
        assertThat(unknown.sense()).isNull();
        assertThat(unknown.readings()).hasSize(1);
        assertThat(unknown.readings().getFirst().ipa()).isEqualTo("/ˈkuv/");
        assertThat(unknown.readings().getFirst().form()).isEqualTo("couvent");
        assertThat(unknown.readings().getFirst().senses()).containsExactly(2);
        assertThat(unknown.readings().getFirst().matchesContext()).isFalse();

        var theVerb = mapper.matchForm(entry, "couvent", brood.key());
        assertThat(theVerb.sense()).isEqualTo(brood.key());
        assertThat(theVerb.readings().getFirst().matchesContext()).isTrue();

        var theNoun = mapper.matchForm(entry, "couvent", convent.key());
        assertThat(theNoun.sense()).isNull();
        assertThat(theNoun.readings()).isEmpty();
    }

    @Test
    void givesBothSoundsWhereTwoWordsSayOneSpellingDifferently() {
        var lead = sense(1, "lead", "B2", Map.of(), List.of());
        var happen = sense(2, "happen", "A2", Map.of(), List.of());
        var first = org.mockito.Mockito.spy(lexeme(
                "capitanare",
                "VERB",
                List.of(pronunciation(null, "it-IT", 1, "/ka.pi.ta.ˈna.re/", List.of())),
                List.of(lead)));
        org.mockito.Mockito.doReturn(List.of(new FormView(
                        UUID.randomUUID(), "capitano", Map.of(), null, null, "capitàno", "stress", null, null)))
                .when(first)
                .forms();
        var second = org.mockito.Mockito.spy(lexeme(
                "capitare",
                "VERB",
                List.of(pronunciation(null, "it-IT", 1, "/ka.pi.ˈta.re/", List.of())),
                List.of(happen)));
        org.mockito.Mockito.doReturn(List.of(new FormView(
                        UUID.randomUUID(), "capitano", Map.of(), null, null, "càpitano", "stress", null, null)))
                .when(second)
                .forms();
        var entry = new LexiconEntryResponse("it", "capitano", List.of(first, second));
        var mapper = new DiscoverLexiconMapper();

        var unknown = mapper.matchForm(entry, "capitano", null);
        assertThat(unknown.sense()).isNull();
        assertThat(unknown.readings())
                .extracting(
                        reading -> reading.details().reading(),
                        reading -> reading.senses(),
                        reading -> reading.matchesContext())
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("capitàno", List.of(1), false),
                        org.assertj.core.groups.Tuple.tuple("càpitano", List.of(2), false));

        var known = mapper.matchForm(entry, "capitano", happen.key());
        assertThat(known.sense()).isEqualTo(happen.key());
        assertThat(known.readings()).hasSize(1);
        assertThat(known.readings().getFirst().details().reading()).isEqualTo("càpitano");
        assertThat(known.readings().getFirst().matchesContext()).isTrue();
    }

    @Test
    void keepsWrittenReadingsWithoutIpaAndPitchZero() {
        var sounds = List.of(0, 1).stream()
                .map(accent -> new PronunciationView(
                        UUID.randomUUID(),
                        null,
                        "ja-JP",
                        1,
                        null,
                        "はし",
                        "kana",
                        accent,
                        "はし",
                        "careful",
                        null,
                        null,
                        null,
                        "provisional",
                        List.of()))
                .toList();
        var word = org.mockito.Mockito.spy(lexeme(
                "はし",
                "NOUN",
                sounds,
                List.of(sense(
                        1,
                        "example",
                        "A1",
                        Map.of("en", List.of(new GlossView("edge", false, "side", "of a table"))),
                        List.of()))));
        org.mockito.Mockito.doReturn(List.of(new LexiconEntryResponse.RelationView(
                        "confusable", "箸", "NOUN", null, "different pitch", null, null)))
                .when(word)
                .relations();
        var entry = new LexiconEntryResponse("ja", "はし", List.of(word));
        var mapper = new DiscoverLexiconMapper();
        assertThat(mapper.toPronunciations(entry))
                .extracting(r -> r.details().accent())
                .containsExactly(0, 1);
        assertThat(mapper.toPronunciations(entry).getFirst().details().reading())
                .isEqualTo("はし");
        assertThat(mapper.toLexemes(entry).getFirst().relations().getFirst().why())
                .isEqualTo("different pitch");
        assertThat(mapper.toSenses(entry, "en").getFirst().glosses().getFirst().collidesWith())
                .isEqualTo("side");
        assertThat(mapper.toSenses(entry, "en").getFirst().glosses().getFirst().when())
                .isEqualTo("of a table");
        assertThat(mapper.toSenses(entry, "en").getFirst().noWord()).isNull();
    }

    @Test
    void handsDiscoverWhatTheReadersLanguageDoesWhereItHasNoWordForTheSense() {
        var sense = new SenseView(
                UUID.randomUUID(),
                UUID.randomUUID(),
                1,
                "used before a noun to show which one is meant",
                "A1",
                "writer",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                Map.of("de", List.of(new GlossView("der", null, null, null))),
                List.of(),
                List.of(),
                Map.of("pl", "nie tłumaczy się"));
        var entry = new LexiconEntryResponse("en", "the", List.of(lexeme("the", "DET", List.of(), List.of(sense))));
        var mapper = new DiscoverLexiconMapper();

        assertThat(mapper.toSenses(entry, "pl").getFirst().noWord()).isEqualTo("nie tłumaczy się");
        assertThat(mapper.toSenses(entry, "pl").getFirst().translations()).isEmpty();
        assertThat(mapper.toSenses(entry, "de").getFirst().noWord()).isNull();
        assertThat(mapper.toSenses(entry, "de").getFirst().translations()).containsExactly("der");
    }

    @Test
    void preservesDifferentConditionsOnTheSameTranscription() {
        var contexts = List.of("before a vowel sound", "at the end of a phrase");
        var readings = contexts.stream()
                .map(context -> new PronunciationView(
                        UUID.randomUUID(),
                        null,
                        "fr-FR",
                        1,
                        "/si/",
                        null,
                        null,
                        null,
                        null,
                        null,
                        context,
                        null,
                        null,
                        "provisional",
                        List.of()))
                .toList();
        var numeral = lexeme("six", "NUM", readings, List.of(sense(1, "nombre", "A1", Map.of(), List.of())));
        var entry = new LexiconEntryResponse("fr", "six", List.of(numeral));
        assertThat(new DiscoverLexiconMapper().toPronunciations(entry))
                .extracting(DiscoverPronunciationResponse::context)
                .containsExactlyElementsOf(contexts);
    }

    @Test
    void givesEachPronunciationTheSensesSaidThatWayAcrossHomographs() {
        LexemeView bending = lexeme(
                "bow",
                "NOUN",
                List.of(pronunciation(null, "en-US", 1, "/ˈbaʊ/", List.of())),
                List.of(sense(1, "the act of bending your head", "B2", Map.of(), List.of())));
        LexemeView bend = lexeme(
                "bow",
                "VERB",
                List.of(pronunciation(null, "en-US", 1, "/ˈbaʊ/", List.of())),
                List.of(
                        sense(1, "to bend your head", "B2", Map.of(), List.of()),
                        sense(2, "to give in", "C1", Map.of(), List.of())));
        LexemeView weapon = lexeme(
                "bow",
                "NOUN",
                List.of(pronunciation(null, "en-US", 1, "/ˈboʊ/", List.of())),
                List.of(sense(1, "a weapon made of curved wood", "B1", Map.of(), List.of())));
        when(dictionary.lookup("en", "bow"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "bow", List.of(bending, bend, weapon))));

        var result = service.lookup("bow", null, Language.EN, Language.UK);

        assertThat(result.pronunciations())
                .extracting(DiscoverPronunciationResponse::ipa, DiscoverPronunciationResponse::senses)
                .containsExactly(tuple("/ˈbaʊ/", List.of(1, 2, 3)), tuple("/ˈboʊ/", List.of(4)));
    }

    @Test
    void tintsOnlyWhatSetsAVarietysReadingsForOtherSensesApartWhenTheReadingFollowsTheMeaning() {
        LexemeView noun = lexeme(
                "research",
                "NOUN",
                List.of(
                        pronunciation(null, "en-GB", 1, "/ˈriːsɜːtʃ/", List.of()),
                        pronunciation(null, "en-GB", 2, "/rɪˈsɜːtʃ/", List.of()),
                        pronunciation(null, "en-US", 1, "/ˈriːsɝtʃ/", List.of()),
                        pronunciation(null, "en-US", 2, "/rɪˈsɝtʃ/", List.of())),
                List.of(sense(1, "careful study", "B1", Map.of(), List.of())));
        LexemeView verb = lexeme(
                "research",
                "VERB",
                List.of(
                        pronunciation(null, "en-GB", 1, "/rɪˈsɜːtʃ/", List.of()),
                        pronunciation(null, "en-US", 1, "/rɪˈsɝtʃ/", List.of())),
                List.of(sense(1, "to study carefully", "B2", Map.of(), List.of())));
        when(dictionary.lookup("en", "research"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "research", List.of(noun, verb))));

        var result = service.lookup("research", null, Language.EN, Language.UK);

        assertThat(result.pronunciations())
                .extracting(DiscoverPronunciationResponse::ipa, DiscoverPronunciationResponse::senses)
                .containsExactly(
                        tuple("/ˈriːsɜːtʃ/", List.of(1)),
                        tuple("/rɪˈsɜːtʃ/", List.of(1, 2)),
                        tuple("/ˈriːsɝtʃ/", List.of(1)),
                        tuple("/rɪˈsɝtʃ/", List.of(1, 2)));
        // What tells the noun's ˈriː from the reading the verb shares is tinted in both; the ɜː against ɝ that only
        // tells British from American is not.
        assertThat(differing(result.pronunciations().get(0))).containsExactly("ˈ", "iː");
        assertThat(differing(result.pronunciations().get(1))).containsExactly("ɪˈ");
        assertThat(differing(result.pronunciations().get(2))).containsExactly("ˈ", "iː");
        assertThat(differing(result.pronunciations().get(3))).containsExactly("ɪˈ");
    }

    @Test
    void anExampleWithoutARenderingInTheTranslationLanguageKeepsItsText() {
        SenseView sense = sense(
                1,
                "to laugh quietly",
                "B1",
                Map.of("de", List.of(new GlossView("leise lachen", null, null, null))),
                List.of(new ExampleView("She chuckled.", "generated", null)));
        LexemeView verb = lexeme("chuckle", "VERB", List.of(), List.of(sense));
        when(dictionary.lookup("en", "chuckle"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "chuckle", List.of(verb))));

        var result = service.lookup("chuckle", null, Language.EN, Language.DE);

        assertThat(result.frequency()).isNull();
        assertThat(result.pronunciations()).isEmpty();
        assertThat(result.senses()).singleElement().satisfies(found -> {
            assertThat(found.transcription()).isNull();
            assertThat(found.translations()).containsExactly("leise lachen");
            assertThat(found.examples()).containsExactly(new DiscoverExampleResponse("She chuckled.", null));
        });
    }

    @Test
    void saysHowCommonTheWordIsFromTheLexicon() {
        LexemeView noun = lexeme("domain", "NOUN", 4.31, List.of(), List.of());
        when(dictionary.lookup("en", "domain"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "domain", List.of(noun))));

        var frequency = service.lookup("domain", null, Language.EN, Language.UK).frequency();

        assertThat(frequency).isEqualTo(new DiscoverFrequencyResponse(58, "Common", "wordfreq · Zipf 4.3"));
    }

    @Test
    void redirectsStandaloneMissToMembersOtherActiveTargetLanguageAndAdjustsCollidingTranslationLanguage() {
        LexemeView noun = lexeme(
                "word",
                "NOUN",
                List.of(pronunciation(null, "en-GB", 1, "/wɜːd/", List.of())),
                List.of(sense(
                        1,
                        "a single unit of language",
                        "A1",
                        Map.of("uk", List.of(new GlossView("слово", true, null, null))),
                        List.of())));
        when(dictionary.lookup("fr", "word")).thenReturn(Optional.empty());
        when(dictionary.matchingLanguages("fr", "word")).thenReturn(List.of("en", "de"));
        when(memberLanguages.current())
                .thenReturn(new MemberLanguages(
                        true, List.of(Language.FR, Language.EN, Language.DE), Set.of(Language.EN, Language.UK)));
        when(dictionary.lookup("en", "word"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "word", List.of(noun))));

        var result = service.lookup("word", null, Language.FR, Language.EN);

        assertThat(result.language()).isEqualTo(Language.EN);
        assertThat(result.requestedLanguage()).isEqualTo(Language.FR);
        assertThat(result.translationLanguage()).isEqualTo(Language.UK);
        assertThat(result.availableLanguages()).containsExactly(Language.DE);
        assertThat(result.scriptMismatch()).isFalse();
        assertThat(result.senses()).singleElement().satisfies(found -> {
            assertThat(found.headword()).isEqualTo("word");
            assertThat(found.translations()).containsExactly("слово");
        });
        verify(lookupRecorder).record("word", Language.EN, Language.UK, AnsweredBy.LEXICON, null);
        verify(lookupRecorder, never())
                .record(anyString(), any(), any(), org.mockito.ArgumentMatchers.eq(AnsweredBy.NOTHING), any());
    }

    @Test
    void reportsFluentLanguageMatchWithoutSwitchingWhenMemberDoesNotStudyThatLanguage() {
        when(dictionary.lookup("fr", "word")).thenReturn(Optional.empty());
        when(dictionary.matchingLanguages("fr", "word")).thenReturn(List.of("de", "en"));
        when(memberLanguages.current())
                .thenReturn(new MemberLanguages(true, List.of(Language.FR), Set.of(Language.EN)));

        var result = service.lookup("word", null, Language.FR, Language.EN);

        assertThat(result.language()).isEqualTo(Language.FR);
        assertThat(result.requestedLanguage()).isNull();
        assertThat(result.senses()).isEmpty();
        assertThat(result.availableLanguages()).containsExactly(Language.EN, Language.DE);
        verify(lookupRecorder, never()).record(anyString(), any(), any(), any(), any());
    }

    @Test
    void redirectsGuestStandaloneMissToBestLexiconMatch() {
        LexemeView noun = lexeme("bloke", "NOUN", List.of(), List.of(sense(1, "a man", "B2", Map.of(), List.of())));
        when(dictionary.lookup("es", "bloke")).thenReturn(Optional.empty());
        when(dictionary.matchingLanguages("es", "bloke")).thenReturn(List.of("en"));
        when(memberLanguages.current()).thenReturn(MemberLanguages.GUEST);
        when(dictionary.lookup("en", "bloke"))
                .thenReturn(Optional.of(new LexiconEntryResponse("en", "bloke", List.of(noun))));

        var result = service.lookup("bloke", null, Language.ES, Language.UK);

        assertThat(result.language()).isEqualTo(Language.EN);
        assertThat(result.requestedLanguage()).isEqualTo(Language.ES);
        assertThat(result.availableLanguages()).isEmpty();
        assertThat(result.senses()).hasSize(1);
        verify(lookupRecorder).record("bloke", Language.EN, Language.UK, AnsweredBy.LEXICON, null);
    }

    @Test
    void redirectsAnIndexedPhraseToItsUnwrittenEnglishHeadword() {
        var miss = new LexiconMiss(
                LexiconMissKind.NOT_WRITTEN, "lose the plot", List.of(), LexiconMiss.Generation.ON_DEMAND);
        when(dictionary.matchingLanguages("it", "lost the plot")).thenReturn(List.of("en"));
        when(memberLanguages.current()).thenReturn(MemberLanguages.GUEST);
        when(dictionary.explain("en", "lost the plot")).thenReturn(miss);

        var result = service.lookup("lost the plot", null, Language.IT, Language.FR);

        assertThat(result.language()).isEqualTo(Language.EN);
        assertThat(result.requestedLanguage()).isEqualTo(Language.IT);
        assertThat(result.entry()).isEqualTo("lost the plot");
        assertThat(result.miss()).isEqualTo(miss);
        verify(dictionary, never()).want(anyString(), anyString());
    }

    @Test
    void neverRedirectsContextualLookupWhenSentenceContextIsProvided() {
        when(dictionary.lookup("fr", "word")).thenReturn(Optional.empty());

        var result = service.lookup("word", "Il a dit un word bizarre.", Language.FR, Language.EN);

        assertThat(result.language()).isEqualTo(Language.FR);
        assertThat(result.requestedLanguage()).isNull();
        assertThat(result.senses()).isEmpty();
        verify(dictionary, never()).matchingLanguages(anyString(), anyString());
        verify(lookupRecorder).record("word", Language.FR, Language.EN, AnsweredBy.NOTHING, null);
    }

    @Test
    void flagsScriptMismatchAndSkipsExternalProvidersWhenAlphabetCannotBelongToLanguage() {
        when(dictionary.matchingLanguages("fr", "їжак")).thenReturn(List.of());

        var result = service.lookup("їжак", null, Language.FR, Language.UK);

        assertThat(result.language()).isEqualTo(Language.FR);
        assertThat(result.senses()).isEmpty();
        assertThat(result.scriptMismatch()).isTrue();
        verify(dictionary, never()).lookup(anyString(), anyString());
        verify(lookupRecorder, never()).record(anyString(), any(), any(), any(), any());
    }

    private static LexemeView lexeme(
            String headword, String pos, List<PronunciationView> pronunciations, List<SenseView> senses) {
        return lexeme(headword, pos, null, pronunciations, senses);
    }

    private static LexemeView lexeme(
            String headword, String pos, Double zipf, List<PronunciationView> pronunciations, List<SenseView> senses) {
        return new LexemeView(
                UUID.randomUUID(),
                headword,
                headword,
                pos,
                1,
                "word",
                Map.of(),
                null,
                null,
                null,
                zipf,
                "provisional",
                null,
                List.of(new FormView(UUID.randomUUID(), headword, Map.of(), null, null, null, null, null, null)),
                pronunciations,
                senses,
                List.of(),
                List.of(),
                List.of(),
                new Capabilities(true, true, !pronunciations.isEmpty(), false, false, false),
                null);
    }

    private static PronunciationView pronunciation(
            UUID formId, String variety, int rank, String ipa, List<ClipView> clips) {
        return new PronunciationView(
                UUID.randomUUID(),
                formId,
                variety,
                rank,
                ipa,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "provisional",
                clips);
    }

    private static ClipView clip(UUID id, String status) {
        return new ClipView(
                id,
                "google",
                "Charon",
                new BigDecimal("1.00"),
                "mp3_44100_128",
                640,
                status,
                "/public/lexicon/clips/" + id);
    }

    private static SenseView sense(
            int position,
            String definition,
            String cefr,
            Map<String, List<GlossView>> glosses,
            List<ExampleView> examples) {
        return new SenseView(
                UUID.randomUUID(),
                UUID.randomUUID(),
                position,
                definition,
                cefr,
                "writer",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                glosses,
                examples,
                List.of(),
                Map.of());
    }

    private static List<String> differing(DiscoverPronunciationResponse pronunciation) {
        return pronunciation.segments().stream()
                .filter(IpaSegmentResponse::differs)
                .map(IpaSegmentResponse::text)
                .toList();
    }

    private static List<DiscoverPronunciationResponse> withoutSegments(
            List<DiscoverPronunciationResponse> pronunciations) {
        return pronunciations.stream()
                .map(pronunciation -> pronunciation.withSegments(null))
                .toList();
    }
}
