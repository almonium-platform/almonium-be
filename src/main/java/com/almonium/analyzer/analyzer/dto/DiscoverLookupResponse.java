package com.almonium.analyzer.analyzer.dto;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * The Discover sheet for one word. {@code provider} is {@code lexicon} when the lexicon had the word, otherwise
 * {@code null}. {@code pronunciations}, {@code homophones} and {@code lexemes} (the words the
 * senses belong to) are empty in the latter case. When a standalone lookup misses {@code requestedLanguage} and hits
 * another language the reader can open, {@code language} is the matched language and {@code requestedLanguage} names
 * the one originally asked for; {@code availableLanguages} lists other lexicon languages that also hold the word.
 * {@code miss} is set when the lexicon has no entry for the word in the language asked for, and says what the word
 * is as far as can be told: one not written yet, a name, a misspelling with the entries spelled nearly like it.
 * {@code wanted} is set beside a miss of a word not written
 * yet: the dictionary was asked to write its entry, and this is how that stands. A client that sees it waiting looks
 * the word up again until the entry is there. When an infinitive marker was set aside, {@code matchedText}
 * is the spelling to highlight and {@code entry} remains what the reader typed. {@code pronunciationGuide} is what tells a learner how a word of
 * {@code language} is said, as the dictionary names it: {@code transcription}, {@code stress} (the word with its
 * stress marked is enough), {@code spelling} or {@code reading} (kana, pinyin). A client leads with what it names
 * and keeps the transcription one tap away; null when no lexicon entry stands behind the sheet.
 */
public record DiscoverLookupResponse(
        String entry,
        String sourceContext,
        Language language,
        Language translationLanguage,
        String provider,
        DiscoverFrequencyResponse frequency,
        List<DiscoverSenseResponse> senses,
        List<DiscoverPronunciationResponse> pronunciations,
        List<DiscoverHomophoneResponse> homophones,
        List<DiscoverLexemeResponse> lexemes,
        Language requestedLanguage,
        List<Language> availableLanguages,
        boolean scriptMismatch,
        LexiconMiss miss,
        Wanted wanted,
        String pronunciationGuide,
        @JsonInclude(JsonInclude.Include.NON_NULL) String matchedText,
        @JsonInclude(JsonInclude.Include.NON_EMPTY) List<DiscoverLookupResponse> additionalEntries) {

    public DiscoverLookupResponse(
            String entry,
            String sourceContext,
            Language language,
            Language translationLanguage,
            String provider,
            DiscoverFrequencyResponse frequency,
            List<DiscoverSenseResponse> senses,
            List<DiscoverPronunciationResponse> pronunciations,
            List<DiscoverHomophoneResponse> homophones,
            List<DiscoverLexemeResponse> lexemes,
            Language requestedLanguage,
            List<Language> availableLanguages,
            boolean scriptMismatch,
            LexiconMiss miss,
            Wanted wanted) {
        this(
                entry,
                sourceContext,
                language,
                translationLanguage,
                provider,
                frequency,
                senses,
                pronunciations,
                homophones,
                lexemes,
                requestedLanguage,
                availableLanguages,
                scriptMismatch,
                miss,
                wanted,
                null,
                null,
                List.of());
    }

    public DiscoverLookupResponse(
            String entry,
            String sourceContext,
            Language language,
            Language translationLanguage,
            String provider,
            DiscoverFrequencyResponse frequency,
            List<DiscoverSenseResponse> senses,
            List<DiscoverPronunciationResponse> pronunciations,
            List<DiscoverHomophoneResponse> homophones,
            List<DiscoverLexemeResponse> lexemes) {
        this(
                entry,
                sourceContext,
                language,
                translationLanguage,
                provider,
                frequency,
                senses,
                pronunciations,
                homophones,
                lexemes,
                null,
                List.of(),
                false,
                null,
                null);
    }

    /** Keep sense indexes stable for examples and forms while opening on the contextual meaning. */
    public DiscoverLookupResponse preferSense(java.util.UUID key) {
        var ordered = senses.stream()
                .sorted(java.util.Comparator.comparing(sense -> !key.equals(sense.key())))
                .toList();
        return new DiscoverLookupResponse(
                entry,
                sourceContext,
                language,
                translationLanguage,
                provider,
                frequency,
                ordered,
                pronunciations,
                homophones,
                lexemes,
                requestedLanguage,
                availableLanguages,
                scriptMismatch,
                miss,
                wanted,
                pronunciationGuide,
                matchedText,
                additionalEntries);
    }

    /** A sheet no lexicon entry stands behind. */
    public DiscoverLookupResponse(
            String entry,
            String sourceContext,
            Language language,
            Language translationLanguage,
            String provider,
            DiscoverFrequencyResponse frequency,
            List<DiscoverSenseResponse> senses,
            List<DiscoverPronunciationResponse> pronunciations,
            List<DiscoverHomophoneResponse> homophones) {
        this(
                entry,
                sourceContext,
                language,
                translationLanguage,
                provider,
                frequency,
                senses,
                pronunciations,
                homophones,
                List.of(),
                null,
                List.of(),
                false,
                null,
                null);
    }
}
