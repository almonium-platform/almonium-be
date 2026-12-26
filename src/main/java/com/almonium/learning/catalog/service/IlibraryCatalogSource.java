package com.almonium.learning.catalog.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * ilibrary.ru (Alexei Komarov's library of Russian classics, kept since 1996): texts taken from academic editions
 * and checked against the print, each chapter on a page of its own, where Wikisource's Russian books came cut into
 * hundreds of scraps. The site publishes no list a program can read, so the works are the table
 * {@code catalog/ilibrary.tsv}, taken on 2026-12-26 from the site's author pages: the text the site knows a work
 * by, its title, its author as the site writes the name, and the author's years of birth and death from Wikidata.
 *
 * <p>A text is the site's number for a work ({@code 96}), or the page of a collection one of its parts starts on
 * ({@code 1070/p.3}, Тарас Бульба in Миргород), which the studio fetches as that part alone. The table holds prose,
 * plays and long poems by Russian authors dead by 1955; short verse, the site's translations of foreign authors and
 * authors still protected everywhere are left out. Whether a work may be brought in is the copyright engine's to
 * say, as for every source.
 *
 * <p>The site writes names in Russian where the catalogue has "Fyodor Dostoyevsky", so a text is matched on its
 * author's years.
 */
@Component
public class IlibraryCatalogSource implements LibraryCatalogSource {
    static final String TABLE = "catalog/ilibrary.tsv";
    private static final String LANGUAGE = "ru";
    private static final Pattern TEXT = Pattern.compile("\\d{1,7}(/p\\.\\d{1,4})?");

    @Override
    public String kind() {
        return CatalogRecord.ILIBRARY;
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
            if (cells.length < 5 || !TEXT.matcher(cells[0].trim()).matches() || cells[1].isBlank()) {
                continue;
            }
            for (String title : EltecCatalogSource.titles(cells[1].trim())) {
                texts.add(new LibraryText(
                        CatalogRecord.ILIBRARY,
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
