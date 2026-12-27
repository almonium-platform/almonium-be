package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Against a stand-in SPARQL endpoint: what one import reads, and how a busy endpoint is waited out. */
class WikidataCatalogSourceTest {
    HttpServer server;
    final Deque<Integer> refusals = new ArrayDeque<>();
    /** Answers to give as QLever gives a timed-out query: status 200 and a JSON error. */
    final AtomicInteger timeouts = new AtomicInteger();

    static final String TIMEOUT_BODY = """
            {
                "exception": "Operation timed out. Last operation: Sort (internal order) on ?w ?label",
                "resultsize": 0
            }
            """;
    final AtomicInteger requests = new AtomicInteger();

    static final String E = "<http://www.wikidata.org/entity/";

    @BeforeEach
    void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/sparql", exchange -> {
            requests.incrementAndGet();
            String query = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Integer refusal = refusals.poll();
            boolean timedOut = refusal == null && timeouts.getAndUpdate(left -> Math.max(0, left - 1)) > 0;
            byte[] body = refusal != null
                    ? new byte[0]
                    : timedOut
                            ? TIMEOUT_BODY.getBytes(StandardCharsets.UTF_8)
                            : answer(java.net.URLDecoder.decode(query, StandardCharsets.UTF_8));
            exchange.sendResponseHeaders(refusal != null ? refusal : 200, body.length == 0 ? -1 : body.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(body);
            }
        });
        server.start();
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    /** One row per query shape, told apart by what each query selects. */
    static byte[] answer(String query) {
        String rows;
        if (query.contains("VALUES (?a ?lang) { (wd:Q1 \"ja\") ")) {
            rows = "?a\t?name\n" + E + "Q1>\t\"作家\"@ja\n";
        } else if (query.contains("pq:P1545")) {
            rows = "?w\t?s\t?position\n" + E + "Q25338>\t" + E + "Q8337>\t\"2\"\n" + E + "Q25338>\t" + E + "Q100>\t\n";
        } else if (query.contains("?nameMul") && query.contains("wdt:P179")) {
            rows = "?s\t?nameEn\t?nameMul\t?nameAny\n" + E + "Q8337>\t\t\"Harry Potter\"@mul\t\"Гаррі Поттер\"@uk\n";
        } else if (query.contains("?france") && query.contains("P655")) {
            rows = "?a\t?nameEn\t?nameMul\t?nameAny\t?b\t?d\t?france\n" + E
                    + "Q99>\t\"Katherine Woods\"@en\t\t\t1886\t1968\t0\n";
        } else if (query.contains("SELECT DISTINCT ?e ?a")) {
            rows = "?e\t?a\n" + E + "Q1>\t" + E + "Q99>\n";
        } else if (query.contains("SELECT DISTINCT ?w ?e ?article")) {
            rows = "?w\t?e\t?article\n" + E + "Q25338>\t" + E
                    + "Q1>\t<https://en.wikisource.org/wiki/The_Little_Prince>\n";
        } else if (query.contains("SELECT DISTINCT ?w ?article")) {
            rows = "?w\t?article\n" + E + "Q25338>\t<https://fr.wikisource.org/wiki/Le_Petit_Prince>\n" + E
                    + "Q25338>\t<https://wikisource.org/wiki/Multilingual_page>\n";
        } else if (query.contains("?other")) {
            rows = "?w\t?lang\n" + E + "Q161531>\t\"ru\"\n";
        } else if (query.contains("P103")) {
            rows = "?w\t?lang\n" + E + "Q25338>\t\"en\"\n";
        } else if (query.contains("SELECT DISTINCT ?w WHERE { VALUES ?cls")) {
            rows = "?w\n" + E + "Q25338>\n";
        } else if (query.contains("AS ?p)")) {
            rows = "?w\t?l\t?lang\t?p\t?i\t?s\n" + E + "Q25338>\t151\t\"fr\"\t1943\t1942\t\n" + E
                    + "Q161531>\t200\t\"fr\"\t1869\t\t\n" + E + "Q478381>\t45\t\"ru\"\t\t\t1904\n";
        } else if (query.contains("SELECT DISTINCT ?w ?a")) {
            rows = "?w\t?a\n" + E + "Q25338>\t" + E + "Q2908>\n";
        } else if (query.contains("?france")) {
            rows = "?a\t?nameEn\t?nameMul\t?nameAny\t?b\t?d\t?france\n" + E
                    + "Q2908>\t\"Antoine de Saint-Exupéry\"@en\t\t\t1900\t1944\t1\n";
        } else if (query.contains("?manner")) {
            rows = "?a\n" + E + "Q2908>\n";
        } else if (query.contains("?publisher")) {
            rows = "?w\t?publisher\n" + E + "Q25338>\t\"Gallimard\"@en\n";
        } else if (query.contains("?gutenberg")) {
            rows = "?w\t?gutenberg\n";
        } else if (query.contains("= ?code")) {
            rows = "?w\t?label\n" + E + "Q25338>\t\"Le Petit Prince\"@fr\n";
        } else {
            rows = "?w\t?label\n" + E + "Q25338>\t\"The Little Prince\"@en\n";
        }
        return rows.getBytes(StandardCharsets.UTF_8);
    }

    WikidataCatalogSource source() {
        return new WikidataCatalogSource(
                "http://127.0.0.1:" + server.getAddress().getPort() + "/sparql",
                List.of("en", "fr"),
                List.of(Duration.ZERO, Duration.ZERO));
    }

    @Test
    void asksOnlyForTheRequestedAuthorAndLanguage() {
        var key = new WikidataCatalogSource.AuthorLanguage("Q1", "ja");
        assertThat(source().authorNames(List.of(key))).containsExactlyEntriesOf(Map.of(key, "作家"));
    }

    @Test
    void readsWorksAuthorsAndTitlesPreferringThePublicationYear() {
        var snapshot = source().fetch();

        assertThat(snapshot.works().get("Q25338").year()).isEqualTo(1943);
        // The work's own language wins over its author's native one.
        assertThat(snapshot.works().get("Q25338").languageCode()).isEqualTo("fr");
        assertThat(snapshot.works().get("Q25338").literary()).isTrue();
        assertThat(snapshot.authorsByWork().get("Q25338")).containsExactly("Q2908");
        assertThat(snapshot.people().get("Q2908").diedForFrance()).isTrue();
        assertThat(snapshot.people().get("Q2908").deathYear()).isEqualTo(1944);
        assertThat(snapshot.people().get("Q2908").repressed()).isTrue();
        assertThat(snapshot.publisherByWork()).containsEntry("Q25338", "Gallimard");
        assertThat(snapshot.wikisourceByWork().get("Q25338"))
                .containsExactlyInAnyOrder(
                        new WikidataCatalogSource.WikisourcePage(
                                "https://fr.wikisource.org/wiki/Le_Petit_Prince", "fr", null, List.of()),
                        new WikidataCatalogSource.WikisourcePage(
                                "https://en.wikisource.org/wiki/The_Little_Prince", "en", "Q1", List.of("Q99")));
        assertThat(snapshot.people().get("Q99").deathYear()).isEqualTo(1968);
        assertThat(snapshot.labelsByWork().get("Q25338"))
                .extracting(WikidataCatalogSource.Label::text)
                .containsExactlyInAnyOrder("The Little Prince", "Le Petit Prince");
    }

    @Test
    void aWorkGivenSeveralLanguagesIsInItsAuthorsNativeOne() {
        // Wikidata gives War and Peace both Russian and French, for its French passages; Tolstoy's is Russian.
        assertThat(source().fetch().works().get("Q161531").languageCode()).isEqualTo("ru");
    }

    @Test
    void aPlayWithNoPublicationOrWritingYearTakesItsFirstPerformance() {
        assertThat(source().fetch().works().get("Q478381").year()).isEqualTo(1904);
        assertThat(WikidataCatalogSource.year(1943, 1942, 1950)).isEqualTo(1943);
        assertThat(WikidataCatalogSource.year(null, 1942, 1950)).isEqualTo(1942);
        assertThat(WikidataCatalogSource.year(null, null, null)).isNull();
    }

    @Test
    void theKindsWikidataFilesClassicsUnderAreAsked() throws Exception {
        // Dramatic work (The Cherry Orchard), short novel (Кайдашева сім'я), literary cycle (The Tales of
        // Belkin), narrative poetry (Eneida): without them these works are missing from the catalogue.
        java.util.List<String> asked = new java.util.concurrent.CopyOnWriteArrayList<>();
        server.removeContext("/sparql");
        server.createContext("/sparql", exchange -> {
            String query = java.net.URLDecoder.decode(
                    new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8),
                    StandardCharsets.UTF_8);
            asked.add(query);
            byte[] body = answer(query);
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(body);
            }
        });

        source().fetch();

        assertThat(asked)
                .anySatisfy(query ->
                        assertThat(query).contains("wd:Q116476516", "wd:Q12799318", "wd:Q867335", "wd:Q474090"));
    }

    @Test
    void aWorkInARegionalFormOfALanguageKeepsTheLanguageAlone() {
        // The libraries call Pollyanna's text "en"; a work left as "en-us" would take it for a translation.
        assertThat(new WikidataCatalogSource.Work("Q1", 0, "en-us", 1913).languageCode())
                .isEqualTo("en");
        assertThat(new WikidataCatalogSource.Work("Q2", 0, "de-at", 1923, true).languageCode())
                .isEqualTo("de");
        assertThat(new WikidataCatalogSource.Work("Q3", 0, null, null).languageCode())
                .isNull();
    }

    @Test
    void aTimeoutAnsweredAsJsonIsAskedAgainNotReadAsRows() {
        timeouts.set(1);

        var snapshot = source().fetch();

        assertThat(snapshot.works()).containsKey("Q25338");
        assertThat(requests.get()).isEqualTo(17 + 1);
    }

    @Test
    void aTimeoutThatKeepsComingFailsTheImportWithQLeversReason() {
        timeouts.set(100);

        assertThatThrownBy(() -> source().fetch()).hasMessageContaining("Operation timed out");
    }

    @Test
    void aBusyEndpointIsAskedAgainAfterAPause() {
        refusals.add(429);
        refusals.add(503);

        var snapshot = source().fetch();

        assertThat(snapshot.works()).containsKey("Q25338");
        assertThat(requests.get()).isEqualTo(17 + 2);
    }

    @Test
    void anEndpointThatKeepsRefusingFailsTheImport() {
        refusals.addAll(List.of(429, 429, 429));

        assertThatThrownBy(() -> source().fetch()).hasMessageContaining("429");
    }

    @Test
    void readsTheSeriesAWorkIsPartOfNamedByItsLanguageNeutralLabel() {
        WikidataCatalogSource.Snapshot snapshot = source().fetch();
        // Q100 has no name, so the work keeps the named series.
        assertThat(snapshot.seriesByWork())
                .containsEntry("Q25338", new WikidataCatalogSource.SeriesMembership("Q8337", "Harry Potter", "2"));
    }

    @Test
    void aWorkInSeveralSeriesKeepsOneWithAPlaceThenTheSmallest() {
        var canon = new WikidataCatalogSource.SeriesMembership("QCANON", null, null);
        var collection = new WikidataCatalogSource.SeriesMembership("QCOLL", null, "3");
        var big = new WikidataCatalogSource.SeriesMembership("QBIG", null, "1");
        var small = new WikidataCatalogSource.SeriesMembership("QSMALL", null, "1");
        Map<String, String> names = Map.of("QCANON", "Canon", "QCOLL", "Collection", "QBIG", "Big", "QSMALL", "Small");

        var chosen = WikidataCatalogSource.chooseSeries(
                Map.of(
                        "story", List.of(canon, collection),
                        "other", List.of(canon),
                        "a", List.of(big, small),
                        "b", List.of(big),
                        "c", List.of(big)),
                names);

        assertThat(chosen.get("story").seriesId()).isEqualTo("QCOLL");
        assertThat(chosen.get("story").title()).isEqualTo("Collection");
        assertThat(chosen.get("other").seriesId()).isEqualTo("QCANON");
        assertThat(chosen.get("a").seriesId()).isEqualTo("QSMALL");
    }
}
