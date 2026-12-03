package com.almonium.learning.lexicon.flow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.controller.open.DiscoverController;
import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.mapper.DiscoverLexiconMapper;
import com.almonium.analyzer.analyzer.service.DiscoverLookupRecorder;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages.MemberLanguages;
import com.almonium.analyzer.analyzer.service.FrequencyService;
import com.almonium.analyzer.analyzer.service.LanguageProcessor;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.controller.internal.BooksSignature;
import com.almonium.learning.lexicon.controller.internal.LexiconPublicationController;
import com.almonium.learning.lexicon.controller.internal.SpellingIndexController;
import com.almonium.learning.lexicon.controller.open.LexiconOpenController;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.LocalDictionaryParts;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.SpellingBatchResult;
import com.almonium.learning.lexicon.mapper.LexiconEntryMapper;
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import com.almonium.learning.lexicon.repository.SpellingStore;
import com.almonium.learning.lexicon.service.EntrySchema;
import com.almonium.learning.lexicon.service.LexiconLookupService;
import com.almonium.learning.lexicon.service.LexiconPublicationService;
import com.almonium.learning.lexicon.service.SpellingIndexService;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

/**
 * A reader's word that is no headword, no listed form and no spelling an entry answers for. With its accents set
 * aside it may still be an entry; the index of spellings, loaded through its signed endpoint, may know it as a form
 * of a word that has one; and when nothing is found the Discover sheet says what the word is: one not written yet,
 * a name, a misspelling with the entries spelled nearly like it.
 */
