package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.response.BookText;
import jakarta.persistence.EntityNotFoundException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.parser.StreamParser;

/** A chat link can name any text. Only attribute it to the book if the named chapter contains it. */
final class PassageSearch {
    private PassageSearch() {}

    static String chapterTitle(BookText page, int sequence, String text) {
        try (var gzip = new GZIPInputStream(new ByteArrayInputStream(page.gzipped()));
                var parser = new StreamParser(Parser.htmlParser())) {
            parser.parse(new InputStreamReader(gzip, StandardCharsets.UTF_8), "");
            Element section;
            while ((section = parser.selectNext("section.chapter")) != null) {
                var heading = section.getElementById("chapter-" + sequence);
                if (heading != null) {
                    heading.remove();
                    if (section.text().contains(text)) return heading.text();
                    break;
                }
                section.remove();
            }
        } catch (IOException damaged) {
            throw new UncheckedIOException(damaged);
        }
        throw new EntityNotFoundException("Passage not found in this chapter");
    }
}
