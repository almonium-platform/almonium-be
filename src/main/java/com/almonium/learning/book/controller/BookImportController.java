package com.almonium.learning.book.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.book.dto.request.BookImportMetadataRequest;
import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.BookImportDto;
import com.almonium.learning.book.dto.response.BookImportQuotaDto;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.dto.response.LibrarySuggestionDto;
import com.almonium.learning.book.service.LibrarySuggestionService;
import com.almonium.learning.book.service.UserBookImportService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.Duration;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Validated
@RestController
@RequestMapping("/book-imports")
@RequiredArgsConstructor
public class BookImportController {
    private final UserBookImportService importService;
    private final LibrarySuggestionService librarySuggestionService;

    @PostMapping
    public ResponseEntity<BookImportDto> create(
            @Auth User user,
            @RequestPart("file") MultipartFile file,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(defaultValue = "") String description,
            @RequestParam(required = false) Language language,
            @RequestParam(required = false) @Min(1) @Max(9999) Integer publicationYear) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(importService.create(user, file, title, author, description, language, publicationYear));
    }

    @GetMapping
    public ResponseEntity<List<BookImportDto>> list(@Auth User user) {
        return ResponseEntity.ok(importService.list(user));
    }

    @GetMapping("/quota")
    public ResponseEntity<BookImportQuotaDto> quota(@Auth User user) {
        return ResponseEntity.ok(importService.quota(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookImportDto> get(@Auth User user, @PathVariable UUID id) {
        return ResponseEntity.ok(importService.get(user, id));
    }

    @PutMapping("/{id}/metadata")
    public ResponseEntity<BookImportDto> confirmMetadata(
            @Auth User user, @PathVariable UUID id, @Valid @RequestBody BookImportMetadataRequest request) {
        return ResponseEntity.ok(importService.confirmMetadata(user, id, request));
    }

    /** Replaces the file behind an import; the details stay and the allowance is not spent again. */
    @PutMapping("/{id}/file")
    public ResponseEntity<BookImportDto> replaceFile(
            @Auth User user, @PathVariable UUID id, @RequestPart("file") MultipartFile file) {
        return ResponseEntity.ok(importService.replaceFile(user, id, file));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Auth User user, @PathVariable UUID id) {
        importService.delete(user, id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/suggestion")
    public ResponseEntity<LibrarySuggestionDto> suggest(@Auth User user, @PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(librarySuggestionService.suggest(user, id));
    }

    @DeleteMapping("/{id}/suggestion")
    public ResponseEntity<Void> withdrawSuggestion(@Auth User user, @PathVariable UUID id) {
        librarySuggestionService.withdraw(user, id);
        return ResponseEntity.noContent().build();
    }

    /** The cover the upload carries, for its owner alone; 404 when the file has none. */
    @GetMapping("/{id}/cover")
    public ResponseEntity<byte[]> cover(@Auth User user, @PathVariable UUID id) {
        return importService
                .cover(user, id)
                .map(cover -> ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(cover.contentType()))
                        .cacheControl(CacheControl.maxAge(Duration.ofDays(1)).cachePrivate())
                        .body(cover.content()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/text")
    public ResponseEntity<byte[]> text(@Auth User user, @PathVariable UUID id) {
        return ResponseEntity.ok(importService.text(user, id));
    }

    @GetMapping("/{id}/chapters")
    public ResponseEntity<List<BookChapter>> chapters(@Auth User user, @PathVariable UUID id) {
        return ResponseEntity.ok(importService.chapters(user, id));
    }

    @GetMapping("/{id}/chapters/{sequence}/vocabulary")
    public ResponseEntity<ChapterVocabulary> chapterVocabulary(
            @Auth User user, @PathVariable UUID id, @PathVariable int sequence) {
        return ResponseEntity.ok(importService.chapterVocabulary(user, id, sequence));
    }

    @PostMapping("/{id}/progress")
    public ResponseEntity<Void> saveReadingProgress(
            @Auth User user, @PathVariable UUID id, @RequestParam @Min(0) @Max(100) int percentage) {
        importService.saveReadingProgress(user, id, percentage);
        return ResponseEntity.noContent().build();
    }
}
