package com.almonium.learning.lexicon.door;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.infra.stats.repository.LanguagePulseStore.LemmaCount;
import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.lexicon.door.Dictionary.Reading;
import com.almonium.learning.lexicon.door.Dictionary.Reported;
import com.almonium.learning.lexicon.door.Dictionary.Standing;
import com.almonium.learning.lexicon.door.Dictionary.WordDetail;
import com.almonium.learning.lexicon.dto.response.AffixEntry;
import com.almonium.learning.lexicon.dto.response.EntryCount;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.Capabilities;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ClipView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ExampleView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.FormView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.GlossView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.Provenance;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.RelationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.SenseHistoryResponse.SenseVersion;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.dto.response.WordFormation;
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import com.almonium.learning.lexicon.model.enums.WantedState;
import com.almonium.learning.lexicon.repository.EntryReportStore.Target;
import com.almonium.learning.lexicon.repository.SenseComparisonStore.SenseFacts;
import com.almonium.learning.play.dto.response.HigherLowerWord;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.client.MockMvcClientHttpRequestFactory;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

/**
 * The backend asking the dictionary service, wired to a stand-in for its answering end: every question of
 * {@link Dictionary} goes over the wire with its arguments and comes back with its answer intact.
 */
class RemoteDictionaryTest {
    static final String SECRET = "test-publisher-secret";
    static final UUID KEY = UUID.fromString("6f900ca0-89af-50ea-a5ad-043ca90b0b0a");
    static final UUID LEXEME = UUID.fromString("1d41abd6-476a-5d4a-b8f7-6b966e79806e");

    final ObjectMapper objectMapper = new ObjectMapper();
    final Map<String, Object> answers = new LinkedHashMap<>();
    final List<Object> received = new ArrayList<>();
    final Dictionary held = mock(Dictionary.class, invocation -> {
        received.clear();
        received.addAll(Arrays.asList(invocation.getArguments()));
        return answers.get(invocation.getMethod().getName());
    });
    final Dictionary remote = remote(SECRET);

    record Case(Function<Dictionary, Object> ask, List<Object> with, Object answer) {}

    @Test
    void readsAnEntryFromADictionarySlotWithoutTheUsageFlag() {
        var entry = objectMapper.readValue("""
                {"language":"en","text":"record","lexemes":[]}
                """, LexiconEntryResponse.class);
        assertThat(entry.usageMatch()).isFalse();
    }

