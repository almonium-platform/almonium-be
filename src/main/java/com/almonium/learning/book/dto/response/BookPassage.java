package com.almonium.learning.book.dto.response;

/** A short quotation found in the published edition the reader can open. */
public record BookPassage(BookDetails book, String chapter, String text) {}
