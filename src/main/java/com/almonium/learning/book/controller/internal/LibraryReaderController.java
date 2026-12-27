package com.almonium.learning.book.controller.internal;

import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.service.LibraryReads;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/** The read key is deliberately independent of the key that lets Studio publish. */
@RestController
@Profile("prod")
public class LibraryReaderController {
    private final StudioSignature reader;
    private final ObjectMapper mapper;
    private final LibraryReads reads;

    public LibraryReaderController(
            @Value("${app.books.reader-secret}") String key, ObjectMapper mapper, LibraryReads reads) {
        if (key.isBlank() || key.length() < 32) throw new IllegalArgumentException("Missing library reader key");
        this.reader = new StudioSignature(key);
        this.mapper = mapper;
        this.reads = reads;
    }

    @PostMapping("/internal/books/catalog/reader")
    public ResponseEntity<?> read(
            @RequestHeader("X-Library-Time") long timestamp,
            @RequestHeader("X-Library-Signature") String signature,
            @RequestBody byte[] body)
            throws NoSuchAlgorithmException {
        reader.verify(timestamp, signature, body);
        LibraryRead request;
        try {
            request = mapper.readValue(body, LibraryRead.class);
        } catch (JacksonException badRequest) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed library query", badRequest);
        }
        if (request == null || request.operation() == null || !valid(request))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid library query");
        return switch (request.operation()) {
            case SHELF -> {
                byte[] bytes = mapper.writeValueAsBytes(reads.shelf());
                String version = HexFormat.of()
                        .formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
                if (version.equals(request.query()))
                    yield ResponseEntity.noContent().build();
                yield ResponseEntity.ok()
                        .header("X-Library-Version", version)
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .body(bytes);
            }
            case TITLES, WORK, COMING_FREE -> ResponseEntity.ok(reads.matches(request));
            case GUIDES, GUIDE -> ResponseEntity.ok(reads.guides(request));
        };
    }

    private static boolean valid(LibraryRead request) {
        boolean bounded = request.limit() >= 1 && request.limit() <= 50;
        String q = request.query();
        return switch (request.operation()) {
            case SHELF, GUIDES -> true;
            case WORK -> request.work() != null;
            case TITLES -> bounded && q != null && q.length() >= 2 && q.length() <= 600;
            case COMING_FREE ->
                bounded && request.year() >= 1 && request.year() <= 9999 && q != null && q.matches("[A-Z]{2}");
            case GUIDE ->
                q != null
                        && q.matches("[a-zA-Z0-9_-]{1,180}")
                        && (request.language() == null || request.language().matches("[a-zA-Z-]{2,12}"));
        };
    }
}
