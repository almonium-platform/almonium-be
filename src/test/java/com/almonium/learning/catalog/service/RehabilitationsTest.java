package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RehabilitationsTest {
    @Test
    void theTableKnowsPidmohylnyAndNobodyItDoesNotName() {
        // shot in 1937, rehabilitated in 1956: Місто is free in Ukraine from 2027
        assertThat(Rehabilitations.yearOf("Q1375599")).isEqualTo(1956);
        assertThat(Rehabilitations.yearOf("Q332462")).isNull();
        assertThat(Rehabilitations.yearOf(null)).isNull();
    }

    @Test
    void aLineThatIsNoAuthorAndYearIsLeftOut() {
        assertThat(Rehabilitations.parse("wikidata-id\tyear\tauthor\nQ1\t1957\tA\nnobody\t1957\tB\nQ2\tsoon\tC\n"))
                .containsOnlyKeys("Q1")
                .containsEntry("Q1", 1957);
    }
}
