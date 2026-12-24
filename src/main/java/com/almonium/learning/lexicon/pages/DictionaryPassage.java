package com.almonium.learning.lexicon.pages;

import com.almonium.learning.book.dto.response.BookExamplesResponse.Example;
import java.nio.charset.StandardCharsets;
import org.springframework.web.util.UriUtils;

/** The reader locates the passage by its first 300 code points, just as it does for Discover. */
public record DictionaryPassage(String before, String word, String after, String title, String credit, String link) {
    private static final int PASSAGE_LENGTH = 300;

    static DictionaryPassage from(Example example) {
        String text = example.text();
        // StudioClient has already checked both offsets against this sentence's code-point length.
        int start = text.offsetByCodePoints(0, example.wordStart());
        int end = text.offsetByCodePoints(0, example.wordEnd());
        int length = Math.min(PASSAGE_LENGTH, text.codePointCount(0, text.length()));
        String passage = text.substring(0, text.offsetByCodePoints(0, length)).strip();
        var book = example.book();
        String credit =
                switch (book.editionType()) {
                    case "original" -> book.author();
                    case "adaptation" -> book.cefrLevel() == null ? "Adaptation" : book.cefrLevel() + " adaptation";
                    case "human_translation", "machine_translation" -> "Translation";
                    default -> null;
                };
        String link = "/books/" + UriUtils.encode(book.editionSlug(), StandardCharsets.UTF_8) + "/"
                + example.chapterSequence() + "?passage=" + UriUtils.encode(passage, StandardCharsets.UTF_8);
        return new DictionaryPassage(
                text.substring(0, start), text.substring(start, end), text.substring(end), book.title(), credit, link);
    }
}
