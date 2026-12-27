package com.almonium.learning.catalog.controller.internal;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.request.FoundYearRequest;
import com.almonium.learning.catalog.dto.response.FoundYear;
import com.almonium.learning.catalog.service.CatalogImportService;
import com.almonium.learning.catalog.service.CatalogImportService.ImportRun;
import com.almonium.learning.catalog.service.CatalogYears;
import jakarta.validation.Validator;
import java.util.Comparator;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

/**
 * The catalogue's upkeep from the studio's side, signed like its other internal calls and every one a POST: start
 * an import (what /ops' button does, for a session with no browser), ask how the last one went, and record the
 * year of first publication the studio found for a work that has none.
 */
@RestController
@Profile("!staging & !local")
@RequestMapping("/internal/books/catalog")
@RequiredArgsConstructor
public class CatalogUpkeepController {
    private final CatalogImportService catalogImportService;
    private final CatalogYears catalogYears;
    private final StudioSignature signature;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    @PostMapping("/import")
    public ResponseEntity<ImportRun> startImport(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(catalogImportService.startImport());
    }

    @PostMapping("/import/last")
    public ResponseEntity<ImportRun> lastImport(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        return ResponseEntity.ok(catalogImportService.lastRun());
    }

    @PostMapping("/years")
    public ResponseEntity<FoundYear> foundYear(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        FoundYearRequest request;
        try {
            request = objectMapper.readValue(body, FoundYearRequest.class);
        } catch (Exception exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed year", exception);
        }
        String violations = validator.validate(request).stream()
                .sorted(Comparator.comparing(
                        violation -> violation.getPropertyPath().toString()))
                .map(violation -> violation.getPropertyPath() + " " + violation.getMessage())
                .collect(Collectors.joining(", "));
        if (!violations.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid year: " + violations);
        }
        return ResponseEntity.ok(catalogYears.record(request.catalogWorkId(), request.publicationYear()));
    }
}
