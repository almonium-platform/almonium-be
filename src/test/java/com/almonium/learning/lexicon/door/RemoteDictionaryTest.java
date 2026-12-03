package com.almonium.learning.lexicon.door;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.infra.stats.repository.LanguagePulseStore.LemmaCount;
import com.almonium.learning.book.controller.internal.BooksSignature;
import com.almonium.learning.lexicon.controller.internal.DictionaryAskController;
import com.almonium.learning.lexicon.door.Dictionary.Reported;
import com.almonium.learning.lexicon.door.Dictionary.Standing;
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
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import com.almonium.learning.lexicon.repository.EntryReportStore.Target;
import com.almonium.learning.lexicon.repository.SenseComparisonStore.SenseFacts;
import com.almonium.learning.play.dto.response.HigherLowerWord;
import com.almonium.learning.play.repository.SpellTheSoundStore.Reading;
import com.almonium.learning.play.repository.SpellTheSoundStore.WordDetail;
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
 * A backend that asks another for the dictionary, wired to the real endpoint of a backend that holds one: every
 * question of {@link Dictionary} goes over the wire with its arguments and comes back with its answer intact.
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
    void everyQuestionTravelsWithItsArgumentsAndComesBackWithItsAnswer() {
        Map<String, Case> cases = new LinkedHashMap<>();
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
                                List.of(new LexiconSuggestion("flâner", "VERB", null, "to stroll", 3.2)))));
        cases.put(
                "matchingLanguages",
                new Case(d -> d.matchingLanguages("en", "Haus"), Arrays.asList("en", "Haus"), List.of("de")));
        cases.put(
                "suggest",
                new Case(
                        d -> d.suggest("de", "Hau", null, 8),
                        Arrays.asList("de", "Hau", null, 8),
                        List.of(new LexiconSuggestion("Haus", "NOUN", "Neut", null, 5.5))));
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
        cases.put("lemmas", new Case(Dictionary::lemmas, List.of(), List.of(new LemmaCount("EN", 900))));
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
    void whatIsNotAQuestionOfTheDictionaryIsRefused() {
        DictionaryAnswers answering = new DictionaryAnswers(held, new DictionaryWire(objectMapper));

        assertThat(status(answering, "{\"ask\":\"hashCode\",\"with\":[]}")).isEqualTo(400);
        assertThat(status(answering, "{\"ask\":\"lookup\",\"with\":[\"en\"]}")).isEqualTo(400);
        assertThat(status(answering, "{\"ask\":\"suggest\",\"with\":[\"en\",\"ho\",null,null]}"))
                .isEqualTo(400);
        assertThat(status(answering, "[1]")).isEqualTo(400);
        assertThat(status(answering, "not json")).isEqualTo(400);
        assertThat(received).isEmpty();
    }

    @Test
    void aBackendToldToAskMustBeToldWhom() {
        assertThatThrownBy(() -> new RemoteDictionary(
                        new RestTemplate(),
                        new BooksSignature(SECRET),
                        new DictionaryWire(objectMapper),
                        Clock.systemUTC(),
                        " "))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("app.lexicon.remote-url");
    }

    private static int status(DictionaryAnswers answering, String body) {
        try {
            answering.to(body.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return 200;
        } catch (org.springframework.web.server.ResponseStatusException exception) {
            return exception.getStatusCode().value();
        }
    }

    private Dictionary remote(String secret) {
        DictionaryWire wire = new DictionaryWire(objectMapper);
        DictionaryAskController controller =
                new DictionaryAskController(new DictionaryAnswers(held, wire), new BooksSignature(SECRET));
        RestTemplate restTemplate = new RestTemplate(new MockMvcClientHttpRequestFactory(
                MockMvcBuilders.standaloneSetup(controller).build()));
        return new RemoteDictionary(
                restTemplate, new BooksSignature(secret), wire, Clock.systemUTC(), "https://api.example.test/");
    }

    private static LexiconEntryResponse entry() {
        FormView form = new FormView(
                UUID.randomUUID(), "walked", Map.of("Tense", "Past"), List.of("en-GB"), List.of(KEY), null, null, null);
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
                Map.of("uk", List.of(new GlossView("ходити", true, null))),
                List.of(new ExampleView("She walked home.", "writer", Map.of("uk", "Вона пішла додому."))),
                List.of());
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
                List.of(new RelationView("synonym", "stroll", "VERB", null, "writer", List.of(1))),
                List.of(),
                List.of(),
                new Capabilities(true, true, true, true, false, true),
                new Provenance("writer", "model", "v4.9", "r1", "4", 3, Instant.parse("2026-10-12T10:00:00Z")));
        return new LexiconEntryResponse("en", "walked", List.of(lexeme));
    }
}
