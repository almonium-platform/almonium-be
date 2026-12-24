package com.almonium.learning.book.dto.response;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/** A book's page as it is kept and sent: gzipped, with a tag that changes only when the page does. */
public record BookText(byte[] gzipped, String etag) {
    public static BookText of(byte[] html) {
        try {
            var out = new ByteArrayOutputStream(html.length / 3);
            try (var gzip = new GZIPOutputStream(out)) {
                gzip.write(html);
            }
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(html);
            return new BookText(out.toByteArray(), HexFormat.of().formatHex(digest));
        } catch (IOException impossible) {
            throw new UncheckedIOException(impossible);
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }

    public byte[] html() {
        try (var gzip = new GZIPInputStream(new ByteArrayInputStream(gzipped))) {
            return gzip.readAllBytes();
        } catch (IOException damaged) {
            throw new UncheckedIOException(damaged);
        }
    }
}