    @Test
    void everyQuestionTravelsWithItsArgumentsAndComesBackWithItsAnswer() {
        Map<String, Case> cases = new LinkedHashMap<>();
        cases.put(
                "formations",
                new Case(
                        d -> d.formations("en", "unkind"),
                        List.of("en", "unkind"),
                        List.of(new WordFormation("un-", "prefix", "kind", true))));
        cases.put(
                "affixes",
                new Case(
                        d -> d.affixes("en"),
                        List.of("en"),
                        List.of(new AffixEntry(
                                "en",
                                "in-",
                                "prefix",
                                List.of(new AffixEntry.AffixPattern(
                                        "adjective",
                                        "adjective",
                                        "Opposite",
                                        "Check the base.",
                                        List.of(new AffixEntry.AffixExample(
                                                "possible", "impossible", "cannot happen", true, false)),
                                        "restricted")),
                                "Check the opposite.",
                                List.of(new AffixEntry.Variant("im-", "Before p"))))));
        cases.put(
                "lookup", new Case(d -> d.lookup("en", "walked"), Arrays.asList("en", "walked"), Optional.of(entry())));
        cases.put(
                "explain",
                new Case(
                        d -> d.explain("fr", "flâneries"),
                        Arrays.asList("fr", "flâneries"),
                        new LexiconMiss(
                                LexiconMissKind.NOT_WRITTEN,
                                "flânerie",
                                List.of(new LexiconSuggestion("flâner", "VERB", null, "to stroll", 3.2)),
                                null,
                                true)));
        cases.put("recognizes", new Case(d -> d.recognizes("en", "look up"), List.of("en", "look up"), true));
        cases.put(
                "requestEntry",
                new Case(
                        d -> d.requestEntry("en", "look upon"),
                        List.of("en", "look upon"),
                        new Wanted("look upon", WantedState.QUEUED)));
        cases.put(
                "want",
                new Case(
                        d -> d.want("fr", "flâneries"),
                        Arrays.asList("fr", "flâneries"),
                        new Wanted("flânerie", WantedState.QUEUED)));
        cases.put(
                "awaited",
                new Case(
                        d -> d.awaited("fr", "flâneries", 10),
                        Arrays.asList("fr", "flâneries", 10),
                        new Wanted("flânerie", WantedState.WRITING)));
        cases.put(
                "awaitedSince",
                new Case(
                        d -> d.awaitedSince("fr", "flâneries", 10, "PREPARING"),
                        Arrays.asList("fr", "flâneries", 10, "PREPARING"),
                        new Wanted(
                                "flânerie",
                                WantedState.WRITING,
                                "GENERATING",
                                new Wanted.Draft("claim.1", List.of(new Wanted.DraftSense("A draft", "An example"))))));
        cases.put(
                "matchingLanguages",
                new Case(d -> d.matchingLanguages("en", "Haus"), Arrays.asList("en", "Haus"), List.of("de")));
        cases.put(
                "suggest",
                new Case(
                        d -> d.suggest("de", "Hau", null, 8),
                        Arrays.asList("de", "Hau", null, 8),
                        List.of(new LexiconSuggestion("Haus", "NOUN", "Neut", null, 5.5))));
        var rules = Map.of("topic", List.of("housing"));
        cases.put(
                "deckCount",
                new Case(d -> d.deckCount("en", rules), List.of("en", rules), new Dictionary.DeckCount(1, 2)));
        cases.put(
                "deck",
                new Case(
                        d -> d.deck("en", "uk", rules, 0, 20),
                        List.of("en", "uk", rules, 0, 20),
                        new Dictionary.DeckPage(
                                1,
                                List.of(new Dictionary.DeckSense(
                                        KEY, "house", "NOUN", "A1", "a building", null, "будинок")))));
        cases.put(
                "sample",
                new Case(
                        d -> d.sample("en", "uk", 40),
                        Arrays.asList("en", "uk", 40),
                        List.of(new HigherLowerWord("house", "будинок", 316.2, 412))));
        cases.put(
                "readings",
                new Case(
                        d -> d.readings("en", "en-GB"),
                        Arrays.asList("en", "en-GB"),
                        List.of(new Reading("bloke", "/bləʊk/", 3.4))));
        cases.put(
                "detail",
                new Case(
                        d -> d.detail("en", "en-GB", "bloke", null),
                        Arrays.asList("en", "en-GB", "bloke", null),
                        Optional.of(new WordDetail("bloke", "/bləʊk/", KEY, "NOUN", "a man", List.of("bloke")))));
        cases.put(
                "definition",
                new Case(d -> d.definition("en", "bloke"), Arrays.asList("en", "bloke"), Optional.of("a man")));
        cases.put(
                "publishedEntry",
                new Case(d -> d.publishedEntry("en", "walk"), List.of("en", "walk"), Optional.of(entry())));
        cases.put(
                "sitemapRevisions",
                new Case(
                        Dictionary::sitemapRevisions,
                        List.of(),
                        List.of(new Dictionary.LanguageRevision("en", "1234"))));
        cases.put(
                "sitemapWords",
                new Case(
                        d -> d.sitemapWords("fr", "c", 10),
                        List.of("fr", "c", 10),
                        List.of(new Dictionary.PublishedWord("café", java.time.Instant.EPOCH))));
        cases.put("lemmas", new Case(Dictionary::lemmas, List.of(), List.of(new LemmaCount("EN", 900))));
        cases.put("entryCounts", new Case(Dictionary::entryCounts, List.of(), List.of(new EntryCount("EN", 800))));
        cases.put(
                "senseTarget",
                new Case(
                        d -> d.senseTarget("en", KEY),
                        Arrays.asList("en", KEY),
                        Optional.of(new Target(LEXEME, "bloke", 3))));
        cases.put(
                "wordTarget",
                new Case(
                        d -> d.wordTarget("en", "bloke"),
                        Arrays.asList("en", "bloke"),
                        Optional.of(new Target(LEXEME, "bloke", 3))));
        List<Reported> reported = List.of(new Reported("en", "bloke", KEY), new Reported("de", "Haus", null));
        cases.put(
                "standing",
                new Case(
                        d -> d.standing(reported),
                        List.of(reported),
                        Arrays.asList(new Standing("a man", new BigDecimal("3.40"), 3), new Standing(null, null, 0))));
        cases.put(
                "senseTranslations",
                new Case(
                        d -> d.senseTranslations("en", "uk", List.of(KEY)),
                        List.of("en", "uk", List.of(KEY)),
                        Map.of(KEY, List.of("берег", "узбережжя"))));
        cases.put(
                "facts",
                new Case(
                        d -> d.facts(KEY),
                        List.of(KEY),
                        Optional.of(new SenseFacts(
                                KEY,
                                "en",
                                "bloke",
                                "NOUN",
                                null,
                                "a man",
                                "B2",
                                "{\"formality\": \"informal\"}",
                                null,
                                null,
                                null,
                                "[\"a nice bloke\"]",
                                null,
                                null,
                                List.of("He seems like a nice bloke.")))));
        cases.put(
                "senseVersions",
                new Case(
                        d -> d.senseVersions(KEY),
                        List.of(KEY),
                        List.of(
                                new SenseVersion(
                                        "en",
                                        "bloke",
                                        1,
                                        "writer",
                                        Instant.parse("2026-10-12T10:00:00Z"),
                                        Map.of("lemma", "bloke", "definition", "a man"),
                                        null),
                                new SenseVersion(
                                        "en", "bloke", 2, "writer", Instant.parse("2026-11-01T10:00:00Z"), null, ""))));

        assertThat(cases.keySet())
                .as("a question added to the dictionary is asked here too")
                .containsExactlyInAnyOrderElementsOf(Arrays.stream(Dictionary.class.getMethods())
                        .map(Method::getName)
                        .collect(Collectors.toSet()));
        cases.forEach((question, expected) -> {
            answers.put(question, expected.answer());
            assertThat(expected.ask().apply(remote)).as(question).isEqualTo(expected.answer());
            assertThat(received).as(question + " arguments").isEqualTo(expected.with());
        });
    }

