package com.almonium.learning.book.controller;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import tools.jackson.databind.ObjectMapper;

/**
 * Lets the browser keep a shelf but ask before every use: a shelf that has not changed answers 304 with no body,
 * where it used to be sent whole on every visit. The answer is the reader's own (their country decides which books
 * are on it, and a signed-in reader's carries their progress), so it is kept by their browser and by nothing between.
 * The tag is of the bytes sent, so anything that changes the shelf changes it.
 */
public final class ShelfResponse {
    private ShelfResponse() {}

    public static ResponseEntity<byte[]> of(Object shelf, ObjectMapper mapper) {
        byte[] json = mapper.writeValueAsBytes(shelf);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .cacheControl(CacheControl.noCache().cachePrivate())
                // Weak: the same shelf, compressed on the way out or not.
                .eTag("W/\"" + tag(json) + "\"")
                .body(json);
    }

    private static String tag(byte[] json) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(json);
            return HexFormat.of().formatHex(digest, 0, 16);
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }
}
