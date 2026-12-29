package com.almonium.learning.book.controller;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.book.dto.response.RestRequestDto;
import com.almonium.learning.book.service.RestRequestService;
import com.almonium.user.core.model.entity.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** A reader at the end of a first chapter asks for the rest of the book. */
@Tag(name = "Books", description = "Operations related to discovering, managing, and interacting with books.")
@RestController
@RequestMapping("/books/{bookId}/rest")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class RestRequestController {
    RestRequestService restRequests;

    @GetMapping
    public ResponseEntity<RestRequestDto> get(@Auth User user, @PathVariable UUID bookId) {
        return ResponseEntity.ok(new RestRequestDto(restRequests.asked(user, bookId)));
    }

    @PutMapping
    public ResponseEntity<RestRequestDto> ask(@Auth User user, @PathVariable UUID bookId) {
        restRequests.ask(user, bookId);
        return ResponseEntity.ok(new RestRequestDto(true));
    }

    @DeleteMapping
    public ResponseEntity<RestRequestDto> takeBack(@Auth User user, @PathVariable UUID bookId) {
        restRequests.takeBack(user, bookId);
        return ResponseEntity.ok(new RestRequestDto(false));
    }
}