    @Test
    void anAnswerOfNothingIsNothingHereToo() {
        answers.put("lookup", Optional.empty());
        answers.put("definition", Optional.empty());

        assertThat(remote.lookup("en", "zzz")).isEmpty();
        assertThat(remote.definition("en", "zzz")).isEmpty();
    }

    @Test
    void aBackendWithAnotherSecretIsNotAnswered() {
        assertThatThrownBy(() -> remote("another-secret").lookup("en", "walked"))
                .isInstanceOf(ApiIntegrationException.class)
                .hasMessageContaining("lookup")
                .hasCauseInstanceOf(HttpClientErrorException.Unauthorized.class);
        assertThat(received).isEmpty();
    }

    @Test
    void theBackendMustBeToldWhereTheDictionaryIs() {
        assertThatThrownBy(() -> new RemoteDictionary(
                        new RestTemplate(), new DictionaryWire(objectMapper), Clock.systemUTC(), " ", SECRET))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("app.lexicon.url");
    }

    private Dictionary remote(String secret) {
        DictionaryWire wire = new DictionaryWire(objectMapper);
        DictionaryStandIn controller = new DictionaryStandIn(held, new StudioSignature(SECRET), objectMapper);
        RestTemplate restTemplate = new RestTemplate(new MockMvcClientHttpRequestFactory(
                MockMvcBuilders.standaloneSetup(controller).build()));
        return new RemoteDictionary(restTemplate, wire, Clock.systemUTC(), "https://lexicon.example.test/", secret);
    }

    private static LexiconEntryResponse entry() {
        FormView form = new FormView(
                UUID.randomUUID(),
                "walked",
                Map.of("Tense", "Past"),
                List.of("en-GB"),
                List.of(KEY),
                null,
                null,
                null,
                "often");
        PronunciationView pronunciation = new PronunciationView(
                UUID.randomUUID(),
                null,
                "en-GB",
                1,
                "/wɔːk/",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "VERIFIED",
                List.of(new ClipView(
                        UUID.randomUUID(),
                        "engine",
                        "voice",
                        new BigDecimal("0.90"),
                        "mp3",
                        640,
                        "VERIFIED",
                        "/public/lexicon/clips/x")));
        SenseView sense = new SenseView(
                UUID.randomUUID(),
                KEY,
                1,
                "to move on foot",
                "A1",
                "writer",
                Map.of("formality", "neutral"),
                Map.of("transitivity", "intransitive"),
                List.of("walk to sth"),
                List.of(Map.of("frame", "walk to sth")),
                List.of("walk the dog"),
                List.of(Map.of("lemma", "run")),
                null,
                null,
                List.of(),
                Map.of("uk", List.of(new GlossView("ходити", true, null, null))),
                List.of(new ExampleView("She walked home.", "writer", Map.of("uk", "Вона пішла додому."))),
                List.of(),
                Map.of("pl", "nie tłumaczy się"));
        LexemeView lexeme = new LexemeView(
                LEXEME,
                "walk",
                "walk",
                "VERB",
                1,
                "word",
                Map.of(),
                List.of(),
                List.of(),
                null,
                5.4,
                "PUBLISHED",
                form,
                List.of(form),
                List.of(pronunciation),
                List.of(sense),
                List.of(new RelationView("synonym", "stroll", "VERB", null, "writer", List.of(1), null)),
                List.of(),
                List.of(),
                new Capabilities(true, true, true, true, false, true),
                new Provenance("writer", "model", "v4.9", "r1", "4", 3, Instant.parse("2026-10-12T10:00:00Z")));
        return new LexiconEntryResponse("en", "walked", List.of(lexeme));
    }
}
