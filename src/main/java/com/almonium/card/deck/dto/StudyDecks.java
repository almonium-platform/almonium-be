package com.almonium.card.deck.dto;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary.DeckSense;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class StudyDecks {
    private StudyDecks() {}

    public record Option(String id, String name) {}

    public record Facet(String id, String name, List<Option> options) {}

    public record Starter(String title, Map<String, List<String>> rules) {}

    public record Catalogue(List<Facet> facets, List<Starter> starters) {}

    public record Saved(UUID id, String title, Map<String, List<String>> rules) {}

    public record Library(Catalogue catalogue, List<Saved> saved, boolean active) {}

    public record Draft(
            @NotBlank @Size(max = 80) String title,
            @NotEmpty Map<String, List<String>> rules) {}

    public record Filters(@NotEmpty Map<String, List<String>> rules) {}

    public record Search(
            @NotEmpty Map<String, List<String>> rules,
            @NotNull Language fluent,
            @Min(0) int offset) {}

    public record Page(long total, List<DeckSense> items, List<UUID> kept) {}
}
