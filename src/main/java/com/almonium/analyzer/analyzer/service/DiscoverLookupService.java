package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.dto.DiscoverFrequencyResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.mapper.DiscoverLexiconMapper;
import com.almonium.analyzer.analyzer.mapper.Respelling;
import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog.AnsweredBy;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages.MemberLanguages;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.WantedState;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Discover gets meanings only from our dictionary. When a standalone
 * lookup (no sentence context) misses the requested language altogether, the lexicon is checked across other languages
 * so a reader who forgot which language profile was active still gets their entry or a clear explanation instead of a
 * dead end. A sheet the lexicon stands behind in no language says what the word is, as far as the index of spellings
 * can tell: {@code miss}.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DiscoverLookupService {
    private final Dictionary dictionary;
    private final DiscoverLexiconMapper lexiconMapper;
    private final DiscoverLookupRecorder lookupRecorder;
    private final DiscoverMemberLanguages memberLanguages;
    private final DiscoverEntryWait entryWait;

    /** Translate known matches in one read, without requesting missing entries or resolving context. */
    public Map<UUID, List<String>> translations(Language language, Language fluent, List<UUID> senseIds) {
        return dictionary.senseTranslations(
                code(language), code(fluent), senseIds.stream().distinct().toList());
    }

    public DiscoverLookupResponse lookup(
            String rawEntry, String rawContext, Language language, Language translationLanguage) {
        return lookup(rawEntry, rawContext, language, translationLanguage, true);
    }

    public DiscoverLookupResponse lookup(
            String rawEntry, String rawContext, Language language, Language translationLanguage, boolean requestEntry) {
        return lookupSurface(rawEntry, rawEntry, rawContext, language, translationLanguage, requestEntry);
    }

    public DiscoverLookupResponse lookupSurface(
            String rawEntry,
            String surface,
            String rawContext,
            Language language,
            Language translationLanguage,
            boolean requestEntry) {
        return lookup(
                normalizeRequired(rawEntry),
                normalizeOptional(rawContext),
                language,
                translationLanguage,
                requestEntry,
                null,
                List.of(),
                normalizeRequired(surface));
    }

    private DiscoverLookupResponse lookup(
            String entry,
            String context,
            Language language,
            Language translationLanguage,
            boolean requestEntry,
            Language redirectedFrom,
            List<Language> otherLanguages,
            String surface) {
        boolean scriptMatches = LanguageScripts.matches(language, entry);

        LexiconMiss miss = null;
        Wanted wanted = null;
        if (scriptMatches) {
            Optional<LexiconEntryResponse> lexiconEntry = dictionary.lookup(code(language), entry);
            if (lexiconEntry.isPresent() && !lexiconEntry.get().lexemes().isEmpty()) {
                LexiconEntryResponse found = lexiconEntry.get();
                lookupRecorder.record(entry, language, translationLanguage, AnsweredBy.LEXICON, null);
                return lexiconResponse(
                        entry,
                        context,
                        language,
                        translationLanguage,
                        found,
                        redirectedFrom,
                        otherLanguages,
                        null,
                        surface,
                        null);
            }

            miss = explainMiss(entry, language);
            if (requestEntry) {
                wanted = want(entry, language, miss);
            }
        }

        if (context == null && redirectedFrom == null && (miss == null || miss.generation() == null)) {
            Optional<DiscoverLookupResponse> redirected =
                    resolveCrossLanguageMiss(entry, language, translationLanguage, scriptMatches, requestEntry);
            if (redirected.isPresent()) {
                return redirected.get();
            }
        }

        if (scriptMatches) {
            lookupRecorder.record(entry, language, translationLanguage, AnsweredBy.NOTHING, miss);
        }
        return new DiscoverLookupResponse(
                entry,
                context,
                language,
                translationLanguage,
                null,
                null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                redirectedFrom,
                otherLanguages,
                !scriptMatches,
                miss,
                wanted);
    }

    /** A saved chapter match may belong to a phrase or to a lemma spelled differently from the tap. */
    public DiscoverLookupResponse lookup(
            String rawEntry,
            String rawContext,
            Language language,
            Language translationLanguage,
            boolean requestEntry,
            UUID senseId) {
        return lookup(rawEntry, rawContext, language, translationLanguage, requestEntry, senseId, null);
    }

    public DiscoverLookupResponse lookup(
            String rawEntry,
            String rawContext,
            Language language,
            Language translationLanguage,
            boolean requestEntry,
            UUID senseId,
            String verbForm) {
        String surface = normalizeRequired(rawEntry);
        var target = dictionary.senseTarget(code(language), senseId);
        if (target.isPresent()) {
            String headword = target.get().headword();
            var entry = dictionary.lookup(code(language), headword);
            if (entry.isPresent()
                    && entry.get().lexemes().stream()
                            .flatMap(word -> word.senses().stream())
                            .anyMatch(sense -> senseId.equals(sense.key()))) {
                lookupRecorder.record(headword, language, translationLanguage, AnsweredBy.LEXICON, null);
                return lexiconResponse(
                        headword,
                        normalizeOptional(rawContext),
                        language,
                        translationLanguage,
                        entry.get(),
                        null,
                        List.of(),
                        senseId,
                        surface,
                        verbForm);
            }
        }
        return lookup(surface, rawContext, language, translationLanguage, requestEntry);
    }

    /**
     * How the request for a word's entry stands, for a sheet that waits for it. It asks for nothing new: the lookup
     * did. While the word is in line or being written the answer is held for up to {@code waitSeconds} and given
     * the moment the entry is published, so the sheet is told and does not ask on a timer.
     */
    public Wanted wanted(String rawEntry, Language language, int waitSeconds) {
        return wanted(rawEntry, language, waitSeconds, null);
    }

    public Wanted wanted(String rawEntry, Language language, int waitSeconds, String phase) {
        String entry = normalizeRequired(rawEntry);
        if (!LanguageScripts.matches(language, entry)) {
            return new Wanted(null, WantedState.NOT_WANTED);
        }
        var duration = Duration.ofSeconds(Math.max(0, waitSeconds));
        return phase == null
                ? entryWait.standing(code(language), entry, duration)
                : entryWait.standing(code(language), entry, duration, phase);
    }

    /** What the word is when the lexicon has no entry for it; the sheet is never lost to a failure here. */
    private LexiconMiss explainMiss(String entry, Language language) {
        try {
            return dictionary.explain(code(language), entry);
        } catch (RuntimeException exception) {
            log.warn("Discover miss not explained for {} in {}: {}", loggable(entry), language, exception.getMessage());
            return null;
        }
    }

    /** Ordinary lookups request only the dictionary's exact approved headwords. */
    private Wanted want(String entry, Language language, LexiconMiss miss) {
        if (miss == null || miss.generation() != LexiconMiss.Generation.APPROVED) {
            return null;
        }
        try {
            Wanted wanted = dictionary.want(code(language), entry);
            return wanted == null || wanted.state() == WantedState.NOT_WANTED ? null : wanted;
        } catch (RuntimeException exception) {
            log.warn("Discover entry not asked for {} in {}: {}", loggable(entry), language, exception.getMessage());
            return null;
        }
    }

    private Optional<DiscoverLookupResponse> resolveCrossLanguageMiss(
            String entry,
            Language requestedLanguage,
            Language requestedTranslationLanguage,
            boolean scriptMatches,
            boolean requestEntry) {
        List<Language> matches = toLanguages(dictionary.matchingLanguages(code(requestedLanguage), entry));
        if (matches.isEmpty()) {
            return Optional.empty();
        }

        MemberLanguages member = memberLanguages.current();
        List<Language> redirectCandidates = member.signedIn()
                ? matches.stream().filter(member.activeTargets()::contains).toList()
                : matches;

        if (!redirectCandidates.isEmpty()) {
            Language resolved = redirectCandidates.getFirst();
            List<Language> others = List.copyOf(redirectCandidates.subList(1, redirectCandidates.size()));
            Language resolvedTranslation =
                    resolveTranslationLanguage(resolved, requestedTranslationLanguage, member.fluent());
            return Optional.of(
                    lookup(entry, null, resolved, resolvedTranslation, requestEntry, requestedLanguage, others, entry));
        }

        List<Language> orderedAvailable = new ArrayList<>(matches);
        orderedAvailable.sort(
                Comparator.comparing((Language candidate) -> !member.fluent().contains(candidate)));
        return Optional.of(new DiscoverLookupResponse(
                entry,
                null,
                requestedLanguage,
                requestedTranslationLanguage,
                null,
                null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                null,
                List.copyOf(orderedAvailable),
                !scriptMatches,
                null,
                null));
    }

    private DiscoverLookupResponse lexiconResponse(
            String entry,
            String context,
            Language language,
            Language translationLanguage,
            LexiconEntryResponse found,
            Language requestedLanguage,
            List<Language> availableLanguages,
            UUID senseId,
            String surface,
            String verbForm) {
        // Split usage parents before numbering senses or comparing sounds. An ordinary lookup
        // may also have several headwords (forms and aliases), which stay together as before.
        List<DiscoverLookupResponse> additional = List.of();
        if (found.usageMatch()) {
            var parents = usageParents(found);
            found = parents.getFirst();
            additional = parents.stream()
                    .skip(1)
                    .map(parent -> lexiconResponse(
                            entry,
                            context,
                            language,
                            translationLanguage,
                            parent,
                            null,
                            List.of(),
                            null,
                            surface,
                            null))
                    .toList();
        }
        var senses = lexiconMapper.toSenses(found, code(translationLanguage));
        var match = lexiconMapper.matchForm(found, surface, senseId, verbForm);
        var readings = new ArrayList<>(lexiconMapper.toPronunciations(
                found, ReadingInPassage.said(dictionary, found, surface, context, senseId), surface));
        // When the past is spelled like the lemma, use its recorded form in each available variety.
        if (("past".equals(verbForm) || "participle".equals(verbForm)) && "en".equals(found.language())) {
            // One headword reading can be shared with a noun. Keep it for the unaffected senses.
            for (var form : match.readings()) {
                if (!form.matchesContext() || !surface.equalsIgnoreCase(form.form())) continue;
                readings.replaceAll(own -> Objects.equals(form.variety(), own.variety())
                        ? own.withSenses(own.senses().stream()
                                .filter(i -> !form.senses().contains(i))
                                .toList())
                        : own);
            }
            readings.removeIf(own -> own.senses().isEmpty());
        }
        for (var reading : match.readings()) {
            // an unmarked form of another word said as the reader's word itself is (them under they) adds nothing
            boolean told = !reading.matchesContext()
                    && readings.stream()
                            .anyMatch(own -> Objects.equals(own.variety(), reading.variety())
                                    && DiscoverLexiconMapper.sameSound(own, reading));
            if (!told) readings.add(reading);
        }
        // A homographic noun can still have the headword sound. Lead with the verb the reader tapped.
        if (verbForm != null && !verbForm.isBlank() && "en".equals(found.language())) {
            readings.sort(Comparator.comparing(reading -> !reading.matchesContext()));
        }
        // for a reader who does not read the phonetic alphabet: each transcription in the letters of their language
        var respelled = readings.stream()
                .map(reading ->
                        reading.withRespelling(Respelling.of(reading.ipa(), code(language), code(translationLanguage))))
                .toList();
        var sheet = new DiscoverLookupResponse(
                entry,
                context,
                language,
                translationLanguage,
                DiscoverLexiconMapper.PROVIDER,
                DiscoverFrequencyResponse.of(found),
                senses,
                respelled,
                lexiconMapper.toHomophones(found),
                lexiconMapper.toLexemes(found),
                requestedLanguage,
                availableLanguages,
                false,
                null,
                null,
                found.pronunciationGuide(),
                entry.equals(found.text()) ? null : found.text(),
                additional);
        UUID preferred = senseId != null ? senseId : match.sense();
        return preferred == null ? sheet : sheet.preferSense(preferred);
    }

    private static List<LexiconEntryResponse> usageParents(LexiconEntryResponse usage) {
        var parents = usage.lexemes().stream()
                .collect(Collectors.groupingBy(LexemeView::headword, LinkedHashMap::new, Collectors.toList()));
        return parents.values().stream()
                .map(words ->
                        new LexiconEntryResponse(usage.language(), usage.text(), words, usage.pronunciationGuide()))
                .toList();
    }

    private static Language resolveTranslationLanguage(
            Language resolvedLanguage, Language requestedTranslationLanguage, Set<Language> fluentLanguages) {
        if (requestedTranslationLanguage != resolvedLanguage) {
            return requestedTranslationLanguage;
        }
        return fluentLanguages.stream()
                .filter(fluent -> fluent != resolvedLanguage)
                .min(Comparator.comparing(Enum::name))
                .orElse(resolvedLanguage == Language.EN ? Language.UK : Language.EN);
    }

    private static List<Language> toLanguages(List<String> codes) {
        List<Language> languages = new ArrayList<>(codes.size());
        for (String raw : codes) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            try {
                languages.add(Language.valueOf(raw.trim().toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException ignored) {
                // Unknown language code in lexicon table: skip rather than fail the lookup.
            }
        }
        return languages;
    }

    /** The lexicon keys languages by the lowercase code the {@link Language} constant spells. */
    private static String code(Language language) {
        return language.name().toLowerCase(Locale.ROOT);
    }

    /** The entry is typed by the visitor; a line break in it must not forge a second log line. */
    private static String loggable(String entry) {
        return entry.replaceAll("[\\r\\n]", " ");
    }

    private String normalizeRequired(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Discover entry must not be blank");
        }
        return value.strip().replaceAll("\\s+", " ");
    }

    private String normalizeOptional(String value) {
        return value == null || value.isBlank() ? null : value.strip().replaceAll("\\s+", " ");
    }
}
