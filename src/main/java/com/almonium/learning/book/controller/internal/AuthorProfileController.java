package com.almonium.learning.book.controller.internal;

import com.almonium.learning.book.dto.response.AuthorCandidate;
import com.almonium.learning.book.service.AuthorProfiles;
import jakarta.validation.Validator;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@RestController
@Profile("!staging & !local")
@RequestMapping("/internal/books/catalog/author-profiles")
@RequiredArgsConstructor
public class AuthorProfileController {
    private final StudioSignature signature;
    private final AuthorProfiles profiles;
    private final ObjectMapper mapper;
    private final Validator validator;

    record Introduction(
            @NotNull @Pattern(regexp = "Q[0-9]{1,30}") String wikidataId,
            @NotNull @Size(max = 300) String biography,
            @NotNull @Size(max = 350) String guide) {}

    @PostMapping("/next")
    public AuthorCandidate next(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        return profiles.next();
    }

    @PutMapping
    public void keep(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        Introduction intro;
        try {
            intro = mapper.readValue(body, Introduction.class);
        } catch (Exception malformed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed author", malformed);
        }
        if (intro == null
                || !validator.validate(intro).isEmpty()
                || intro.biography().isBlank() != intro.guide().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid author");
        profiles.keep(intro.wikidataId(), intro.biography(), intro.guide());
    }
}
