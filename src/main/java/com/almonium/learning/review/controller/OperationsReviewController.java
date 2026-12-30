package com.almonium.learning.review.controller;

import com.almonium.auth.common.annotation.Auth;
import com.almonium.auth.common.annotation.RequireRecentLogin;
import com.almonium.learning.review.service.EnglishReviewSeedService;
import com.almonium.user.core.model.entity.User;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequireRecentLogin
public class OperationsReviewController {
    private final EnglishReviewSeedService seedService;

    @PostMapping("/ops/users/{userId}/review/seed-english")
    public EnglishReviewSeedService.Result seedEnglish(@PathVariable UUID userId, @Auth User operator) {
        return seedService.seed(userId, operator.getId());
    }
}
