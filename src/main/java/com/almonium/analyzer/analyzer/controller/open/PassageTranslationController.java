package com.almonium.analyzer.analyzer.controller.open;

import com.almonium.analyzer.analyzer.service.PassageTranslationService;
import com.almonium.analyzer.analyzer.service.PassageTranslationService.Translation;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.subscription.service.EffectiveAccessService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class PassageTranslationController {
    private final PassageTranslationService translations;
    private final CurrentMember member;
    private final EffectiveAccessService access;

    @PostMapping("/public/discover/translate/{source}/{target}")
    public Translation cached(
            @PathVariable Language source, @PathVariable Language target, @RequestBody List<String> sentences) {
        return translations.translate(source, target, sentences, false);
    }

    @PostMapping("/discover/translate/{source}/{target}")
    public Translation translate(
            @PathVariable Language source, @PathVariable Language target, @RequestBody List<String> sentences) {
        var user = member.find().orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        if (!access.isPremium(user)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        return translations.translate(source, target, sentences, true);
    }
}
