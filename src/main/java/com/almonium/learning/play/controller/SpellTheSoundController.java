package com.almonium.learning.play.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.play.dto.request.SpellTheSoundAnswer;
import com.almonium.learning.play.dto.response.SpellTheSoundGrade;
import com.almonium.learning.play.dto.response.SpellTheSoundRound;
import com.almonium.learning.play.dto.response.SpellTheSoundStatus;
import com.almonium.learning.play.service.SpellTheSoundService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Spell the sound: words from the member's own deck, so every route is signed in. A round is picked afresh each
 * call, so neither read is cached.
 */
@RestController
@RequiredArgsConstructor
public class SpellTheSoundController {
    private final SpellTheSoundService spellTheSoundService;

    @GetMapping("/play/spell-the-sound/{language}/status")
    public ResponseEntity<SpellTheSoundStatus> status(@Auth User user, @PathVariable Language language) {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(spellTheSoundService.status(user, language));
    }

    @GetMapping("/play/spell-the-sound/{language}/round")
    public ResponseEntity<SpellTheSoundRound> round(@Auth User user, @PathVariable Language language) {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(spellTheSoundService.round(user, language));
    }

    @PostMapping("/play/spell-the-sound/items/{itemId}/answer")
    public ResponseEntity<SpellTheSoundGrade> answer(
            @Auth User user, @PathVariable UUID itemId, @Valid @RequestBody SpellTheSoundAnswer answer) {
        return ResponseEntity.ok(spellTheSoundService.answer(user, itemId, answer));
    }
}
