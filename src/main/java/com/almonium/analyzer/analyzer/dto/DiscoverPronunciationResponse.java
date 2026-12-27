package com.almonium.analyzer.analyzer.dto;

import com.almonium.learning.lexicon.pronunciation.WrittenSyllable;
import java.util.List;

/**
 * How one variety says the looked-up word, with the best clip the lexicon has for it: {@code clipUrl} is the path
 * under the API base ({@code /public/lexicon/clips/{id}}) or null when nothing was synthesised yet, and
 * {@code clipStatus} says whether that clip was heard back as the word ({@code verified}) or not. {@code segments}
 * cut {@code ipa} where it parts from the other varieties' transcriptions of the word (null without one).
 * {@code senses} are the {@link DiscoverSenseResponse#index() numbers} of the senses said this way: two readings of a
 * variety with the same senses are free alternatives (niche), different senses mean the reading follows the meaning
 * (live, bow). {@code respelling} is {@code ipa} written out in the letters of the reader's language for a reader who
 * does not read the phonetic alphabet (shih-BOO-kuh), made by rule ({@link
 * com.almonium.analyzer.analyzer.mapper.Respelling}); null where there is none.
 */
public record DiscoverPronunciationResponse(
        String variety,
        String ipa,
        String context,
        String clipUrl,
        String clipStatus,
        List<IpaSegmentResponse> segments,
        List<Integer> senses,
        boolean matchesContext,
        String form,
        Details details,
        String respelling,
        List<WrittenSyllable> syllables) {
    public record Details(String reading, String notation, Integer accent, String spelling, String note) {}

    public DiscoverPronunciationResponse(
            String variety,
            String ipa,
            String context,
            String clipUrl,
            String clipStatus,
            List<IpaSegmentResponse> segments,
            List<Integer> senses,
            boolean matchesContext,
            String form,
            Details details) {
        this(variety, ipa, context, clipUrl, clipStatus, segments, senses, matchesContext, form, details, null, null);
    }

    public DiscoverPronunciationResponse(
            String variety,
            String ipa,
            String context,
            String clipUrl,
            String clipStatus,
            List<IpaSegmentResponse> segments,
            List<Integer> senses) {
        this(variety, ipa, context, clipUrl, clipStatus, segments, senses, false, null, null);
    }

    public DiscoverPronunciationResponse forForm(String spelling) {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                true,
                spelling,
                details,
                respelling,
                syllables);
    }

    /** The same reading, not said to be the one the passage holds. */
    public DiscoverPronunciationResponse notMarked() {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                false,
                form,
                details,
                respelling,
                syllables);
    }

    public DiscoverPronunciationResponse matchedInContext() {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                true,
                form,
                details,
                respelling,
                syllables);
    }

    public DiscoverPronunciationResponse withSegments(List<IpaSegmentResponse> segments) {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                matchesContext,
                form,
                details,
                respelling,
                syllables);
    }

    public DiscoverPronunciationResponse withRespelling(String respelling) {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                matchesContext,
                form,
                details,
                respelling,
                syllables);
    }

    public DiscoverPronunciationResponse withSenses(List<Integer> senses) {
        return new DiscoverPronunciationResponse(
                variety,
                ipa,
                context,
                clipUrl,
                clipStatus,
                segments,
                senses,
                matchesContext,
                form,
                details,
                respelling,
                syllables);
    }
}
