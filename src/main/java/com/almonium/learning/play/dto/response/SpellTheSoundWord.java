package com.almonium.learning.play.dto.response;

import com.almonium.learning.book.model.entity.ChapterPlace;
import java.util.List;
import java.util.UUID;

/**
 * One word of a round. {@code accepted} holds every spelling that counts, the lemma first; {@code cells} lay that
 * spelling over {@code ipa} for the reveal. {@code clipUrl} is a path under the API base, null when no clip exists
 * (the client speaks the word instead). {@code context} is the sentence the learner saved the word from, with
 * {@code contextWord} the form they met there; both null when it was saved elsewhere. {@code homophones} are other
 * words said the same, most frequent first.
 */
public record SpellTheSoundWord(
        UUID itemId,
        String ipa,
        String clipUrl,
        String pos,
        String meaning,
        List<String> accepted,
        List<Cell> cells,
        String context,
        String contextWord,
        String sourceBookTitle,
        Integer sourceChapter,
        ChapterPlace sourcePlace,
        List<Homophone> homophones) {

    /** A letter group over its sound; {@code unusual} when those letters rarely write that sound. */
    public record Cell(String letters, String sound, boolean unusual) {}

    public record Homophone(String word, String meaning) {}
}
