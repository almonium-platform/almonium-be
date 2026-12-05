package com.almonium.learning.book.controller.open;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.head;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.service.BookPageService;
import com.almonium.learning.book.service.PublishedBookContentService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.ResourceAccessException;

@ExtendWith(MockitoExtension.class)
class BookPageOpenControllerTest {
    @Mock
    BookRepository books;

    @Mock
    PublishedBookContentService content;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new BookPageOpenController(new BookPageService(books, content)))
                .build();
    }

    @Test
    void publishedBookServesTheAppWithoutLoadingChapters() throws Exception {
        when(books.existsByEditionSlug("alice-en")).thenReturn(true);

        mvc.perform(get("/public/book-pages/alice-en")).andExpect(status().isNoContent());
        verifyNoInteractions(content);
    }

    @Test
    void missingOrWithdrawnBookAndItsChaptersUseTheNotFoundPage() throws Exception {
        mvc.perform(get("/public/book-pages/missing-en")).andExpect(status().isForbidden());
        mvc.perform(head("/public/book-pages/missing-en/0")).andExpect(status().isForbidden());
        verifyNoInteractions(content);
    }

    @Test
    void checksExactChapterSequencesIncludingZeroAndGaps() throws Exception {
        when(books.existsByEditionSlug("alice-en")).thenReturn(true);
        when(content.chapterSequencesFor("alice-en")).thenReturn(List.of(0, 11, 12));

        mvc.perform(head("/public/book-pages/alice-en/0")).andExpect(status().isNoContent());
        mvc.perform(get("/public/book-pages/alice-en/11")).andExpect(status().isNoContent());
        mvc.perform(get("/public/book-pages/alice-en/1")).andExpect(status().isForbidden());
    }

    @Test
    void studioOutageReturns503() throws Exception {
        when(books.existsByEditionSlug("alice-en")).thenReturn(true);
        when(content.chapterSequencesFor("alice-en")).thenThrow(new ResourceAccessException("Read timed out"));

        mvc.perform(get("/public/book-pages/alice-en/0")).andExpect(status().isServiceUnavailable());
    }
}
