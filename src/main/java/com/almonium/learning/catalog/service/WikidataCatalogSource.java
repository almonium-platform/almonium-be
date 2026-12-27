package com.almonium.learning.catalog.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestClient;

/**
 * Notable literary works from Wikidata, through a SPARQL endpoint (QLever by default: the public Wikidata query
 * service times out on queries this size). A work is notable when at least one Wikipedia has an article on it. Five
 * flat queries instead of one joined one, so no query multiplies rows.
 */
@Slf4j
@Component
public class WikidataCatalogSource {
    /**
     * Literary work, novel, novella, short story, poem, play, poetry and story collections, fairy tale, epic, book;
     * then the kinds Wikidata files many classics under instead: dramatic work (The Cherry Orchard), short novel
     * (the Ukrainian and Russian повість: Кайдашева сім'я), literary cycle (The Tales of Belkin) and narrative
     * poetry (Kotliarevsky's Eneida).
     */
    private static final String LITERARY_CLASSES = "wd:Q7725634 wd:Q8261 wd:Q149537 wd:Q49084 wd:Q5185279 "
            + "wd:Q25379 wd:Q1279564 wd:Q1371849 wd:Q699 wd:Q37484 "
            + "wd:Q116476516 wd:Q12799318 wd:Q867335 wd:Q474090";

    /** The literary classes plus the generic book and written work, which also hold non-fiction. */
    private static final String WORK_CLASSES = LITERARY_CLASSES + " wd:Q571 wd:Q47461344";

    /** "Mort pour la France", as an award received (P166). */
    private static final String DIED_FOR_FRANCE = "wd:Q3324507";

    private static final String PREFIXES = """
            PREFIX wdt: <http://www.wikidata.org/prop/direct/>
            PREFIX wd: <http://www.wikidata.org/entity/>
            PREFIX wikibase: <http://wikiba.se/ontology#>
            PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
            PREFIX schema: <http://schema.org/>
            PREFIX p: <http://www.wikidata.org/prop/>
            PREFIX ps: <http://www.wikidata.org/prop/statement/>
            PREFIX pq: <http://www.wikidata.org/prop/qualifier/>
            """;

    // QLever drops every row when wikibase:sitelinks is compared directly; adding zero first works.
    private static final String NOTABLE_WORK = "VALUES ?cls { " + WORK_CLASSES + " } ?w wdt:P31 ?cls . "
            + "?w wikibase:sitelinks ?links . BIND(?links + 0 AS ?linkCount) FILTER(?linkCount > 0) ";

    /** How long to wait before each retry of a refused query. */
    static final List<Duration> RETRY_PAUSES =
            List.of(Duration.ofSeconds(30), Duration.ofMinutes(1), Duration.ofMinutes(2));

    private final List<Duration> retryPauses;
    private final RestClient restClient;
    private final String endpoint;
    private final List<String> titleLanguages;

    @Autowired
    public WikidataCatalogSource(
            @Value("${app.catalog.sparql-url:https://qlever.dev/api/wikidata}") String endpoint,
            @Value("${app.catalog.title-languages:en,mul,de,uk,ru,fr,es,it,pl,pt,nl,cs,sv}")
                    List<String> titleLanguages) {
        this(endpoint, titleLanguages, RETRY_PAUSES);
    }

