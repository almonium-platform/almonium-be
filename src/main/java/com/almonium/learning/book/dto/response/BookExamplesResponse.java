package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import java.util.List;

/**
 * Sentences from books the reader may open that show a looked-up word, grouped by the dictionary sense each one
 * shows. {@code senseKey} is the {@code key} of a sense on the Discover sheet. {@code wordStart} and {@code wordEnd}
 * are code-point offsets of the looked-up form in {@code text}, end exclusive. A sense with no sentence is absent.
 */
public record BookExamplesResponse(String entry, Language language, List<Sense> senses) {
    public record Sense(String senseKey, List<Example> examples) {}

    public record Example(String text, int wordStart, int wordEnd, int chapterSequence, Edition book) {}

    public record Edition(String editionSlug, String title, String author, CEFR cefrLevel, String editionType) {}
}
