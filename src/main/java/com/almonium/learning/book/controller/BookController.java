package com.almonium.learning.book.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.book.dto.response.BookDetails;
import com.almonium.learning.book.dto.response.BookMiniDetails;
import com.almonium.learning.book.service.BookService;
import com.almonium.user.core.model.entity.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@Tag(name = "Books", description = "Operations related to discovering, managing, and interacting with books.")
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookController {
    BookService bookService;
    ObjectMapper mapper;

    @GetMapping("/{bookId}/language/{language}")
    public ResponseEntity<BookDetails> getMyBook(
            @Auth User user, @PathVariable Language language, @PathVariable UUID bookId) {
        return ResponseEntity.ok(bookService.getBookById(user, language, bookId));
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookMiniDetails> getBookInfo(@Auth UUID userId, @PathVariable UUID bookId) {
        return ResponseEntity.ok(bookService.getBookById(userId, bookId));
    }

    @GetMapping("/{bookId}/parallel/{language}")
    public ResponseEntity<byte[]> getParallelBook(
            @Auth User user,
            @PathVariable Language language,
            @PathVariable UUID bookId,
            @RequestHeader(value = HttpHeaders.ACCEPT_ENCODING, required = false) String encodings) {
        return BookTextResponse.of(bookService.getParallelBook(user, language, bookId), encodings);
    }

    @GetMapping("/{bookId}/text")
    public ResponseEntity<byte[]> getText(
            @Auth User user,
            @PathVariable UUID bookId,
            @RequestHeader(value = HttpHeaders.ACCEPT_ENCODING, required = false) String encodings) {
        return BookTextResponse.of(bookService.getText(user, bookId), encodings);
    }

    @PostMapping("/{bookId}/language/{language}/favorite")
    public ResponseEntity<?> addToFavorites(
            @Auth User user, @PathVariable Language language, @PathVariable UUID bookId) {
        bookService.addToFavorites(user, bookId, language);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{bookId}/language/{language}/favorite")
    public ResponseEntity<Void> deleteFromFavorites(
            @Auth User user, @PathVariable Language language, @PathVariable UUID bookId) {
        boolean deleted = bookService.deleteFromFavorites(user, bookId, language);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /** The reader's shelf in one language, as a {@code BookshelfViewDto}. */
    @GetMapping("/language/{language}")
    public ResponseEntity<byte[]> getMyBooks(
            @Auth User user,
            @PathVariable Language language,
            @RequestParam(defaultValue = "true") boolean includeTranslations) {
        return ShelfResponse.of(bookService.getBooksInLanguage(user, language, includeTranslations), mapper);
    }

    @PostMapping("/{bookId}/opened")
    public int openReader(@Auth User user, @PathVariable UUID bookId) {
        return bookService.openReader(user, bookId);
    }

    @PostMapping("/{bookId}/shelf")
    public ResponseEntity<Void> changeShelf(
            @Auth User user, @PathVariable UUID bookId, @RequestParam BookService.ShelfAction action) {
        bookService.changeShelf(user, bookId, action);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/language/{language}/recent")
    public ResponseEntity<Void> clearRecent(@Auth User user, @PathVariable Language language) {
        bookService.clearRecent(user, language);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{bookId}/progress")
    public ResponseEntity<?> deleteBookProgress(@Auth User user, @PathVariable UUID bookId) {
        boolean success = bookService.deleteBookProgress(user, bookId);
        if (success) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{bookId}/progress")
    public ResponseEntity<?> saveBookProgress(
            @Auth User user,
            @PathVariable UUID bookId,
            @RequestParam int percentage,
            @RequestParam(required = false) Integer chapter) {
        bookService.saveBookProgress(user, bookId, percentage, chapter);
        return ResponseEntity.noContent().build();
    }
}
