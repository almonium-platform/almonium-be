package com.almonium.analyzer.analyzer.controller.open;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
import com.almonium.analyzer.analyzer.service.FrequencyService;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.dto.response.Wanted;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Learning")
@RestController
@RequestMapping("/public/discover")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DiscoverController {
    FrequencyService frequencyService;
    DiscoverLookupService discoverLookupService;

    @GetMapping("/freq/{lang}/")
    public ResponseEntity<Optional<Integer>> search(@PathVariable Language lang, @RequestParam String text) {
        return ResponseEntity.ok(frequencyService.getFrequency(lang, text));
    }

    @GetMapping("/lookup/{lang}/{translationLang}")
    public ResponseEntity<DiscoverLookupResponse> lookup(
            @PathVariable Language lang,
            @PathVariable Language translationLang,
            @RequestParam String entry,
            @RequestParam(required = false) String context,
            @RequestParam(defaultValue = "true") boolean requestEntry) {
        if (!requestEntry) {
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
