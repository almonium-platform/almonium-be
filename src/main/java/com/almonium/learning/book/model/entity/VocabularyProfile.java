package com.almonium.learning.book.model.entity;

import java.util.List;

/**
 * How large a vocabulary an edition's text asks for, as the processor counted it; no model is involved. A "word" in
 * {@code wordsFor95}, {@code wordsFor98} and {@code coverage} is a headword of the edition's language, counted from the
 * most frequent down, so {@code wordsFor98 = 6200} reads "the 6,200 most frequent words cover 98% of this text".
 * Editions compare with each other only within one language: German builds far more words than English does.
 *
 * @param words every word of the text, names included
 * @param names how many of them are names, which no share counts
 * @param headwords how many different headwords the text uses
 * @param sentenceWords the average length of a sentence, null where sentences could not be told apart
 * @param wordsFor95 the vocabulary that reads the text with some help, null when the frequency list ends before it
 * @param wordsFor98 the vocabulary that reads it at ease, null likewise
 * @param coverage the share of the text known at each vocabulary size, smallest first
 */
public record VocabularyProfile(
        int words,
        int names,
        int headwords,
        Double sentenceWords,
        Integer wordsFor95,
        Integer wordsFor98,
        List<Coverage> coverage) {

    /** @param share from 0 to 1 */
    public record Coverage(int words, double share) {}
}
