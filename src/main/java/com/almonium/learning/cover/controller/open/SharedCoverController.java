package com.almonium.learning.cover.controller.open;

import java.net.URI;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

/** Direct links to a local or staging API resolve to the same artwork as the web client. */
@RestController
@Profile({"staging", "local"})
@RequestMapping("/public/covers")
public class SharedCoverController {
    private static final String COVERS = "https://api.almonium.com/v1/public/covers";

    @GetMapping
    public ResponseEntity<Void> covers() {
        return redirect(URI.create(COVERS));
    }

    @GetMapping("/{workSlug}/image")
    public ResponseEntity<Void> image(@PathVariable String workSlug, @RequestParam Optional<String> v) {
        return redirect(UriComponentsBuilder.fromUriString(COVERS)
                .pathSegment("{slug}", "image")
                .queryParamIfPresent("v", v)
                .encode()
                .buildAndExpand(workSlug)
                .toUri());
    }

    private static ResponseEntity<Void> redirect(URI location) {
        return ResponseEntity.status(HttpStatus.TEMPORARY_REDIRECT)
                .location(location)
                .build();
    }
}
