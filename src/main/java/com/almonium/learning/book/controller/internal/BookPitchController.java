package com.almonium.learning.book.controller.internal;

import com.almonium.learning.book.dto.request.BookPitchRequest;
import com.almonium.learning.book.service.BookPitches;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

/** Where the Studio sends a work's pitch once it is written and its claims are checked, signed like a publication. */
@RestController
@Profile("!staging & !local")
@RequestMapping("/internal/books/pitches")
@RequiredArgsConstructor
public class BookPitchController {
    private final BookPitches pitches;
    private final StudioSignature signature;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    @PutMapping
    public ResponseEntity<Void> keep(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        BookPitchRequest request;
        try {
            request = objectMapper.readValue(body, BookPitchRequest.class);
        } catch (Exception malformed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed pitch", malformed);
        }
        var violations = validator.validate(request);
        if (!violations.isEmpty()) {
            var first = violations.iterator().next();
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, first.getPropertyPath() + " " + first.getMessage());
        }
        pitches.keep(request);
        return ResponseEntity.noContent().build();
    }
}
