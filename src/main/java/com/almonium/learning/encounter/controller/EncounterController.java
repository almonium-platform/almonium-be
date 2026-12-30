package com.almonium.learning.encounter.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.encounter.dto.Encounter.*;
import com.almonium.learning.encounter.service.EncounterService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/encounters")
@RequiredArgsConstructor
@SkipLogging
public class EncounterController {
    private final EncounterService encounters;

    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void record(@Auth User user, @Valid @RequestBody Observation observation) {
        encounters.record(user.getId(), observation);
    }

    @GetMapping("/{language}")
    public Page history(
            @Auth User user,
            @PathVariable Language language,
            @RequestParam(required = false) @Size(min = 1, max = 255) String entry,
            @RequestParam(defaultValue = "0") @PositiveOrZero int offset) {
        return encounters.history(user.getId(), language, entry, offset);
    }
}
