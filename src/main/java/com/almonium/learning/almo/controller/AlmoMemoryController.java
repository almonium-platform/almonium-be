package com.almonium.learning.almo.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.almo.dto.AlmoMemory;
import com.almonium.learning.almo.service.AlmoMemoryService;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@SkipLogging
@RequestMapping("/almo/chats/{language}/memory")
@RequiredArgsConstructor
public class AlmoMemoryController {
    private final AlmoMemoryService memory;

    @GetMapping
    public ResponseEntity<AlmoMemory> read(@Auth User user, @PathVariable Language language) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(memory.read(user, language));
    }

    @PutMapping
    public ResponseEntity<AlmoMemory> save(
            @Auth User user, @PathVariable Language language, @Valid @RequestBody AlmoMemory request) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(memory.save(user, language, request));
    }
}
