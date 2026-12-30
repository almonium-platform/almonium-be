package com.almonium.learning.daily.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.daily.dto.DailyRead.*;
import com.almonium.learning.daily.service.DailyReadService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.LocalDate;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/daily-reads/{language}")
@RequiredArgsConstructor
@SkipLogging
public class DailyReadController {
    private final DailyReadService reads;

    @GetMapping
    public Shelf shelf(
            @Auth User user,
            @PathVariable Language language,
            @RequestParam(defaultValue = "0") @Min(-720) @Max(840) int offset) {
        return reads.shelf(user, language, offset);
    }

    @PostMapping
    public Issue create(
            @Auth User user,
            @PathVariable Language language,
            @RequestParam(defaultValue = "0") @Min(-720) @Max(840) int offset,
            @RequestParam(defaultValue = "true") boolean queue) {
        return reads.create(user, language, offset, queue);
    }

    @GetMapping("/history")
    public History history(
            @Auth User user,
            @PathVariable Language language,
            @RequestParam(defaultValue = "false") boolean saved,
            @RequestParam(required = false) LocalDate before) {
        return reads.history(user, language, saved, before);
    }

    @GetMapping("/{id}")
    public Issue open(@Auth User user, @PathVariable Language language, @PathVariable UUID id) {
        return reads.open(user, language, id);
    }

    @PutMapping("/{id}/bookmark")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void bookmark(
            @Auth User user, @PathVariable Language language, @PathVariable UUID id, @RequestParam boolean saved) {
        reads.bookmark(user, language, id, saved);
    }
}
