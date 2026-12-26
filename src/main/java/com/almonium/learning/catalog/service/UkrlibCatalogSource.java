package com.almonium.learning.catalog.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * UkrLib (ukrlib.com.ua), the library of Ukrainian literature: the texts of the Ukrainian school programme in
 * today's spelling, where Wikisource has scans of old printings in the spelling of their day. The site publishes no
 * list a program can read, so the works are the table {@code catalog/ukrlib-school.tsv}, taken on 2026-12-26 from
 * the site's school-programme pages (classes 5 to 11): the number the site knows a text by, its title, its author
 * as the site writes the name, and the author's years of birth and death from Wikidata. Only authors dead by 1956
 * are in it; the site also carries living authors, whose texts are not ours to take. A work outside the
 * programme is added by its line (Fata Morgana, 2026-12-26).
 *
 * <p>The site writes names in Ukrainian where the catalogue has "Ivan Nechui-Levytskyi", so a text is matched on
 * its author's years. It is referenced by the site's number, from which both its page and its EPUB are addressed.
 */
@Component
public class UkrlibCatalogSource implements LibraryCatalogSource {
    static final String TABLE = "catalog/ukrlib-school.tsv";
    private static final String LANGUAGE = "uk";

    @Override
    public String kind() {
        return CatalogRecord.UKRLIB;
    }

    @Override
    public List<LibraryText> fetch() {
        try (InputStream table = new ClassPathResource(TABLE).getInputStream()) {
            return parse(new String(table.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    /** The table's texts, each under every title it may be listed by, the fullest first. */
    static List<LibraryText> parse(String table) {
        List<LibraryText> texts = new ArrayList<>();
        // the first line names the columns
        for (String line : table.lines().skip(1).toList()) {
            String[] cells = line.split("\t", -1);
            if (cells.length < 5 || !cells[0].trim().matches("\\d+") || cells[1].isBlank()) {
                continue;
            }
            for (String title : EltecCatalogSource.titles(cells[1].trim())) {
                texts.add(new LibraryText(
                        CatalogRecord.UKRLIB,
                        cells[0].trim(),
                        title,
                        cells[2].trim(),
                        LANGUAGE,
                        year(cells[3]),
                        year(cells[4])));
            }
        }
        return texts;
    }

    private static Integer year(String written) {
        return written.trim().matches("\\d{3,4}") ? Integer.valueOf(written.trim()) : null;
    }
}
