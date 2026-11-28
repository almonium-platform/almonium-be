package com.almonium.learning.play.dto.response;

/**
 * Whether Spell the sound can be played in a language (design T5). {@code supported} is false for a language the
 * lexicon cannot align yet, and the row is then absent on /play; {@code words} counts the deck words whose spelling
 * departs from their sound, against the {@code needed} a round takes.
 */
public record SpellTheSoundStatus(boolean supported, String variety, int words, int needed) {}
