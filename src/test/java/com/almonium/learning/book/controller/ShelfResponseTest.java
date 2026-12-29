package com.almonium.learning.book.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.startsWith;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.controller.open.BookOpenController;
import com.almonium.learning.book.dto.response.BookDto;
import com.almonium.learning.book.model.enums.EditionSpelling;
import com.almonium.learning.book.service.BookService;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

class ShelfResponseTest {
    static final String SHELF = "/public/books";
    static final UUID ID = UUID.fromString("01a213a0-a9bf-7a50-bb10-97f36c2419bd");

    BookService books = mock(BookService.class);
    MockMvc mvc = MockMvcBuilders.standaloneSetup(new BookOpenController(books, new ObjectMapper()))
            .build();

    @Test
    void letsTheBrowserKeepTheShelfAndAnswersNothingWhileItIsUnchanged() throws Exception {
        when(books.getBooks()).thenReturn(List.of(emma("Emma")));

        String tag = mvc.perform(get(SHELF))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", startsWith("application/json")))
                .andExpect(header().string("Cache-Control", containsString("no-cache")))
                .andExpect(header().string("Cache-Control", containsString("private")))
                .andExpect(header().string("Cache-Control", not(containsString("no-store"))))
                .andExpect(jsonPath("$[0].title").value("Emma"))
                .andExpect(jsonPath("$[0].spelling").value("en-GB"))
                .andExpect(jsonPath("$[0].description").doesNotExist())
                .andReturn()
                .getResponse()
                .getHeader("ETag");

        mvc.perform(get(SHELF).header("If-None-Match", tag))
                .andExpect(status().isNotModified())
                .andExpect(header().string("Cache-Control", containsString("no-cache")))
                .andExpect(content().bytes(new byte[0]));
    }

    @Test
    void sendsTheShelfAgainOnceABookOnItChanges() throws Exception {
        when(books.getBooks()).thenReturn(List.of(emma("Emma")));
        String tag = mvc.perform(get(SHELF)).andReturn().getResponse().getHeader("ETag");

        when(books.getBooks()).thenReturn(List.of(emma("Emma, a novel")));

        mvc.perform(get(SHELF).header("If-None-Match", tag))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Emma, a novel"));
    }

    private static BookDto emma(String title) {
        return new BookDto(
                ID,
                "emma-en-original",
                "emma",
                title,
                "Jane Austen",
                null,
                1815,
                null,
                160000,
                Language.EN,
                CEFR.C1,
                "original",
                null,
                null,
                null,
                55,
                null,
                true,
                false,
                false,
                CEFR.B2,
                false,
                List.of(),
                "A matchmaker who is wrong about everyone",
                EditionSpelling.BRITISH,
                List.of("FBC", "FRH", "1DDU-GB-E", "3MNB"),
                null);
    }
}
