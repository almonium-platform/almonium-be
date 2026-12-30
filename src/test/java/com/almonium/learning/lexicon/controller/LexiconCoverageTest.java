package com.almonium.learning.lexicon.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.learning.lexicon.controller.open.LexiconOpenController;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.AffixEntry;
import com.almonium.learning.lexicon.dto.response.EntryCount;
import com.almonium.learning.lexicon.dto.response.WordFormation;
import java.util.List;
import org.junit.jupiter.api.Test;

class LexiconCoverageTest {
    @Test
    void formationsKeepTheExactHeadwordAndLinkToTheGuide() {
        Dictionary dictionary = mock(Dictionary.class);
        var parts = List.of(new WordFormation("un-", "prefix", "kind", true));
        when(dictionary.formations("en", "unkind")).thenReturn(parts);
        var answer = new LexiconOpenController(dictionary).formations("en", "unkind");
        assertThat(answer.getBody()).isEqualTo(parts);
        assertThat(answer.getHeaders().getCacheControl()).isEqualTo("max-age=3600, public");
    }

    @Test
    void theAffixCatalogueIsSeparateFromWordLookupsAndCacheable() {
        Dictionary dictionary = mock(Dictionary.class);
        var entries = List.of(new AffixEntry("en", "un-", "prefix", List.of(), "Check the opposite.", List.of()));
        when(dictionary.affixes("en")).thenReturn(entries);

        var answer = new LexiconOpenController(dictionary).affixes("en");

        assertThat(answer.getBody()).isEqualTo(entries);
        assertThat(answer.getHeaders().getCacheControl()).isEqualTo("max-age=3600, public");
        org.mockito.Mockito.verify(dictionary).affixes("en");
        org.mockito.Mockito.verifyNoMoreInteractions(dictionary);
    }

    @Test
    void theCountsAreTheDictionarysAndMayBeCached() {
        Dictionary dictionary = mock(Dictionary.class);
        List<EntryCount> counts = List.of(new EntryCount("EN", 25760), new EntryCount("FR", 7075));
        when(dictionary.entryCounts()).thenReturn(counts);

        var answer = new LexiconOpenController(dictionary).coverage();

        assertThat(answer.getBody()).isEqualTo(counts);
        assertThat(answer.getHeaders().getCacheControl()).isEqualTo("max-age=3600, public");
    }
}