@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Import({
    LexiconPublicationService.class,
    LexiconLookupService.class,
    LocalDictionaryParts.class,
    LexiconEntryMapper.class,
    EntrySchema.class,
    DiscoverLexiconMapper.class,
    SpellingStore.class,
    SpellingIndexService.class,
    LexiconMissFlowTest.Beans.class
})
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class LexiconMissFlowTest {
    private static final String SECRET = "test-publisher-secret";

    @TestConfiguration
    static class Beans {
        @Bean
        ObjectMapper objectMapper() {
            return new ObjectMapper();
        }

        @Bean
        BooksSignature booksSignature() {
            return new BooksSignature(SECRET);
        }

        @Bean
        LexiconPublicationController publicationController(
                LexiconPublicationService service,
                EntrySchema schema,
                BooksSignature signature,
                ObjectMapper objectMapper) {
            return new LexiconPublicationController(service, schema, signature, objectMapper);
        }

        @Bean
        SpellingIndexController spellingController(
                SpellingIndexService service, BooksSignature signature, ObjectMapper objectMapper) {
            return new SpellingIndexController(service, signature, objectMapper);
        }

        @Bean
        LexiconOpenController openController(Dictionary dictionary) {
            return new LexiconOpenController(dictionary);
        }

        @Bean
        LanguageProcessor languageProcessor() {
            return mock(LanguageProcessor.class);
        }

        @Bean
        DiscoverController discoverController(Dictionary dictionary, DiscoverLexiconMapper mapper) {
            DiscoverMemberLanguages memberLanguages = mock(DiscoverMemberLanguages.class);
            when(memberLanguages.current()).thenReturn(MemberLanguages.GUEST);
            FrequencyService frequencyService = mock(FrequencyService.class);
            return new DiscoverController(
                    frequencyService,
                    new DiscoverLookupService(
                            mock(LanguageProcessor.class),
                            frequencyService,
                            dictionary,
                            mapper,
                            mock(DiscoverLookupRecorder.class),
                            memberLanguages));
        }
    }

    @Autowired
    LexiconPublicationController publishing;

    @Autowired
    SpellingIndexController indexing;

    @Autowired
    LexiconOpenController reading;

    @Autowired
    DiscoverController discovering;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    JdbcTemplate jdbc;

    @BeforeEach
    void emptyLexicon() {
        jdbc.update("delete from lexicon.lexeme");
        jdbc.update("delete from lexicon.entry_version");
        jdbc.update("delete from lexicon.entry_alias");
        jdbc.update("delete from lexicon.spelling");
    }

    @Test
    void aWordTypedWithoutItsAccentsOrWithACurlyApostropheFindsItsEntry() {
        publish(entry("antenna"), respelled("antenné"), respelled("o'clock"));

        assertThat(lookup("en", "Antenne").lexemes())
                .extracting(LexiconEntryResponse.LexemeView::headword)
                .containsExactly("antenné");
        assertThat(lookup("en", "o’clock").lexemes())
                .extracting(LexiconEntryResponse.LexemeView::headword)
                .containsExactly("o'clock");
        // The spelling as typed wins when it is an entry itself: accents are set aside only for a word found nowhere.
        assertThat(lookup("en", "antenna").lexemes())
                .extracting(LexiconEntryResponse.LexemeView::headword)
                .containsExactly("antenna");
    }

    @Test
    void aFormNoEntryListsIsShownAsItsWordOnceTheIndexKnowsIt() {
        publish(entry("antenna"), entry("program"));
        assertThat(reading.entries("en", "antennas").getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

        index(
                "en",
                "build-1",
                true,
                row("antennas", null, "F", List.of("antenna"), "form"),
                row("antennes", "antennes", "A", List.of(), "alternative"),
                row("anténnes", null, "F", List.of("antenna"), "form"));

        assertThat(lookup("en", "Antennas").lexemes()).singleElement().satisfies(lexeme -> {
            assertThat(lexeme.headword()).isEqualTo("antenna");
            assertThat(lexeme.matchedForm().form()).isEqualTo("antennas");
            assertThat(lexeme.matchedForm().id()).isNull();
        });
        // The spelling as typed leads nowhere, and the one that differs from it by an accent is a form of antenna.
        assertThat(lookup("en", "antennes").lexemes())
                .singleElement()
                .satisfies(lexeme -> assertThat(lexeme.matchedForm().form()).isEqualTo("anténnes"));
        DiscoverLookupResponse sheet =
                discovering.lookup(Language.EN, Language.UK, "antennas", null).getBody();
        assertThat(sheet.provider()).isEqualTo(DiscoverLexiconMapper.PROVIDER);
        assertThat(sheet.senses()).isNotEmpty();
        assertThat(sheet.miss()).isNull();
    }

    @Test
    void aWordWithNoEntryIsSaidToBeUnwrittenANameOrAMisspelling() {
        publish(entry("antenna"), entry("program"));
        index(
                "en",
                "build-1",
                true,
                row("doomscroll", "doomscroll", "L", List.of(), null),
                row("flaneries", null, "F", List.of("flanerie"), "form"),
                row("flanerie", "flanerie", "L", List.of(), null),
                row("paris", null, "Fn", List.of("pari"), "form"),
                row("pari", "pari", "A", List.of(), "alternative"),
                row("david", "David", "LMN", List.of(), "name"),
                row("progarm", null, "X", List.of(), "shortened"),
                row("-ness", null, "P", List.of(), "fragment"));

        assertThat(miss("doomscroll")).isEqualTo(new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "doomscroll", List.of()));
        assertThat(miss("flaneries")).isEqualTo(new LexiconMiss(LexiconMissKind.NOT_WRITTEN, "flanerie", List.of()));
        assertThat(miss("Paris").kind()).isEqualTo(LexiconMissKind.NAME);
        assertThat(miss("david").kind()).isEqualTo(LexiconMissKind.NAME);
        assertThat(miss("-ness").kind()).isEqualTo(LexiconMissKind.FRAGMENT);

        // Two letters changed about are one slip, so program is offered for progarm; it is offered, not applied.
        LexiconMiss shortened = miss("progarm");
        assertThat(shortened.kind()).isEqualTo(LexiconMissKind.SHORTENED_OR_MISSPELLED);
        assertThat(shortened.suggestions())
                .extracting(LexiconSuggestion::headword)
                .containsExactly("program");

        // A spelling nothing knows is offered what is spelled nearly like it; a short one is near too much to offer.
        LexiconMiss unknown = miss("antena");
        assertThat(unknown.kind()).isEqualTo(LexiconMissKind.UNKNOWN);
        assertThat(unknown.suggestions())
                .extracting(LexiconSuggestion::headword)
                .containsExactly("antenna");
        assertThat(miss("qqqzz")).isEqualTo(new LexiconMiss(LexiconMissKind.UNKNOWN, null, List.of()));
        assertThat(miss("ant").suggestions()).isEmpty();
    }

    @Test
    void aNewBuildOfTheIndexReplacesTheOlderOne() {
        index(
                "en",
                "build-1",
                true,
                row("walked", null, "F", List.of("walk"), "form"),
                row("gone", null, "F", List.of("go"), "form"));
        SpellingBatchResult first = index("en", "build-2", false, row("Walked", null, "F", List.of("walk"), "form"));
        assertThat(first).isEqualTo(new SpellingBatchResult(1, 0));
        assertThat(spellings()).containsExactly("gone build-1", "walked build-2");

        SpellingBatchResult last = index("en", "build-2", true, row("went", null, "F", List.of("go"), "form"));
        assertThat(last).isEqualTo(new SpellingBatchResult(1, 1));
        assertThat(spellings()).containsExactly("walked build-2", "went build-2");
    }

    private List<String> spellings() {
        return jdbc.queryForList(
                "select spelling || ' ' || build from lexicon.spelling order by spelling", String.class);
    }

    private LexiconMiss miss(String word) {
        DiscoverLookupResponse sheet =
                discovering.lookup(Language.EN, Language.UK, word, null).getBody();
        assertThat(sheet.senses()).isEmpty();
        return sheet.miss();
    }

    private LexiconEntryResponse lookup(String language, String text) {
        ResponseEntity<LexiconEntryResponse> response = reading.entries(language, text);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        return response.getBody();
    }

    private ObjectNode row(String spelling, String word, String flags, List<String> lemmas, String unfit) {
        ObjectNode row = objectMapper.createObjectNode();
        row.put("spelling", spelling);
        row.put("word", word);
        row.put("flags", flags);
        ArrayNode of = row.putArray("lemmas");
        lemmas.forEach(of::add);
        row.put("unfit", unfit);
        return row;
    }

    private SpellingBatchResult index(String language, String build, boolean last, ObjectNode... rows) {
        ObjectNode batch = objectMapper.createObjectNode();
        batch.put("language", language);
        batch.put("build", build);
        batch.put("last", last);
        ArrayNode spellings = batch.putArray("spellings");
        for (ObjectNode row : rows) {
            spellings.add(row);
        }
        byte[] body = objectMapper.writeValueAsBytes(batch);
        long timestamp = System.currentTimeMillis() / 1000;
        return indexing.put(timestamp, sign(timestamp, body), body);
    }

    private void publish(ObjectNode... entries) {
        ArrayNode batch = objectMapper.createArrayNode();
        for (ObjectNode entry : entries) {
            ObjectNode publication = batch.addObject();
            publication.put("writer", "cc-claude-opus-5-5-v4");
            publication.set("entry", entry);
            publication.put("built_at", "2026-10-12T10:00:00Z");
        }
        byte[] body = objectMapper.writeValueAsBytes(batch);
        long timestamp = System.currentTimeMillis() / 1000;
        ResponseEntity<?> response = publishing.publish(timestamp, sign(timestamp, body), body);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().toString()).doesNotContain("accepted=false");
    }

    private ObjectNode entry(String headword) {
        try {
            return (ObjectNode) objectMapper.readTree(
                    new ClassPathResource("lexicon/" + headword + ".json").getContentAsByteArray());
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    /** The antenna entry under another spelling, as an entry of its own: its own ids, and no forms of antenna. */
    private ObjectNode respelled(String spelling) {
        ObjectNode entry = entry("antenna");
        entry.put("headword", spelling);
        ObjectNode lexeme = (ObjectNode) entry.get("lexemes").get(0);
        lexeme.put("lemma", spelling);
        lexeme.put(
                "id",
                UUID.nameUUIDFromBytes(spelling.getBytes(StandardCharsets.UTF_8))
                        .toString());
        lexeme.remove("forms");
        int number = 0;
        for (JsonNode sense : lexeme.get("senses")) {
            ((ObjectNode) sense)
                    .put(
                            "id",
                            UUID.nameUUIDFromBytes((spelling + number++).getBytes(StandardCharsets.UTF_8))
                                    .toString());
        }
        return entry;
    }

    private static String sign(long timestamp, byte[] body) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            mac.update((timestamp + ".").getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(mac.doFinal(body));
        } catch (Exception exception) {
            throw new IllegalStateException(exception);
        }
    }
}
