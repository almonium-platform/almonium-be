package com.almonium.learning.review.dto;

import java.util.UUID;

/** Chapter is the printed number. Sequence addresses a piece of text in the reader. */
public record BookWord(UUID itemId, String entry, String meaning, String context, Integer chapter, Integer sequence) {}
