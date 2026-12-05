package com.almonium.learning.lexicon.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/lexicon")
@RequiredArgsConstructor
public class EntryGenerationController {
    private final EffectiveAccessService access;
    private final Dictionary dictionary;

    public record EntryRequest(@NotBlank @Size(max = 200) String entry) {}

    @PostMapping("/{language}/requests")
    public Wanted request(@Auth User user, @PathVariable Language language, @Valid @RequestBody EntryRequest request) {
        if (!access.isPremium(user)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Premium membership required");
        }
        return dictionary.requestEntry(
                language.name().toLowerCase(Locale.ROOT),
                request.entry().strip().replaceAll("\\s+", " "));
    }
}