    WikidataCatalogSource(String endpoint, List<String> titleLanguages, List<Duration> retryPauses) {
        this.retryPauses = List.copyOf(retryPauses);
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofMinutes(10));
        this.restClient = RestClient.builder().requestFactory(factory).build();
        this.endpoint = endpoint;
        this.titleLanguages = titleLanguages;
    }

    /** {@code literary}: a novel, play, poem, story or other literary work, not only a generic book. */
    public record Work(String id, int popularity, String languageCode, Integer year, boolean literary) {
        /**
         * Wikidata names a regional form for some works ("en-us" for Pollyanna, "de-at" for Bambi). The libraries
         * name a text's language without one, so the work keeps the language alone; otherwise its own text reads
         * as a translation.
         */
        public Work {
            if (languageCode != null && languageCode.indexOf('-') > 0) {
                languageCode = languageCode.substring(0, languageCode.indexOf('-'));
            }
        }

        public Work(String id, int popularity, String languageCode, Integer year) {
            this(id, popularity, languageCode, year, false);
        }
    }

    /** {@code repressed}: a Soviet author who died a violent death in 1930–1953, the years of the purges. */
    public record Person(
            String id, String name, Integer birthYear, Integer deathYear, boolean diedForFrance, boolean repressed) {
        public Person(String id, String name, Integer birthYear, Integer deathYear, boolean diedForFrance) {
            this(id, name, birthYear, deathYear, diedForFrance, false);
        }
    }

    public record Label(String workId, String text, String language) {}

    /** The series a work is part of (P179), and its place in it (the P1545 qualifier) as Wikidata writes it. */
    public record SeriesMembership(String seriesId, String title, String position) {}

    /** A Wikisource page with a text of the work: the whole work, or one edition of it with that edition's translators. */
    public record WikisourcePage(String url, String language, String editionId, List<String> translatorIds) {}

    /** Everything one import needs, keyed by Q-id. */
    public record Snapshot(
            Map<String, Work> works,
            Map<String, List<String>> authorsByWork,
            Map<String, Person> people,
            Map<String, List<Label>> labelsByWork,
            Map<String, Integer> gutenbergByWork,
            Map<String, String> publisherByWork,
            Map<String, List<WikisourcePage>> wikisourceByWork,
            Map<String, SeriesMembership> seriesByWork) {

        public Snapshot(
                Map<String, Work> works,
                Map<String, List<String>> authorsByWork,
                Map<String, Person> people,
                Map<String, List<Label>> labelsByWork,
                Map<String, Integer> gutenbergByWork,
                Map<String, String> publisherByWork,
                Map<String, List<WikisourcePage>> wikisourceByWork) {
            this(
                    works,
                    authorsByWork,
                    people,
                    labelsByWork,
                    gutenbergByWork,
                    publisherByWork,
                    wikisourceByWork,
                    Map.of());
        }

        public Snapshot(
                Map<String, Work> works,
                Map<String, List<String>> authorsByWork,
                Map<String, Person> people,
                Map<String, List<Label>> labelsByWork,
                Map<String, Integer> gutenbergByWork) {
            this(works, authorsByWork, people, labelsByWork, gutenbergByWork, Map.of(), Map.of(), Map.of());
        }
    }

    public Snapshot fetch() {
        Map<String, Work> works = new HashMap<>();
        query(
                "SELECT ?w (SAMPLE(?links) AS ?l) (SAMPLE(?code) AS ?lang) (MIN(YEAR(?published)) AS ?p) "
                        + "(MIN(YEAR(?made)) AS ?i) (MIN(YEAR(?staged)) AS ?s) WHERE { "
                        + NOTABLE_WORK
                        + "OPTIONAL { ?w wdt:P407 ?language . ?language wdt:P424 ?code } "
                        + "OPTIONAL { ?w wdt:P577 ?published } OPTIONAL { ?w wdt:P571 ?made } "
                        + "OPTIONAL { ?w wdt:P1191 ?staged } } GROUP BY ?w",
                cells -> {
                    Integer links = SparqlTsv.integer(SparqlTsv.value(cells.get(1)));
                    works.put(
                            SparqlTsv.value(cells.get(0)),
                            new Work(
                                    SparqlTsv.value(cells.get(0)),
                                    links == null ? 0 : links,
                                    emptyToNull(SparqlTsv.value(cells.get(2))),
                                    year(
                                            SparqlTsv.integer(SparqlTsv.value(cells.get(3))),
                                            SparqlTsv.integer(SparqlTsv.value(cells.get(4))),
                                            SparqlTsv.integer(SparqlTsv.value(cells.get(5))))));
                });

        // A work Wikidata gives several languages (War and Peace: Russian and French, for its French passages)
        // is in its author's native language when that is one of them and the author has exactly one.
        query(
                "SELECT ?w (SAMPLE(?code) AS ?lang) WHERE { " + NOTABLE_WORK
                        + "?w wdt:P407 ?one , ?other . FILTER(?one != ?other) ?w wdt:P50 ?a . "
                        + "?a wdt:P103 ?native . ?w wdt:P407 ?native . ?native wdt:P424 ?code } "
                        + "GROUP BY ?w HAVING (COUNT(DISTINCT ?code) = 1)",
                cells -> works.computeIfPresent(
                        SparqlTsv.value(cells.get(0)),
                        (id, work) -> new Work(
                                id, work.popularity(), SparqlTsv.value(cells.get(1)), work.year(), work.literary())));

        // A work with no language of its own takes its author's native language when there is exactly one:
        // War and Peace records none, Tolstoy's is Russian.
        query(
                "SELECT ?w (SAMPLE(?code) AS ?lang) WHERE { " + NOTABLE_WORK
                        + "FILTER NOT EXISTS { ?w wdt:P407 ?own } ?w wdt:P50 ?a . ?a wdt:P103 ?native . "
                        + "?native wdt:P424 ?code } GROUP BY ?w HAVING (COUNT(DISTINCT ?code) = 1)",
                cells -> works.computeIfPresent(
                        SparqlTsv.value(cells.get(0)),
                        (id, work) -> work.languageCode() != null
                                ? work
                                : new Work(
                                        id,
                                        work.popularity(),
                                        SparqlTsv.value(cells.get(1)),
                                        work.year(),
                                        work.literary())));
        query(
                "SELECT DISTINCT ?w WHERE { VALUES ?cls { " + LITERARY_CLASSES + " } ?w wdt:P31 ?cls . "
                        + "?w wikibase:sitelinks ?links . BIND(?links + 0 AS ?linkCount) FILTER(?linkCount > 0) }",
                cells -> works.computeIfPresent(
                        SparqlTsv.value(cells.get(0)),
                        (id, work) -> new Work(id, work.popularity(), work.languageCode(), work.year(), true)));

        Map<String, List<String>> authorsByWork = new HashMap<>();
        query(
                "SELECT DISTINCT ?w ?a WHERE { " + NOTABLE_WORK + "?w wdt:P50 ?a }",
                cells -> authorsByWork
                        .computeIfAbsent(SparqlTsv.value(cells.get(0)), key -> new ArrayList<>())
                        .add(SparqlTsv.value(cells.get(1))));

        Map<String, Person> people = new HashMap<>();
        readPeople("SELECT DISTINCT ?a WHERE { " + NOTABLE_WORK + "?w wdt:P50 ?a }", people);

        // Soviet citizens (USSR, Ukrainian SSR, Russian SFSR) whose manner of death was capital punishment, homicide or
        // "unnatural death", dying in 1930–1953: the purges' victims, many rehabilitated after death.
        query(
                "SELECT DISTINCT ?a WHERE { { SELECT DISTINCT ?a WHERE { " + NOTABLE_WORK + "?w wdt:P50 ?a } } "
                        + "?a wdt:P570 ?died . BIND(YEAR(?died) AS ?y) FILTER(?y >= 1930 && ?y <= 1953) "
                        + "?a wdt:P27 ?country . FILTER(?country IN (wd:Q15180, wd:Q133356, wd:Q2184)) "
                        + "?a wdt:P1196 ?manner . FILTER(?manner IN (wd:Q8454, wd:Q855919, wd:Q149086)) }",
                cells -> people.computeIfPresent(
                        SparqlTsv.value(cells.get(0)),
                        (id, person) -> new Person(
                                person.id(),
                                person.name(),
                                person.birthYear(),
                                person.deathYear(),
                                person.diedForFrance(),
                                true)));

        Map<String, List<Label>> labelsByWork = new HashMap<>();
        Consumer<List<String>> label = raw -> {
            String workId = SparqlTsv.value(raw.get(0));
            labelsByWork
                    .computeIfAbsent(workId, key -> new ArrayList<>())
                    .add(new Label(workId, SparqlTsv.value(raw.get(1)), SparqlTsv.language(raw.get(1))));
        };
        String languages = String.join(
                ", ", titleLanguages.stream().map(code -> "\"" + code + "\"").toList());
        query(
                "SELECT DISTINCT ?w ?label WHERE { " + NOTABLE_WORK + "?w rdfs:label ?label "
                        + "FILTER(LANG(?label) IN (" + languages + ")) }",
                label);
        // The title in the work's own language, whatever that language is.
        query(
                "SELECT DISTINCT ?w ?label WHERE { " + NOTABLE_WORK
                        + "?w wdt:P407 ?language . ?language wdt:P424 ?code . ?w rdfs:label ?label "
                        + "FILTER(LANG(?label) = ?code) }",
                label);

        Map<String, Integer> gutenbergByWork = new HashMap<>();
        query(
                "SELECT ?w (MIN(?g) AS ?gutenberg) WHERE { " + NOTABLE_WORK + "?w wdt:P2034 ?id . "
                        + "BIND(xsd:integer(?id) AS ?g) } GROUP BY ?w",
                cells -> {
                    Integer id = SparqlTsv.integer(SparqlTsv.value(cells.get(1)));
                    if (id != null) {
                        gutenbergByWork.put(SparqlTsv.value(cells.get(0)), id);
                    }
                });

        // Free texts on Wikisource: pages about the work itself, and pages about one of its editions (usually a
        // translation), whose translators' lives decide whether that text is free.
        Map<String, List<WikisourcePage>> wikisourceByWork = new HashMap<>();
        String onWikisource = "?article schema:isPartOf ?site . FILTER(CONTAINS(STR(?site), \"wikisource.org\")) ";
        query(
                "SELECT DISTINCT ?w ?article WHERE { " + NOTABLE_WORK + "?article schema:about ?w . " + onWikisource
                        + "}",
                cells -> addPage(wikisourceByWork, SparqlTsv.value(cells.get(0)), SparqlTsv.value(cells.get(1)), null));
        query(
                "SELECT DISTINCT ?w ?e ?article WHERE { " + NOTABLE_WORK
                        + "?e wdt:P629 ?w . ?article schema:about ?e . " + onWikisource + "}",
                cells -> addPage(
                        wikisourceByWork,
                        SparqlTsv.value(cells.get(0)),
                        SparqlTsv.value(cells.get(2)),
                        SparqlTsv.value(cells.get(1))));
        Map<String, List<String>> translatorsByEdition = new HashMap<>();
        String translatedEditions = "SELECT DISTINCT ?e ?a WHERE { " + NOTABLE_WORK + "?e wdt:P629 ?w . "
                + "?article schema:about ?e . " + onWikisource + "?e wdt:P655 ?a }";
        query(
                translatedEditions,
                cells -> translatorsByEdition
                        .computeIfAbsent(SparqlTsv.value(cells.get(0)), key -> new ArrayList<>())
                        .add(SparqlTsv.value(cells.get(1))));
        readPeople(
                "SELECT DISTINCT ?a WHERE { " + translatedEditions.substring("SELECT DISTINCT ?e ?a WHERE { ".length()),
                people);
        wikisourceByWork.replaceAll((work, pages) -> pages.stream()
                .map(page -> page.editionId() == null
                        ? page
                        : new WikisourcePage(
                                page.url(),
                                page.language(),
                                page.editionId(),
                                translatorsByEdition.getOrDefault(page.editionId(), List.of())))
                .toList());

        // The publisher, for the /ops demand page's "Rights holder" column: research, not a verdict.
        Map<String, String> publisherByWork = new HashMap<>();
        query(
                "SELECT ?w (SAMPLE(?name) AS ?publisher) WHERE { " + NOTABLE_WORK + "?w wdt:P123 ?p . "
                        + "?p rdfs:label ?name FILTER(LANG(?name) = \"en\") } GROUP BY ?w",
                cells -> {
                    String publisher = SparqlTsv.value(cells.get(1));
                    if (!publisher.isEmpty()) {
                        publisherByWork.put(SparqlTsv.value(cells.get(0)), publisher);
                    }
                });

        Map<String, SeriesMembership> seriesByWork = readSeries();

        log.info(
                "Wikidata catalogue: {} works, {} authors, {} with labels, {} with a Gutenberg id, {} in a series",
                works.size(),
                people.size(),
                labelsByWork.size(),
                gutenbergByWork.size(),
                seriesByWork.size());
        return new Snapshot(
                works,
                authorsByWork,
                people,
                labelsByWork,
                gutenbergByWork,
                publisherByWork,
                wikisourceByWork,
                seriesByWork);
    }

    /**
     * The series each work is part of, with its name: English, else the language-neutral label ("mul", where Harry
     * Potter's lives), else any. A work in several series keeps one by {@link #chooseSeries}.
     */
    private Map<String, SeriesMembership> readSeries() {
        Map<String, List<SeriesMembership>> memberships = new HashMap<>();
        query(
                "SELECT ?w ?s (SAMPLE(?ord) AS ?position) WHERE { " + NOTABLE_WORK
                        + "?w p:P179 ?statement . ?statement ps:P179 ?s . "
                        + "OPTIONAL { ?statement pq:P1545 ?ord } } GROUP BY ?w ?s",
                cells -> memberships
                        .computeIfAbsent(SparqlTsv.value(cells.get(0)), key -> new ArrayList<>())
                        .add(new SeriesMembership(
                                SparqlTsv.value(cells.get(1)), null, emptyToNull(SparqlTsv.value(cells.get(2))))));
        Map<String, String> names = new HashMap<>();
        query(
                "SELECT ?s (SAMPLE(?en) AS ?nameEn) (SAMPLE(?mul) AS ?nameMul) (SAMPLE(?any) AS ?nameAny) WHERE { "
                        + "{ SELECT DISTINCT ?s WHERE { " + NOTABLE_WORK + "?w wdt:P179 ?s } } "
                        + "OPTIONAL { ?s rdfs:label ?en FILTER(LANG(?en) = \"en\") } "
                        + "OPTIONAL { ?s rdfs:label ?mul FILTER(LANG(?mul) = \"mul\") } "
                        + "OPTIONAL { ?s rdfs:label ?any } } GROUP BY ?s",
                cells -> {
                    String name = firstNonEmpty(
                            SparqlTsv.value(cells.get(1)),
                            SparqlTsv.value(cells.get(2)),
                            SparqlTsv.value(cells.get(3)));
                    if (name != null) {
                        names.put(SparqlTsv.value(cells.get(0)), name);
                    }
                });
        return chooseSeries(memberships, names);
    }

    /**
     * One named series per work: one that gives the work a place before one that does not, then the smaller series,
     * which is the more specific one (a story's collection before the whole Sherlock Holmes canon).
     */
    static Map<String, SeriesMembership> chooseSeries(
            Map<String, List<SeriesMembership>> memberships, Map<String, String> names) {
        Map<String, Integer> sizes = new HashMap<>();
        memberships.values().forEach(list -> list.forEach(m -> sizes.merge(m.seriesId(), 1, Integer::sum)));
        Map<String, SeriesMembership> chosen = new HashMap<>();
        memberships.forEach((work, list) -> list.stream()
                .filter(m -> names.containsKey(m.seriesId()))
                .min(Comparator.comparing((SeriesMembership m) -> m.position() == null)
                        .thenComparing(m -> sizes.get(m.seriesId()))
                        .thenComparing(SeriesMembership::seriesId))
                .ifPresent(m ->
                        chosen.put(work, new SeriesMembership(m.seriesId(), names.get(m.seriesId()), m.position()))));
        return chosen;
    }

    public record AuthorLanguage(String id, String language) {
        public AuthorLanguage {
            if (!id.matches("Q[0-9]+") || !language.matches("[a-z]{2,3}")) {
                throw new IllegalArgumentException("Expected a Wikidata person and a language code");
            }
        }
    }

    /** Only the names needed by actual editions, including languages outside the title index. */
    public Map<AuthorLanguage, String> authorNames(List<AuthorLanguage> requested) {
        Map<AuthorLanguage, String> names = new HashMap<>();
        for (int start = 0; start < requested.size(); start += 250) {
            StringBuilder values = new StringBuilder();
            for (var key : requested.subList(start, Math.min(start + 250, requested.size()))) {
                values.append("(wd:")
                        .append(key.id())
                        .append(" \"")
                        .append(key.language())
                        .append("\") ");
            }
            query(
                    "SELECT ?a ?name WHERE { VALUES (?a ?lang) { " + values
                            + " } ?a rdfs:label ?name FILTER(LANG(?name) = ?lang) }",
                    cells -> {
                        var key = new AuthorLanguage(SparqlTsv.value(cells.get(0)), SparqlTsv.language(cells.get(1)));
                        String name = SparqlTsv.value(cells.get(1)).strip();
                        if (!name.isBlank()) names.put(key, name);
                    });
        }
        return names;
    }

    /** Names and lives of the people an inner {@code SELECT DISTINCT ?a} finds; ones already read are kept. */
    private void readPeople(String innerSelect, Map<String, Person> people) {
        query(
                "SELECT ?a (SAMPLE(?en) AS ?nameEn) (SAMPLE(?mul) AS ?nameMul) (SAMPLE(?any) AS ?nameAny) "
                        + "(MIN(YEAR(?born)) AS ?b) (MAX(YEAR(?died)) AS ?d) (COUNT(?award) AS ?france) WHERE { "
                        + "{ " + innerSelect + " } "
                        + "OPTIONAL { ?a rdfs:label ?en FILTER(LANG(?en) = \"en\") } "
                        + "OPTIONAL { ?a rdfs:label ?mul FILTER(LANG(?mul) = \"mul\") } "
                        + "OPTIONAL { ?a rdfs:label ?any } "
                        + "OPTIONAL { ?a wdt:P569 ?born } OPTIONAL { ?a wdt:P570 ?died } "
                        + "OPTIONAL { ?a wdt:P166 ?award FILTER(?award = " + DIED_FOR_FRANCE + ") } } GROUP BY ?a",
                cells -> {
                    String name = firstNonEmpty(
                            SparqlTsv.value(cells.get(1)),
                            SparqlTsv.value(cells.get(2)),
                            SparqlTsv.value(cells.get(3)));
                    Integer france = SparqlTsv.integer(SparqlTsv.value(cells.get(6)));
                    people.putIfAbsent(
                            SparqlTsv.value(cells.get(0)),
                            new Person(
                                    SparqlTsv.value(cells.get(0)),
                                    name,
                                    SparqlTsv.integer(SparqlTsv.value(cells.get(4))),
                                    SparqlTsv.integer(SparqlTsv.value(cells.get(5))),
                                    france != null && france > 0));
                });
    }

    /**
     * First publication when recorded. Without one, the date of writing ("inception"), since an earlier year makes
     * the United States' publication-based term look shorter than it is; and without that, a play's first
     * performance, which made it public.
     */
    static Integer year(Integer published, Integer written, Integer staged) {
        return published != null ? published : written != null ? written : staged;
    }

    /** The language of a Wikisource page, from its host ("fr" for fr.wikisource.org); null for the multilingual one. */
    static String wikisourceLanguage(String url) {
        String host = URI.create(url).getHost();
        if (host == null || !host.endsWith(".wikisource.org")) {
            return null;
        }
        String language = host.substring(0, host.length() - ".wikisource.org".length());
        return language.isEmpty() || language.equals("www") || language.contains(".") ? null : language;
    }

    /** Streams the result rows (header skipped) as raw cells; the caller decodes them. */
    /**
     * Streams the result rows (header skipped) as raw cells; the caller decodes them. A refusal before any row arrives
     * (QLever answers 429 when busy, or a 5xx) is retried after a pause, three times; a failure mid-stream is not, since
     * rows already handed over would arrive twice.
     */
    private void query(String select, Consumer<List<String>> row) {
        for (int attempt = 1; ; attempt++) {
            try {
                queryOnce(select, row);
                return;
            } catch (RefusedException refused) {
                if (attempt > retryPauses.size()) {
                    throw new IllegalStateException("SPARQL endpoint answered " + refused.getMessage(), refused);
                }
                Duration pause = retryPauses.get(attempt - 1);
                log.warn("SPARQL endpoint answered {}; retrying in {} s", refused.getMessage(), pause.toSeconds());
                try {
                    Thread.sleep(pause);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Interrupted while waiting to retry", interrupted);
                }
            }
        }
    }

    private void queryOnce(String select, Consumer<List<String>> row) {
        LinkedMultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("query", PREFIXES + "PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>\n" + select);
        long started = System.nanoTime();
        int[] count = {0};
        restClient
                .post()
                .uri(endpoint)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .accept(MediaType.valueOf("text/tab-separated-values"))
                .body(form)
                .exchange((request, response) -> {
                    if (response.getStatusCode().isError()) {
                        throw new RefusedException(response.getStatusCode().toString());
                    }
                    try (BufferedReader reader =
                            new BufferedReader(new InputStreamReader(response.getBody(), StandardCharsets.UTF_8))) {
                        // QLever can answer a timed-out query with a JSON error and a success status; a body
                        // that does not open with the variables' header is a refusal, not rows.
                        String header = reader.readLine();
                        if (header == null || !header.startsWith("?")) {
                            throw new RefusedException("with no result table: " + errorOf(header, reader));
                        }
                        String line;
                        while ((line = reader.readLine()) != null) {
                            if (!line.isEmpty()) {
                                row.accept(SparqlTsv.raw(line));
                                count[0]++;
                            }
                        }
                    }
                    return null;
                });
        log.info("SPARQL query returned {} rows in {} ms", count[0], (System.nanoTime() - started) / 1_000_000);
    }

    /** QLever's own reason ("exception": "Operation timed out…") from an error body, else its first line. */
    private static String errorOf(String firstLine, BufferedReader reader) throws IOException {
        StringBuilder body = new StringBuilder(firstLine == null ? "" : firstLine);
        String line;
        while (body.length() < 4000 && (line = reader.readLine()) != null) {
            body.append('\n').append(line);
        }
        Matcher reason = java.util.regex.Pattern.compile("\"exception\"\\s*:\\s*\"([^\"]*)\"")
                .matcher(body);
        return reason.find() ? reason.group(1) : (firstLine == null ? "an empty body" : firstLine);
    }

    /** The endpoint refused the query before sending any row. */
    static final class RefusedException extends RuntimeException {
        RefusedException(String status) {
            super(status);
        }
    }

    private static void addPage(Map<String, List<WikisourcePage>> pages, String workId, String url, String editionId) {
        String language = wikisourceLanguage(url);
        if (language != null) {
            pages.computeIfAbsent(workId, key -> new ArrayList<>())
                    .add(new WikisourcePage(url, language, editionId, List.of()));
        }
    }

    private static String emptyToNull(String value) {
        return value == null || value.isEmpty() ? null : value;
    }

    private static String firstNonEmpty(String... values) {
        for (String value : values) {
            if (value != null && !value.isEmpty()) {
                return value;
            }
        }
        return null;
    }
}
