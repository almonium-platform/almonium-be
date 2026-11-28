package com.almonium.learning.review.model;

public enum ReviewPromptType {
    MEANING_RECALL,
    FORM_RECALL,
    SENSE_DISCRIMINATION,
    /** Spell the sound: the word's IPA or recording was the prompt, its spelling the answer. Never a stored prompt. */
    SPELL_FROM_SOUND
}
