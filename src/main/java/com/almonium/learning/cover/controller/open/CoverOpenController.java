package com.almonium.learning.cover.controller.open;

import com.almonium.learning.book.controller.ShelfResponse;
import com.almonium.learning.cover.service.CoverService;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

/** Cover art for the shelf: which works have some, and the image itself. Open to guests, like the shelf. */
@RestController
@RequestMapping("/public/covers")
@Profile("!staging & !local")
@RequiredArgsConstructor
public class CoverOpenController {
    private final CoverService coverService;
    private final ObjectMapper mapper;

    /** Which works have art, as a list of {@code CoverArt}; kept by the browser like the shelf it dresses. */
    @GetMapping
    public ResponseEntity<byte[]> covers() {
        return ShelfResponse.of(coverService.approved(), mapper);
    }

    @GetMapping("/{workSlug}/image")
    public ResponseEntity<byte[]> image(@PathVariable String workSlug, @RequestParam(required = false) String v) {
        return coverService
                .print(workSlug)
                .map(print -> ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(print.contentType()))
                        // An old tab may ask for an earlier version. Never cache the new bytes under that URL.
                        .cacheControl(
                                v != null && v.equals(print.version())
                                        ? CacheControl.maxAge(Duration.ofDays(365))
                                                .cachePublic()
                                                .immutable()
                                        : CacheControl.noStore())
                        .body(print.bytes()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
