package com.almonium.learning.book.controller.open;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.controller.BookTextResponse;
import com.almonium.learning.book.controller.ShelfResponse;
import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.BookDetails;
import com.almonium.learning.book.dto.response.BookPassage;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.service.BookService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@Tag(name = "Books", description = "Operations related to discovering, managing, and interacting with books.")
@RestController
@RequestMapping("/public/books")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookOpenController {
    BookService bookService;
    ObjectMapper mapper;

    @GetMapping("/{editionSlug}/chapters")
    public ResponseEntity<List<BookChapter>> getChapters(@PathVariable String editionSlug) {
        return ResponseEntity.ok(bookService.getPublicChapters(editionSlug));
    }

    @GetMapping("/{editionSlug}/chapters/{sequence}/passage")
    public BookPassage getPassage(
            @PathVariable String editionSlug, @PathVariable int sequence, @RequestParam String text) {
        return bookService.getPublicPassage(editionSlug, sequence, text);
    }

    @GetMapping("/{editionSlug}/chapters/{sequence}/vocabulary")
    public ResponseEntity<ChapterVocabulary> getChapterVocabulary(
            @PathVariable String editionSlug, @PathVariable int sequence) {
        return ResponseEntity.ok(bookService.getPublicChapterVocabulary(editionSlug, sequence));
    }

    /** The whole shelf, as a list of {@code BookDto}. */
    @GetMapping
    public ResponseEntity<byte[]> getAllBooks() {
        return ShelfResponse.of(bookService.getBooks(), mapper);
    }

    /** One language's shelf, as a list of {@code BookDto}. */
    @GetMapping("/lang/{language}")
    public ResponseEntity<byte[]> getMyBooks(@PathVariable Language language) {
        return ShelfResponse.of(bookService.getBooksInLanguage(language), mapper);
    }

    @GetMapping("/{editionSlug}")
    public ResponseEntity<BookDetails> getBook(@PathVariable String editionSlug) {
        return ResponseEntity.ok(bookService.getPublicBook(editionSlug));
    }

    @GetMapping("/{editionSlug}/text")
    public ResponseEntity<byte[]> getText(
            @PathVariable String editionSlug,
            @RequestHeader(value = HttpHeaders.ACCEPT_ENCODING, required = false) String encodings) {
        return BookTextResponse.of(bookService.getPublicText(editionSlug), encodings);
    }

    @GetMapping("/{editionSlug}/parallel/{language}")
    public ResponseEntity<byte[]> getParallelText(
            @PathVariable String editionSlug,
            @PathVariable Language language,
            @RequestHeader(value = HttpHeaders.ACCEPT_ENCODING, required = false) String encodings) {
        return BookTextResponse.of(bookService.getPublicParallelBook(editionSlug, language), encodings);
    }

    @GetMapping("/{editionSlug}/parallel-edition/{companionSlug}")
    public ResponseEntity<byte[]> getParallelEdition(
            @PathVariable String editionSlug,
            @PathVariable String companionSlug,
            @RequestHeader(value = HttpHeaders.ACCEPT_ENCODING, required = false) String encodings) {
        return BookTextResponse.of(bookService.getPublicParallelEdition(editionSlug, companionSlug), encodings);
    }
}
