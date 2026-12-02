package com.almonium.learning.catalog.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Project Gutenberg's catalogue file: one row per text, with the authors' life dates in the author field ("Shelley,
 * Mary Wollstonecraft, 1797-1851"). Gutenberg only checks United States copyright, so a row here is a text we could
 * start from, not a verdict; the copyright engine still judges the authors' dates.
 *
 * <p>The file is read from the first address that serves it: gutenberg.org, then the PGLAF mirror, which keeps
 * answering while the main site is down for maintenance (it was from late November 2026 into December).
 */
@Slf4j
@Component
public class GutenbergCatalogSource {
    private static final Pattern DATES = Pattern.compile("(\\d{1,4})\\??\\s*(BCE)?\\s*-\\s*(\\d{1,4})\\??\\s*(BCE)?$");
    private static final Pattern ROLE = Pattern.compile("\\s*\\[[^\\]]*\\]\\s*$");

    /** The catalogue's first column; a body that does not open with it is a maintenance page or an error. */
    static final String HEADER = "Text#,";

    private final RestClient restClient;
    private final List<String> catalogueUrls;

    public GutenbergCatalogSource(
            @Value("${app.catalog.gutenberg-csv-urls:https://www.gutenberg.org/cache/epub/feeds/pg_catalog.csv,"
                            + "https://gutenberg.pglaf.org/cache/epub/feeds/pg_catalog.csv}")
                    List<String> catalogueUrls) {
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofMinutes(5));
        this.restClient = RestClient.builder().requestFactory(factory).build();
        this.catalogueUrls = List.copyOf(catalogueUrls);
    }

    /** One author of a text: the name as "First Last", and the life years when Gutenberg records them. */
    public record Author(String name, String surname, Integer birthYear, Integer deathYear) {}

    /** One Gutenberg text: its id, title, language, primary authors and, for a translation, its translators. */
    public record Text(int id, String title, String language, List<Author> authors, List<Author> translators) {
        public Text(int id, String title, String language, List<Author> authors) {
            this(id, title, language, authors, List.of());
        }
    }

    /**
     * Every text, from the first address that serves the catalogue. Fails, naming each address and why, when none
     * does: an import without Gutenberg would delete every work only Gutenberg knows.
     */
    public List<Text> fetch() {
        List<String> failures = new ArrayList<>();
        for (String url : catalogueUrls) {
            try {
                List<Text> texts = fetch(url);
                log.info("Gutenberg catalogue: {} texts from {}", texts.size(), url);
                return texts;
            } catch (RuntimeException exception) {
                log.warn("Gutenberg catalogue at {} failed: {}", url, exception.getMessage());
                failures.add(url + ": " + exception.getMessage());
            }
        }
        throw new IllegalStateException("Gutenberg catalogue unavailable: " + String.join("; ", failures));
    }

    private List<Text> fetch(String url) {
        return restClient.get().uri(url).exchange((request, response) -> {
            if (response.getStatusCode().isError()) {
                throw new IllegalStateException("answered " + response.getStatusCode());
            }
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(response.getBody(), StandardCharsets.UTF_8));
            reader.mark(HEADER.length() + 1);
            char[] start = new char[HEADER.length()];
            int read = reader.read(start);
            if (read < HEADER.length() || !HEADER.equals(new String(start))) {
                throw new IllegalStateException("answered something other than the catalogue");
            }
            reader.reset();
            return parse(reader);
        });
    }

    static List<Text> parse(Reader reader) throws IOException {
        List<Text> texts = new ArrayList<>();
        List<List<String>> rows = Csv.read(reader);
        for (List<String> row : rows.subList(Math.min(1, rows.size()), rows.size())) {
            if (row.size() < 6 || !"Text".equals(row.get(1))) {
                continue;
            }
            Integer id = SparqlTsv.integer(row.get(0));
            if (id == null || row.get(3).isBlank()) {
                continue;
            }
            String language = row.get(4).split(";")[0].trim();
            texts.add(new Text(id, row.get(3), language, authors(row.get(5)), translators(row.get(5))));
        }
        return texts;
    }

    /** The primary authors only: translators, editors and illustrators carry a bracketed role and are left out. */
    static List<Author> authors(String field) {
        return people(field, null);
    }

    /** The translators, whose own lives decide whether a translated text is free. */
    static List<Author> translators(String field) {
        return people(field, "Translator");
    }

    /** The entries with exactly this bracketed role, or with none when {@code role} is null. */
    private static List<Author> people(String field, String role) {
        List<Author> people = new ArrayList<>();
        if (field == null || field.isBlank()) {
            return people;
        }
        for (String entry : field.split(";")) {
            String trimmed = entry.trim();
            Matcher roleMatch = ROLE.matcher(trimmed);
            String entryRole = null;
            if (roleMatch.find()) {
                entryRole = roleMatch.group().trim().replaceAll("[\\[\\]]", "");
                trimmed = trimmed.substring(0, roleMatch.start()).trim();
            }
            if (trimmed.isEmpty() || !Objects.equals(role, entryRole)) {
                continue;
            }
            Integer born = null;
            Integer died = null;
            Matcher dates = DATES.matcher(trimmed);
            String name = trimmed;
            if (dates.find()) {
                born = signed(dates.group(1), dates.group(2));
                died = signed(dates.group(3), dates.group(4) != null ? dates.group(4) : dates.group(2));
                name = trimmed.substring(0, dates.start()).replaceAll("[,\\s]+$", "");
            }
            String[] parts = name.split(",");
            String surname = parts[0].trim();
            String first =
                    parts.length > 1 ? parts[1].replaceAll("\\(.*\\)", "").trim() : "";
            String display = first.isEmpty() ? surname : first + " " + surname;
            if (surname.equalsIgnoreCase("Anonymous")
                    || surname.equalsIgnoreCase("Various")
                    || surname.equalsIgnoreCase("Unknown")) {
                continue;
            }
            people.add(new Author(display, surname, born, died));
        }
        return people;
    }

    private static Integer signed(String year, String era) {
        int value = Integer.parseInt(year);
        return era != null ? -value : value;
    }
}
