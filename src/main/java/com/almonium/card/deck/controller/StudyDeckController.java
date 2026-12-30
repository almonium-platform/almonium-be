package com.almonium.card.deck.controller;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.card.deck.dto.StudyDecks.*;
import com.almonium.card.deck.service.StudyDeckService;
import com.almonium.learning.lexicon.door.Dictionary.DeckCount;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/study-decks/{language}")
@RequiredArgsConstructor
public class StudyDeckController {
    private final StudyDeckService service;

    @GetMapping
    public Library list(@PathVariable Language language, @Auth User user) {
        return service.library(user, language);
    }

    @PostMapping("/count")
    public DeckCount count(@PathVariable Language language, @Valid @RequestBody Filters filters, @Auth User user) {
        return service.count(user, language, filters);
    }

    @PostMapping("/search")
    public Page search(@PathVariable Language language, @Valid @RequestBody Search search, @Auth User user) {
        return service.search(user, language, search);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Saved create(@PathVariable Language language, @Valid @RequestBody Draft draft, @Auth User user) {
        return service.create(user, language, draft);
    }

    @PutMapping("/{id}")
    public Saved update(
            @PathVariable Language language, @PathVariable UUID id, @Valid @RequestBody Draft draft, @Auth User user) {
        return service.update(user, language, id, draft);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Language language, @PathVariable UUID id, @Auth User user) {
        service.delete(user, language, id);
    }
}
