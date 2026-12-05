package com.almonium.learning.book.controller.open;

import com.almonium.learning.book.service.BookPageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;

/** Authorizes nginx to serve the app shell for a published book or chapter. */
@RestController
@RequiredArgsConstructor
public class BookPageOpenController {
    private final BookPageService pages;

    @GetMapping({"/public/book-pages/{editionSlug}", "/public/book-pages/{editionSlug}/{sequence}"})
    public ResponseEntity<Void> bookPage(
            @PathVariable String editionSlug, @PathVariable(required = false) Integer sequence) {
        try {
            HttpStatus status = pages.exists(editionSlug, sequence) ? HttpStatus.NO_CONTENT : HttpStatus.FORBIDDEN;
            return ResponseEntity.status(status).build();
        } catch (RestClientException unavailable) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .cacheControl(CacheControl.noStore())
                    .build();
        }
    }
}
