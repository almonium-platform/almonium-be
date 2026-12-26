package com.almonium.learning.book.controller;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.book.dto.response.EditionOfferDto;
import com.almonium.learning.book.service.EditionPurchaseService;
import com.almonium.subscription.dto.response.SessionResponseDto;
import com.almonium.user.core.model.entity.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** A reader pays once to have a missing edition of a book made. */
@Tag(name = "Books", description = "Operations related to discovering, managing, and interacting with books.")
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class EditionPurchaseController {
    EditionPurchaseService editionPurchaseService;

    /** What a payment would bring this reader beyond the edition: the first one comes with a month of Premium. */
    @GetMapping("/purchases/offer")
    public ResponseEntity<EditionOfferDto> offer(@Auth User user) {
        return ResponseEntity.ok(editionPurchaseService.offer(user));
    }

    /** Opens the payment for this book in this language; the answer is the Paddle page that takes it. */
    @PostMapping("/{bookId}/language/{language}/purchase")
    public ResponseEntity<SessionResponseDto> purchase(
            @Auth User user, @PathVariable UUID bookId, @PathVariable Language language) {
        return ResponseEntity.ok(new SessionResponseDto(editionPurchaseService.checkout(user, bookId, language)));
    }
}
