package com.almonium.analyzer.analyzer.service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import tools.jackson.databind.JsonNode;

/** A tap may identify the headword, the whole expression, or one of its separated parts. */
public record ContextualUnit(String headword, UUID senseId) {
    public static ContextualUnit find(JsonNode resolution, String entry, String context, Integer wordStart) {
        Set<ContextualUnit> hits = new HashSet<>();
        int cursor = 0;
        for (var sentence : resolution.path("sentences")) {
            String text = sentence.path("text").asString("");
            int base = sentence.path("start").asInt(-1);
            if (wordStart != null && base < 0) {
                // Older whole-passage results contain only sentence-relative spans.
                int index = context.indexOf(text, cursor);
                if (index < 0) continue;
                cursor = index + text.length();
                base = context.codePointCount(0, index);
            }
            for (var unit : sentence.path("units")) {
                String headword = unit.path("headword").asString("");
                var surfaces = new java.util.ArrayList<String>();
                boolean tapped = wordStart == null;
                for (var part : unit.path("parts")) {
                    if (wordStart != null && base + part.get(0).asInt() == wordStart) tapped = true;
                    int start = text.offsetByCodePoints(0, part.get(0).asInt());
                    int end = text.offsetByCodePoints(0, part.get(1).asInt());
                    surfaces.add(text.substring(start, end));
                }
                if (!tapped) continue;
                if (surfaces.stream().anyMatch(entry::equalsIgnoreCase)
                        || entry.equalsIgnoreCase(String.join(" ", surfaces))
                        || entry.equalsIgnoreCase(headword)) {
                    var id = unit.path("senseId");
                    hits.add(new ContextualUnit(
                            headword.isBlank() ? entry : headword,
                            id.isString() ? UUID.fromString(id.asString()) : null));
                }
            }
        }
        // When the same surface has different meanings, a text-only tap cannot distinguish them.
        return hits.size() == 1 ? hits.iterator().next() : new ContextualUnit(entry, null);
    }
}
