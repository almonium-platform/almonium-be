package com.almonium.analyzer.analyzer.controller.open;

import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.service.StudioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

@RestController
@RequiredArgsConstructor
public class GrammarTranslationController {
    private final StudioClient studio;
    private final DiscoverMemberLanguages languages;

    public record Passage(String ref) {
        String key() {
            if (ref == null || !ref.matches("[0-9a-f]{64}")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid grammar reference");
            }
            return ref;
        }
    }

    @PostMapping("/public/discover/grammar/{target}")
    public ResponseEntity<JsonNode> cached(@PathVariable Language target, @RequestBody Passage passage) {
        return studio.grammar(passage.key(), target, false);
    }

    @PostMapping("/discover/grammar/{target}")
    public ResponseEntity<JsonNode> translate(@PathVariable Language target, @RequestBody Passage passage) {
        String key = passage.key();
        var member = languages.current();
        if (!member.signedIn() || !member.fluent().contains(target)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return studio.grammar(key, target, true);
    }
}
