package com.almonium.learning.play.dto.response;

import java.time.Instant;

/** How an answer was counted: GOOD, HARD or AGAIN, as review grades it, and when the word is next due. */
public record SpellTheSoundGrade(String grade, boolean right, Instant dueAt) {}
