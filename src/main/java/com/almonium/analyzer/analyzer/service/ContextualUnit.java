package com.almonium.analyzer.analyzer.service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import tools.jackson.databind.JsonNode;

/** A tap may identify the headword, the whole expression, or one of its separated parts. */
public record ContextualUnit(String headword, UUID senseId) {
    /** Reader paragraphs may exceed the passage allowance. Keep the selected word inside the excerpt. */
    public static String excerpt(String context, String entry, int limit) {
        if (context.length() <= limit) return context;
        int at = java.util.regex.Pattern.compile(
                        entry.strip(),
                        java.util.regex.Pattern.LITERAL
                                | java.util.regex.Pattern.CASE_INSENSITIVE
                                | java.util.regex.Pattern.UNICODE_CASE)
                .matcher(context)
                .results()
                .findFirst()
                .map(java.util.regex.MatchResult::start)
                .orElse(0);
        int start = Math.min(context.length() - limit, Math.max(0, at - limit / 2));
        int end = start + limit;
        if (Character.isLowSurrogate(context.charAt(start))) start++;
        if (end < context.length() && Character.isLowSurrogate(context.charAt(end))) end--;
        return context.substring(start, end).strip();
    }

    public static ContextualUnit find(JsonNode resolution, String entry) {
        Set<ContextualUnit> hits = new HashSet<>();
        for (var sentence : resolution.path("sentences")) {
            String text = sentence.path("text").asString("");
            for (var unit : sentence.path("units")) {
                String headword = unit.path("headword").asString("");
                var surfaces = new java.util.ArrayList<String>();
                for (var part : unit.path("parts")) {
                    int start = text.offsetByCodePoints(0, part.get(0).asInt());
                    int end = text.offsetByCodePoints(0, part.get(1).asInt());
                    surfaces.add(text.substring(start, end));
                }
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
