package com.almonium.learning.lexicon.controller.open;

import com.almonium.learning.lexicon.door.AsksForTheDictionary;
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
 * A pronunciation clip where the dictionary is another backend's: entries name their clips by a path under the API
 * base, so a client asks here, and is sent to the backend that has the clip.
 */
@RestController
@AsksForTheDictionary
@RequestMapping("/public/lexicon/clips")
public class RemoteClipController {
    private final String remoteUrl;

    public RemoteClipController(@Value("${app.lexicon.remote-url}") String remoteUrl) {
        this.remoteUrl = remoteUrl.replaceAll("/+$", "");
    }

    @GetMapping("/{clipId}")
    public ResponseEntity<Void> clip(@PathVariable UUID clipId) {
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(remoteUrl + "/public/lexicon/clips/" + clipId))
                .build();
    }
}
