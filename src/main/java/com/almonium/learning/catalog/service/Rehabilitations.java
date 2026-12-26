package com.almonium.learning.catalog.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.springframework.core.io.ClassPathResource;

/**
 * The year a repressed author was rehabilitated after death, for the few where it is known. Ukraine and Russia count
 * such an author's term from that year, and Wikidata records none, so without it the author's works stay unknown
 * there for ever: the engine must allow for any year up to 1991. The table {@code catalog/rehabilitations.tsv} names
 * an author by Wikidata id. A year too early would publish a book before it is free, so a line is added only from a
 * source that states the year.
 */
final class Rehabilitations {
    static final String TABLE = "catalog/rehabilitations.tsv";
    private static final Map<String, Integer> YEARS = load();

    private Rehabilitations() {}

    /** The year the author with this Wikidata id was rehabilitated, or null when the table does not say. */
    static Integer yearOf(String wikidataId) {
        return wikidataId == null ? null : YEARS.get(wikidataId);
    }

    static Map<String, Integer> parse(String table) {
        Map<String, Integer> years = new HashMap<>();
        // the first line names the columns
        for (String line : table.lines().skip(1).toList()) {
            String[] cells = line.split("\t", -1);
            if (cells.length >= 2
                    && cells[0].trim().matches("Q\\d+")
                    && cells[1].trim().matches("\\d{4}")) {
                years.put(cells[0].trim(), Integer.valueOf(cells[1].trim()));
            }
        }
        return Map.copyOf(years);
    }

    private static Map<String, Integer> load() {
        try (InputStream table = new ClassPathResource(TABLE).getInputStream()) {
            return parse(new String(table.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }
}
