package com.almonium.learning.lexicon.controller.open;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.learning.book.service.BookExampleService;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.pages.DictionaryIndex;
import com.almonium.learning.lexicon.pages.DictionaryPages;
import java.net.URI;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/public/dictionary", produces = MediaType.TEXT_HTML_VALUE + ";charset=UTF-8")
public class DictionaryPageController {
    private final Dictionary dictionary;
    private final DictionaryIndex index;
    private final DictionaryPages pages;
    private final BookExampleService bookExamples;

    @GetMapping
    public ResponseEntity<String> directory() {
        return index.ready() ? html(pages.directory(index.languages())) : unavailable();
    }

    @GetMapping("/{code:[a-z]{2,3}}")
    public ResponseEntity<String> browse(
            @PathVariable String code,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String word) {
        if (!index.ready()) return unavailable();
        var language = index.languages().get(code);
        if (language == null || page < 1 || page > Math.ceilDiv(language.words().size(), DictionaryPages.PAGE_SIZE))
            return missing();
        if (word != null && !word.isBlank()) {
            String target = word.strip();
            if (!DictionaryIndex.addressable(target)) return missing();
            if (!language.contains(target)) {
                int position = Collections.binarySearch(language.words(), target, String.CASE_INSENSITIVE_ORDER);
                if (position >= 0) target = language.words().get(position);
            }
            return ResponseEntity.status(303)
                    .location(URI.create(DictionaryIndex.path(code, target)))
                    .build();
        }
        return html(pages.browse(language, page));
    }

    @GetMapping("/{code:[a-z]{2,3}}/{word}")
    public ResponseEntity<String> entry(
            @PathVariable String code,
            @PathVariable String word,
            @RequestParam(required = false) String sense,
            @RequestParam(required = false) String via) {
        if (!DictionaryIndex.addressable(word)) return missing();
        return dictionary
                .publishedEntry(code, word)
                .map(entry -> html(pages.entry(
                        entry,
                        index.languages().get(code),
                        bookExamples.examplesForDictionary(code, word),
                        sense,
                        "share".equals(via))))
                .orElseGet(this::missing);
    }

    /** What a messenger draws under a shared link. */
    @GetMapping(value = "/{code:[a-z]{2,3}}/{word}/preview.png", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> preview(
            @PathVariable String code, @PathVariable String word, @RequestParam(required = false) String sense) {
        if (!DictionaryIndex.addressable(word)) return ResponseEntity.notFound().build();
        return dictionary
                .publishedEntry(code, word)
                .map(entry -> ResponseEntity.ok()
                        .contentType(MediaType.IMAGE_PNG)
                        .cacheControl(CacheControl.maxAge(1, TimeUnit.DAYS).cachePublic())
                        .body(pages.preview(entry, sense)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private ResponseEntity<String> html(String body) {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noCache().cachePublic())
                .body(body);
    }

    private ResponseEntity<String> missing() {
        return ResponseEntity.status(404).cacheControl(CacheControl.noStore()).body(pages.missing());
    }

    @ExceptionHandler(ApiIntegrationException.class)
    public ResponseEntity<String> unavailable() {
        return ResponseEntity.status(503)
                .cacheControl(CacheControl.noStore())
                .header("Retry-After", "60")
                .body("The dictionary is temporarily unavailable. Please try again shortly.");
    }
}
