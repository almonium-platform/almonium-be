package com.almonium.learning.book.controller.internal;

import com.almonium.learning.book.dto.request.BookSubjectsRequest;
import com.almonium.learning.book.service.BookSubjectsService;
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

/** Where the Studio sends what a work is about, in a subject list's codes, signed like a publication. */
@RestController
@Profile("!staging & !local")
@RequestMapping("/internal/books/subjects")
@RequiredArgsConstructor
public class BookSubjectsController {
    private final BookSubjectsService subjects;
    private final StudioSignature signature;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    @PutMapping
    public ResponseEntity<Void> keep(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        BookSubjectsRequest request;
        try {
            request = objectMapper.readValue(body, BookSubjectsRequest.class);
        } catch (Exception malformed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed subjects", malformed);
        }
        var violations = validator.validate(request);
        if (!violations.isEmpty()) {
            var first = violations.iterator().next();
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, first.getPropertyPath() + " " + first.getMessage());
        }
        subjects.keep(request);
        return ResponseEntity.noContent().build();
    }
}
