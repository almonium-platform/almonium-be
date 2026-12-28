package com.almonium.analyzer.analyzer.controller.open;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.service.ContextTrial;
import com.almonium.analyzer.analyzer.service.ContextualUnit;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
import com.almonium.analyzer.analyzer.service.FrequencyService;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.book.service.BookExampleService;
import com.almonium.learning.book.service.StudioClient;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.subscription.service.EffectiveAccessService;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

@Tag(name = "Learning")
@RestController
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DiscoverController {
    FrequencyService frequencyService;
    DiscoverLookupService discoverLookupService;

    StudioClient studio;
    CurrentMember member;
    EffectiveAccessService access;
    BookExampleService bookExamples;
    ContextTrial trial;

    public record Passage(String text, String entry) {
        String excerpt() {
            if (text == null || text.isBlank() || (text.length() > 2000 && (entry == null || entry.isBlank()))) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Supply up to 2000 characters");
            }
            return ContextualUnit.excerpt(text.strip(), entry, 2000);
        }
    }

    public record ContextSheet(@JsonUnwrapped DiscoverLookupResponse sheet, String resolutionStatus) {}

    @PostMapping("/public/discover/resolve/{lang}")
    public ResponseEntity<JsonNode> cached(@PathVariable Language lang, @RequestBody Passage passage) {
        return studio.cachedPassage(lang, passage.excerpt(), passage.entry());
    }

    public record ContextAllowance(boolean premium, int remaining) {}

    @GetMapping("/discover/context-allowance")
    public ContextAllowance allowance() {
        var user = member.find().orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        boolean premium = access.isPremium(user);
        return new ContextAllowance(premium, premium ? 0 : trial.remaining(user.getId()));
    }

    @PostMapping("/discover/resolve/{lang}")
    public ResponseEntity<JsonNode> resolve(@PathVariable Language lang, @RequestBody Passage passage) {
        var user = member.find().orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        if (access.isPremium(user)) return studio.resolvePassage(lang, passage.excerpt(), passage.entry());
        var entry = passage.entry();
        if (entry == null || entry.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Premium membership required");
        }
        if (entry.length() > 2000) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid entry");
        return trial.resolve(user.getId(), lang, passage.excerpt(), entry.strip());
    }

    @GetMapping("/public/discover/freq/{lang}/")
    public ResponseEntity<Optional<Integer>> search(@PathVariable Language lang, @RequestParam String text) {
        return ResponseEntity.ok(frequencyService.getFrequency(lang, text));
    }

    @GetMapping("/public/discover/lookup/{lang}/{translationLang}")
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
            var excerpt = ContextualUnit.excerpt(context.strip(), entry, 2000);
            JsonNode body;
            try {
                body = studio.cachedPassage(lang, excerpt, entry).getBody();
            } catch (ApiIntegrationException | ResponseStatusException unavailable) {
                // A cache outage or unsupported language must still allow a dictionary lookup.
                body = null;
            }
            if (body != null && "completed".equals(body.path("status").asString(""))) {
                var unit = ContextualUnit.find(body, entry.strip());
                var sheet = unit.senseId() == null
                        ? discoverLookupService.lookupSurface(
                                unit.headword(), entry, context, lang, translationLang, false)
                        : discoverLookupService.lookup(entry, context, lang, translationLang, false, unit.senseId());
                boolean matched = unit.senseId() != null
                        && sheet != null
                        && !sheet.senses().isEmpty()
                        && unit.senseId().equals(sheet.senses().getFirst().key());
                return ResponseEntity.ok(new ContextSheet(sheet, matched ? "matched" : "unmatched"));
            }
            return ResponseEntity.ok(discoverLookupService.lookup(entry, context, lang, translationLang, false));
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
     * Sentences from books this reader may open that show the word, under the sense each one shows. Asked beside an
     * open sheet: a Studio that does not answer is an empty list, never an error.
     */
    @GetMapping("/public/discover/examples/{lang}")
    public ResponseEntity<BookExamplesResponse> examples(@PathVariable Language lang, @RequestParam String entry) {
        return ResponseEntity.ok(bookExamples.examplesFor(lang, entry));
    }

    /**
     * How the request for a word's entry stands, for a sheet that waits for it: lighter than a lookup, which would
     * fetch frequency data and count as a reader's lookup each time. With {@code wait} the request is held
     * while the entry is in line or being written and answered the moment that changes, or after that many seconds.
     */
    @GetMapping("/public/discover/wanted/{lang}")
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
