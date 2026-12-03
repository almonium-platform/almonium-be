package com.almonium.learning.lexicon.controller.open;

import java.net.URI;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The files of the dictionary a client asks this API for: a pronunciation clip, which entries name by a path under
 * this API's base, and the schema of an entry, which the Lexicon API page links. The dictionary service has both,
 * so the client is sent there.
 */
@RestController
@RequestMapping("/public/lexicon")
public class LexiconRedirectController {
    private final String dictionaryUrl;

    public LexiconRedirectController(@Value("${app.lexicon.public-url}") String dictionaryUrl) {
        this.dictionaryUrl = dictionaryUrl.replaceAll("/+$", "");
    }

    @GetMapping("/clips/{clipId}")
    public ResponseEntity<Void> clip(@PathVariable UUID clipId) {
        return sent("/public/lexicon/clips/" + clipId);
    }

    @GetMapping("/schema")
    public ResponseEntity<Void> schema() {
        return sent("/public/lexicon/schema");
    }

    private ResponseEntity<Void> sent(String path) {
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(dictionaryUrl + path))
                .build();
    }
}
