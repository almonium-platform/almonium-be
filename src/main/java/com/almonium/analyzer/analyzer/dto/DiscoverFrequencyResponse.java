package com.almonium.analyzer.analyzer.dto;

import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import java.util.Locale;
import java.util.Objects;

/**
 * How common a word is in general use, from the Zipf frequency the lexicon keeps on its lexemes (wordfreq: subtitles,
 * news, the web, encyclopedias and books together). {@code score} puts Zipf 2 to 6 on 0 to 100, so each band is one
 * step of Zipf, ten times as common as the one below it. A word under Zipf 2, less than once in ten million, scores 0.
 */
public record DiscoverFrequencyResponse(Integer score, String band, String provenance) {

    /** Null when the lexicon has no measure. A phrase has none: wordfreq only estimates it from its parts. */
    public static DiscoverFrequencyResponse of(LexiconEntryResponse entry) {
        return entry.lexemes().stream()
                .filter(lexeme -> "word".equals(lexeme.kind()))
                .map(LexemeView::zipf)
                .filter(Objects::nonNull)
                .filter(zipf -> zipf > 0)
                .max(Double::compare)
                .map(DiscoverFrequencyResponse::ofZipf)
                .orElse(null);
    }

    private static DiscoverFrequencyResponse ofZipf(double zipf) {
        int score = zipf < 2 ? 0 : (int) Math.clamp(Math.round((zipf - 2) * 25), 1, 100);
        return new DiscoverFrequencyResponse(
                score, band(score), String.format(Locale.ROOT, "wordfreq · Zipf %.1f", zipf));
    }

    private static String band(int score) {
        if (score >= 75) return "Very common";
        if (score >= 50) return "Common";
        if (score >= 25) return "Less common";
        if (score >= 1) return "Rare";
        return "Super rare";
    }
}
