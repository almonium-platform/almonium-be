package com.almonium.learning.catalog.service;

import java.util.List;

/**
 * A library beyond Gutenberg and Wikisource whose texts the catalogue lists as sources: Standard Ebooks, Wolne
 * Lektury, ELTeC, and the ones that follow them. Each tells its texts by title and author; the import attaches them to the
 * notable works it already knows (never making a work from them, since a library rarely records the author's dates
 * the copyright engine needs).
 */
public interface LibraryCatalogSource {
    /**
     * One text of a library: the kind it is a source of, the reference the kind's addresses are built from, its
     * title and author as the library writes them, and the language of the text. A library that records its
     * author's years of birth and death gives them, and its text is then matched on those: they hold where the
     * library writes the name in another script than the catalogue. One reference may come under several titles,
     * the likeliest first.
     */
    record LibraryText(
            String kind,
            String reference,
            String title,
            String author,
            String language,
            Integer authorBirthYear,
            Integer authorDeathYear) {
        LibraryText(String kind, String reference, String title, String author, String language) {
            this(kind, reference, title, author, language, null, null);
        }
    }

    String kind();

    List<LibraryText> fetch();
}
