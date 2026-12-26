package com.almonium.learning.book.controller;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.learning.book.controller.open.BookOpenController;
import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

class BookTextResponseTest {
    static final String PAGE = "/public/books/emma/text";
    static final BookText TEXT = BookText.of("<p>Emma</p>".getBytes());

    BookService books = mock(BookService.class);
    MockMvc mvc = MockMvcBuilders.standaloneSetup(new BookOpenController(books, new ObjectMapper()))
            .build();

    @Test
    void sendsTheKeptPageCompressedAndLetsTheBrowserKeepIt() throws Exception {
        when(books.getPublicText("emma")).thenReturn(TEXT);

        String tag = mvc.perform(get(PAGE).header("Accept-Encoding", "gzip, br"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Encoding", "gzip"))
                .andExpect(header().string("Cache-Control", containsString("no-cache")))
                .andExpect(content().bytes(TEXT.gzipped()))
                .andReturn()
                .getResponse()
                .getHeader("ETag");
        mvc.perform(get(PAGE).header("If-None-Match", tag))
                .andExpect(status().isNotModified())
                .andExpect(content().bytes(new byte[0]));
    }

    @Test
    void sendsPlainTextToAClientThatCannotUnpack() throws Exception {
        when(books.getPublicText("emma")).thenReturn(TEXT);

        mvc.perform(get(PAGE))
                .andExpect(header().doesNotExist("Content-Encoding"))
                .andExpect(content().string("<p>Emma</p>"));
    }
}
