package com.almonium.learning.book.controller.open;

import com.almonium.learning.book.service.BookSitemapService;
import com.almonium.learning.lexicon.pages.DictionaryIndex;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Optional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/** The sitemap the app domain's /sitemap.xml proxies to; robots.txt on that domain points at it. */
@Tag(name = "Books", description = "Operations related to discovering, managing, and interacting with books.")
@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SitemapOpenController {
    BookSitemapService sitemapService;
    DictionaryIndex dictionary;

    @GetMapping(value = "/public/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> sitemap() {
        return xml(dictionary.sitemapIndex(sitemapService.changed()));
    }

    @GetMapping(value = "/public/sitemap-books.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> books() {
        return xml(sitemapService.sitemap());
    }

    /** The files after the first; {@code /sitemap-books-1.xml} is not an address, the first has its own. */
    @GetMapping(value = "/public/sitemap-books-{file:[0-9]+}.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> books(@PathVariable int file) {
        return (file < 2 ? Optional.<String>empty() : sitemapService.file(file))
                .map(this::xml)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(value = "/public/sitemap-dictionary.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> languages() {
        return dictionary.ready() ? xml(dictionary.directorySitemap()) : warming();
    }

    @GetMapping(
            value = "/public/sitemap-dictionary-{language:[a-z]+}-{part:[0-9]+}.xml",
            produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> entries(@PathVariable String language, @PathVariable int part) {
        if (!dictionary.ready()) return warming();
        return dictionary
                .sitemap(language, part)
                .map(this::xml)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private ResponseEntity<String> warming() {
        return ResponseEntity.status(503).header("Retry-After", "60").build();
    }

    private ResponseEntity<String> xml(String body) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .cacheControl(CacheControl.noCache().cachePublic())
                .body(body);
    }
}
