package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.exception.UnavailableInCountryException;
import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.rights.service.WorkRightsService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class BookSummariesTest {
    private final BookRepository books = mock(BookRepository.class);
    private final WorkRightsService rights = mock(WorkRightsService.class);
    private final Book carol = new Book();
    private BookSummaries summaries;

    @BeforeEach
    void setUp() throws Exception {
        ReaderLocation location = mock(ReaderLocation.class);
        when(location.country()).thenReturn("DE");
        summaries = new BookSummaries(new JsonMapper(), books, new ReadingRights(rights, location));
        carol.setEditionSlug("a-christmas-carol-en-original");
        carol.setWorkSlug("a-christmas-carol");
        carol.setSourceHash("8557960c8d5e62e23ebfeedacad8ad0a4ebf8d056c1ad37210b2a528c2a2d6cb");
        carol.setChapterCount(8);
        when(books.findByEditionSlug(carol.getEditionSlug())).thenReturn(Optional.of(carol));
        when(books.findByEditionSlugIn(anyList())).thenReturn(List.of(carol));
    }

    @Test
    void skipsFrontMatterAndUsesThePublishedSequences() {
        when(rights.readable(carol.getWorkSlug(), "DE")).thenReturn(true);
        assertThat(summaries.titles()).extracting(BookSummaries.Title::workSlug).containsExactly(carol.getWorkSlug());
        var summary = summaries.read(carol.getWorkSlug());
        assertThat(summary.nutshell()).contains("Scrooge");
        assertThat(summary.chapters())
                .extracting(BookSummaries.Chapter::sequence)
                .containsExactly(3, 4, 5, 6, 7);
    }

    @Test
    void countryRestrictionHidesTheListingAndBlocksTheContent() {
        assertThat(summaries.titles()).isEmpty();
        assertThatThrownBy(() -> summaries.read(carol.getWorkSlug())).isInstanceOf(UnavailableInCountryException.class);
    }

    @Test
    void withdrawnUnknownAndChangedEditionsHaveNoSummary() {
        assertThat(summaries.exists("the-great-gatsby")).isFalse();
        assertThat(summaries.exists("unknown")).isFalse();
        carol.setChapterCount(7);
        assertThat(summaries.exists(carol.getWorkSlug())).isFalse();
        carol.setChapterCount(8);
        carol.setSourceHash("changed");
        assertThat(summaries.titles()).isEmpty();
        assertThatThrownBy(() -> summaries.read(carol.getWorkSlug())).isInstanceOf(EntityNotFoundException.class);
    }
}
