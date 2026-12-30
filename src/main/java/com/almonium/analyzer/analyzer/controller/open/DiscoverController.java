package com.almonium.analyzer.analyzer.controller.open;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.service.ContextTrial;
import com.almonium.analyzer.analyzer.service.ContextualUnit;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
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
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
    DiscoverLookupService discoverLookupService;

    StudioClient studio;
    CurrentMember member;
    EffectiveAccessService access;
    BookExampleService bookExamples;
    ContextTrial trial;

    /** wordStart counts Unicode code points from the start of the supplied text. */
    public record Passage(String text, String entry, Integer wordStart) {
        private static final int LIMIT = 2000;

        Passage excerpt() {
            if (text == null || text.isBlank()) throw invalid();
            String word = entry == null ? "" : entry.strip();
            int length = text.codePointCount(0, text.length());
            int size = word.codePointCount(0, word.length());
            if (size > LIMIT || (word.isEmpty() && (wordStart != null || length > LIMIT))) throw invalid();
            int at = 0;
            if (wordStart != null) {
                if (wordStart < 0 || wordStart > length - size) throw invalid();
                at = text.offsetByCodePoints(0, wordStart);
                if (!text.regionMatches(true, at, word, 0, word.length())) throw invalid();
            } else if (length > LIMIT) {
                at = java.util.regex.Pattern.compile(
                                word,
                                java.util.regex.Pattern.LITERAL
                                        | java.util.regex.Pattern.CASE_INSENSITIVE
                                        | java.util.regex.Pattern.UNICODE_CASE)
                        .matcher(text)
                        .results()
                        .findFirst()
                        .map(java.util.regex.MatchResult::start)
                        .orElse(0);
            }
            int position = text.codePointCount(0, at);
            int left = Math.max(0, Math.min(length - LIMIT, position - (LIMIT - size) / 2));
            int from = text.offsetByCodePoints(0, left);
            int to = text.offsetByCodePoints(0, Math.min(length, left + LIMIT));
            String window = text.substring(from, to);
            String trimmed = window.stripLeading();
            int skipped = window.codePointCount(0, window.length() - trimmed.length());
            return new Passage(trimmed.stripTrailing(), entry, wordStart == null ? null : position - left - skipped);
        }

        private static ResponseStatusException invalid() {
            return new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid passage or word position");
        }
    }

    public record ContextSheet(
            @JsonUnwrapped DiscoverLookupResponse sheet,
            String resolutionStatus,
            List<List<Integer>> contextParts,
            JsonNode contextGrammar) {}

    @PostMapping("/public/discover/translations/{lang}/{fluent}")
    public Map<UUID, List<String>> translations(
            @PathVariable Language lang, @PathVariable Language fluent, @RequestBody List<UUID> senseIds) {
        if (senseIds.size() > Passage.LIMIT || senseIds.contains(null)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid passage sense IDs");
        }
        return discoverLookupService.translations(lang, fluent, senseIds);
    }

    @PostMapping("/public/discover/resolve/{lang}")
    public ResponseEntity<JsonNode> cached(@PathVariable Language lang, @RequestBody Passage passage) {
        var excerpt = passage.excerpt();
        return studio.cachedPassage(lang, excerpt.text(), excerpt.entry(), excerpt.wordStart());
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
        var excerpt = passage.excerpt();
        if (access.isPremium(user))
            return studio.resolvePassage(lang, excerpt.text(), excerpt.entry(), excerpt.wordStart());
        var entry = passage.entry();
        if (entry == null || entry.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Premium membership required");
        }
        return trial.resolve(user.getId(), lang, excerpt.text(), entry.strip(), excerpt.wordStart());
    }

    @GetMapping("/public/discover/lookup/{lang}/{translationLang}")
    public ResponseEntity<?> lookup(
            @PathVariable Language lang,
            @PathVariable Language translationLang,
            @RequestParam String entry,
            @RequestParam(required = false) String context,
            @RequestParam(defaultValue = "true") boolean requestEntry,
            @RequestParam(required = false) java.util.UUID senseId,
            @RequestParam(defaultValue = "false") boolean contextResolved,
            @RequestParam(required = false) String verbForm,
            @RequestParam(required = false) Integer wordStart) {
        if (senseId == null
                && !contextResolved
                && context != null
                && !context.isBlank()
                && !context.strip().equalsIgnoreCase(entry.strip())) {
            var excerpt = new Passage(context, entry, wordStart).excerpt();
            JsonNode body;
            try {
                body = studio.peekWord(lang, excerpt.text(), entry, excerpt.wordStart())
                        .getBody();
            } catch (ApiIntegrationException | ResponseStatusException unavailable) {
                // A cache outage or unsupported language must still allow a dictionary lookup.
                body = null;
            }
            if (body != null && "completed".equals(body.path("status").asString(""))) {
                int excerptStart = wordStart == null
                        ? context.codePointCount(0, context.indexOf(excerpt.text()))
                        : wordStart - excerpt.wordStart();
                var unit = ContextualUnit.find(body, entry.strip(), excerpt.text(), excerpt.wordStart(), excerptStart);
                var sheet = unit.senseId() == null
                        ? discoverLookupService.lookupSurface(
                                unit.headword(), entry, context, lang, translationLang, false)
                        : discoverLookupService.lookup(
                                entry,
                                context,
                                lang,
                                translationLang,
                                false,
                                unit.senseId(),
                                unit.grammar() == null
                                        ? null
                                        : unit.grammar().path("verbForm").asString(""));
                boolean matched = unit.senseId() != null
                        && sheet != null
                        && !sheet.senses().isEmpty()
                        && unit.senseId().equals(sheet.senses().getFirst().key());
                return ResponseEntity.ok(new ContextSheet(
                        sheet, matched ? "matched" : "unmatched", matched ? unit.parts() : List.of(), unit.grammar()));
            }
            return ResponseEntity.ok(discoverLookupService.lookup(entry, context, lang, translationLang, false));
        }
        if (senseId != null) {
            return ResponseEntity.ok(discoverLookupService.lookup(
                    entry, context, lang, translationLang, requestEntry, senseId, contextResolved ? verbForm : null));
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
     * read the whole entry and count as a reader's lookup each time. With {@code wait} the request is held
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
