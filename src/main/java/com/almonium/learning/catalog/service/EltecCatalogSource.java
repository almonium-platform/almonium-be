package com.almonium.learning.catalog.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * ELTeC, the European Literary Text Collection (github.com/COST-ELTeC): novels of 1840 to 1920, a repository for each
 * language, each novel one TEI file with its chapters marked. The texts are in the public domain. Every collection
 * publishes one table of its novels, {@code ELTeC-<collection>_metadata.tsv}; a text is referenced by the address of
 * its file, which is also what the studio fetches. Only the collections named in {@code app.catalog.eltec-collections}
 * are read: the Ukrainian one (49 novels, read whole by the studio's TEI import on 2026-12-26) so far.
 *
 * <p>The table writes an author surname first and in the collection's own script ("Франко, Іван"), where the
 * catalogue has "Ivan Franko", so a text carries its author's years of birth and death and is matched on those. A
 * title often carries what kind of book it is ("Земля. Оповідання"), so each text is offered under the title as
 * written and under its shorter forms; the first that names a work is the one attached.
 */
@Slf4j
@Component
public class EltecCatalogSource implements LibraryCatalogSource {
    private static final String MISSING = "NA";
    private static final Pattern SENTENCE_END = Pattern.compile("[.?!]+\\s");
    private static final Pattern REAL_NAME = Pattern.compile("\\s*\\[[^\\]]*]");
    private static final Pattern COLLECTION = Pattern.compile("[a-z]{3}");

    private final RestClient restClient;
    private final String base;
    private final List<String> collections;

    public EltecCatalogSource(
            @Value("${app.catalog.eltec-url:https://raw.githubusercontent.com/COST-ELTeC}") String base,
            @Value("${app.catalog.eltec-collections:ukr}") List<String> collections) {
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofMinutes(2));
        this.restClient = RestClient.builder().requestFactory(factory).build();
        this.base = base;
        this.collections = collections;
    }

    @Override
    public String kind() {
        return CatalogRecord.ELTEC;
    }

    @Override
    public List<LibraryText> fetch() {
        List<LibraryText> texts = new ArrayList<>();
        for (String collection : collections) {
            if (!COLLECTION.matcher(collection).matches()) {
                log.warn("ELTeC: '{}' is not a collection's three letters", collection);
                continue;
            }
            String repository = base + "/ELTeC-" + collection + "/master/";
            try {
                String table = restClient
                        .get()
                        .uri(repository + "ELTeC-" + collection + "_metadata.tsv")
                        .retrieve()
                        .body(String.class);
                List<LibraryText> found = parse(table == null ? "" : table, repository + "level1/");
                log.info(
                        "ELTeC-{}: {} novels",
                        collection,
                        found.stream().map(LibraryText::reference).distinct().count());
                texts.addAll(found);
            } catch (RuntimeException exception) {
                // one collection that cannot be read loses its novels for this import, not the others'
                log.warn("ELTeC-{} could not be read: {}", collection, exception.getMessage());
            }
        }
        return texts;
    }

    /** The novels of one collection's table, each under every title it may be listed by, the fullest first. */
    static List<LibraryText> parse(String table, String folder) {
        List<String> lines = table.lines().filter(line -> !line.isBlank()).toList();
        if (lines.isEmpty()) {
            return List.of();
        }
        List<String> header = List.of(lines.getFirst().split("\t", -1));
        List<LibraryText> texts = new ArrayList<>();
        for (String line : lines.subList(1, lines.size())) {
            Map<String, String> row = row(header, line.split("\t", -1));
            String file = row.getOrDefault("filename", "");
            String title = row.getOrDefault("title", "");
            if (file.isEmpty() || title.isEmpty()) {
                continue;
            }
            for (String name : titles(title)) {
                texts.add(new LibraryText(
                        CatalogRecord.ELTEC,
                        folder + file + ".xml",
                        name,
                        author(row.getOrDefault("author-name", "")),
                        row.getOrDefault("language", ""),
                        year(row.get("author-birth")),
                        year(row.get("author-death"))));
            }
        }
        return texts;
    }

    private static Map<String, String> row(List<String> header, String[] cells) {
        Map<String, String> row = new HashMap<>();
        for (int column = 0; column < header.size() && column < cells.length; column++) {
            String cell = cells[column].trim();
            if (!cell.isEmpty() && !MISSING.equals(cell)) {
                row.put(header.get(column).trim(), cell);
            }
        }
        return row;
    }

    /**
     * The title as written, then cut at the end of its first sentence ("Земля. Оповідання"), before a bracket
     * ("Хвора душа (споминки баби Оришки Прядчихи)") and at its first comma ("Чорна рада, хроніка 1663 року").
     */
    static List<String> titles(String title) {
        Set<String> titles = new LinkedHashSet<>();
        titles.add(title);
        Matcher sentence = SENTENCE_END.matcher(title);
        if (sentence.find()) {
            titles.add(title.substring(0, sentence.end()).trim());
        }
        for (String separator : new String[] {" (", ", "}) {
            int at = title.indexOf(separator);
            if (at > 0) {
                titles.add(title.substring(0, at).trim());
            }
        }
        return List.copyOf(titles);
    }

    /** "Марко Вовчок" from "Вовчок, Марко [Марія Вілінська]": the name the book was signed with, given name first. */
    static String author(String written) {
        String name = REAL_NAME.matcher(written).replaceAll("").trim();
        int comma = name.indexOf(',');
        return comma < 0
                ? name
                : (name.substring(comma + 1).trim() + " "
                                + name.substring(0, comma).trim())
                        .trim();
    }

    private static Integer year(String written) {
        return written != null && written.matches("\\d{3,4}") ? Integer.valueOf(written) : null;
    }
}
