package com.almonium.learning.play.dto.response;

import java.util.List;

/** One round of Spell the sound: the variety its readings are in and the words, due ones first. */
public record SpellTheSoundRound(String variety, List<SpellTheSoundWord> words) {}
