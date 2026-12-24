package com.almonium.learning.book.controller;

import com.almonium.learning.book.dto.response.BookText;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

/**
 * Lets the browser keep a book's page but ask before every use: an unchanged page answers 304 with no body, and a
 * withdrawn one is refused as always, because the question goes through the same checks as the page.
 */
public final class BookTextResponse {
    private BookTextResponse() {}

    public static ResponseEntity<byte[]> of(BookText text, String acceptEncoding) {
        boolean gzip = acceptEncoding != null && acceptEncoding.contains("gzip");
        var response = ResponseEntity.ok()
                .cacheControl(CacheControl.noCache().cachePrivate())
                // Weak: the same page, compressed or not.
                .eTag("W/\"" + text.etag() + "\"")
                .varyBy(HttpHeaders.ACCEPT_ENCODING);
        if (!gzip) return response.body(text.html());
        return response.header(HttpHeaders.CONTENT_ENCODING, "gzip").body(text.gzipped());
    }
}
