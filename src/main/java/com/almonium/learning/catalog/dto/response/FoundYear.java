package com.almonium.learning.catalog.dto.response;

/** The year the work goes by now; {@code taken} is false when the catalogue had a year of its own and kept it. */
public record FoundYear(int publicationYear, boolean taken) {}
