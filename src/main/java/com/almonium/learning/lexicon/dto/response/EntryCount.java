package com.almonium.learning.lexicon.dto.response;

/** How many published entries a language has; {@code language} is the upper-case code. */
public record EntryCount(String language, long entries) {}
