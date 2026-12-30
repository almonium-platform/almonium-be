package com.almonium.card.deck.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.card.deck.dto.StudyDecks.*;
import com.almonium.card.deck.repository.StudyDeckRepository;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.User;
import jakarta.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class StudyDeckService {
    private final LearnerFinder learners;
    private final Dictionary dictionary;
    private final StudyDeckRepository decks;
    private final LearningItemRepository cards;
    private final Catalogue catalogue;
    private final Map<String, Set<String>> allowed;

    public StudyDeckService(
            LearnerFinder learners,
            Dictionary dictionary,
            StudyDeckRepository decks,
            LearningItemRepository cards,
            ObjectMapper mapper)
            throws IOException {
        this.learners = learners;
        this.dictionary = dictionary;
        this.decks = decks;
        this.cards = cards;
        catalogue =
                mapper.readValue(new ClassPathResource("study-decks.json").getContentAsByteArray(), Catalogue.class);
        allowed = catalogue.facets().stream()
                .collect(Collectors.toMap(
                        Facet::id,
                        facet -> facet.options().stream().map(Option::id).collect(Collectors.toUnmodifiableSet())));
        catalogue.starters().forEach(deck -> validate(deck.rules()));
    }

    public Library library(User user, Language language) {
        var learner = learners.findLearner(user, language);
        return new Library(catalogue, decks.list(learner.getId()), learner.isActive());
    }

    public Dictionary.DeckCount count(User user, Language language, Filters filters) {
        validate(filters.rules());
        learners.findLearner(user, language);
        return dictionary.deckCount(language.name().toLowerCase(Locale.ROOT), filters.rules());
    }

    public Page search(User user, Language language, Search search) {
        validate(search.rules());
        var learner = learners.findLearner(user, language);
        var page = dictionary.deck(
                language.name().toLowerCase(Locale.ROOT),
                search.fluent().name().toLowerCase(Locale.ROOT),
                search.rules(),
                search.offset(),
                20);
        var keys = page.items().stream().map(Dictionary.DeckSense::key).toList();
        return new Page(page.total(), page.items(), keys.isEmpty() ? List.of() : cards.keptSenses(learner, keys));
    }

    public Saved create(User user, Language language, Draft draft) {
        validate(draft.rules());
        return decks.create(learners.findActiveLearner(user, language).getId(), draft);
    }

    public Saved update(User user, Language language, UUID id, Draft draft) {
        validate(draft.rules());
        if (!decks.update(learners.findActiveLearner(user, language).getId(), id, draft)) {
            throw new EntityNotFoundException("Deck not found");
        }
        return new Saved(id, draft.title().strip(), draft.rules());
    }

    public void delete(User user, Language language, UUID id) {
        if (!decks.delete(learners.findActiveLearner(user, language).getId(), id)) {
            throw new EntityNotFoundException("Deck not found");
        }
    }

    private void validate(Map<String, List<String>> rules) {
        if (rules.isEmpty()) throw new BadUserRequestActionException("Choose at least one filter.");
        rules.forEach((facet, values) -> {
            var choices = allowed.get(facet);
            if (choices == null
                    || values == null
                    || values.isEmpty()
                    || values.size() > choices.size()
                    || values.stream().anyMatch(value -> value == null || !choices.contains(value))
                    || new HashSet<>(values).size() != values.size()) {
                throw new BadUserRequestActionException("Invalid deck filter.");
            }
        });
    }
}
