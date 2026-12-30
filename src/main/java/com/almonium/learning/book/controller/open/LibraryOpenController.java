package com.almonium.learning.book.controller.open;

import com.almonium.learning.book.controller.ShelfResponse;
import com.almonium.learning.book.service.AuthorProfiles;
import com.almonium.learning.book.service.LibraryDirectory;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/public/library")
@RequiredArgsConstructor
public class LibraryOpenController {
    private final AuthorProfiles directory;
    private final ObjectMapper mapper;

    @GetMapping("/authors")
    public ResponseEntity<byte[]> authors() {
        return ShelfResponse.of(directory.authors(), mapper);
    }

    @GetMapping
    public ResponseEntity<LibraryDirectory.Directory> index() {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(directory.visible());
    }

    @GetMapping("/portraits/{file:Q[0-9]+[.](?:jpg|png)}")
    public ResponseEntity<Resource> portrait(@PathVariable String file) {
        Resource photo = new ClassPathResource("library/portraits/" + file);
        if (!photo.exists()) {
            byte[] bytes = directory.portrait(file);
            if (bytes == null) return ResponseEntity.notFound().build();
            photo = new ByteArrayResource(bytes);
        }
        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(Duration.ofDays(7)).cachePublic())
                .contentType(file.endsWith(".jpg") ? MediaType.IMAGE_JPEG : MediaType.IMAGE_PNG)
                .body(photo);
    }
}
