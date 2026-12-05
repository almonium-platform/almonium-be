package com.almonium.analyzer.analyzer.controller.open;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.analyzer.service.ContextualUnit;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
import com.almonium.analyzer.analyzer.service.FrequencyService;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.book.service.StudioClient;
import com.almonium.learning.lexicon.dto.response.Wanted;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

@Tag(name = "Learning")
@RestController
@RequestMapping("/public/discover")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DiscoverController {
    FrequencyService frequencyService;
    DiscoverLookupService discoverLookupService;

    StudioClient studio;
    CurrentMember member;

    public record Passage(String text) {}

    @PostMapping("/resolve/{lang}")
    public ResponseEntity<JsonNode> resolve(@PathVariable Language lang, @RequestBody Passage passage) {
        String text = passage.text();
        int limit = member.id().isPresent() ? 2000 : 400;
        if (text == null || text.isBlank() || text.length() > limit) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Passage must contain 1 to " + limit + " characters");
        }
        return studio.resolvePassage(lang, text);
    }

    @GetMapping("/freq/{lang}/")
    public ResponseEntity<Optional<Integer>> search(@PathVariable Language lang, @RequestParam String text) {
        return ResponseEntity.ok(frequencyService.getFrequency(lang, text));
    }

    @GetMapping("/lookup/{lang}/{translationLang}")
    public ResponseEntity<?> lookup(
            @PathVariable Language lang,
            @PathVariable Language translationLang,
            @RequestParam String entry,
            @RequestParam(required = false) String context,
            @RequestParam(defaultValue = "true") boolean requestEntry,
            @RequestParam(required = false) java.util.UUID senseId,
            @RequestParam(defaultValue = "false") boolean contextResolved) {
        if (senseId == null
                && !contextResolved
                && context != null
                && !context.isBlank()
                && !context.strip().equalsIgnoreCase(entry.strip())) {
            int limit = member.id().isPresent() ? 2000 : 400;
            var excerpt = ContextualUnit.excerpt(context, entry, limit);
            ResponseEntity<JsonNode> resolution;
            try {
                resolution = studio.resolvePassage(lang, excerpt);
            } catch (ResponseStatusException unsupported) {
                // The broader dictionary also supports languages outside Studio's book catalogue.
                if (unsupported.getStatusCode() != HttpStatus.BAD_REQUEST) throw unsupported;
                return ResponseEntity.ok(
                        discoverLookupService.lookup(entry, context, lang, translationLang, requestEntry));
            }
            var body = resolution.getBody();
            if (resolution.getStatusCode() == HttpStatus.ACCEPTED) {
                return ResponseEntity.accepted().header("Retry-After", "2").body(body);
            }
            if (body == null || !"completed".equals(body.path("status").asString(""))) {
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Context resolution failed");
            }
            var unit = ContextualUnit.find(body, entry.strip());
            entry = unit.headword();
            senseId = unit.senseId();
            requestEntry = false;
        }
        if (senseId != null) {
            return ResponseEntity.ok(
                    discoverLookupService.lookup(entry, context, lang, translationLang, requestEntry, senseId));
        }
        if (!requestEntry || contextResolved) {
            return ResponseEntity.ok(discoverLookupService.lookup(entry, context, lang, translationLang, false));
        }
        return ResponseEntity.ok(discoverLookupService.lookup(entry, context, lang, translationLang));
    }

    /**
     * How the request for a word's entry stands, for a sheet that waits for it: lighter than a lookup, which would
     * call the translation provider and count as a reader's lookup each time. With {@code wait} the request is held
     * while the entry is in line or being written and answered the moment that changes, or after that many seconds.
     */
    @GetMapping("/wanted/{lang}")
    public ResponseEntity<Wanted> wanted(
            @PathVariable Language lang,
            @RequestParam String entry,
            @RequestParam(defaultValue = "0") int wait,
            @RequestParam(required = false) String after) {
        return ResponseEntity.ok(
                after == null
                        ? discoverLookupService.wanted(entry, lang, wait)
                        : discoverLookupService.wanted(entry, lang, wait, after));
    }
}
