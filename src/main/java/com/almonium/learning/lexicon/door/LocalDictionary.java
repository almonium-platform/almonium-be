package com.almonium.learning.lexicon.door;

import com.almonium.infra.stats.repository.LanguagePulseStore;
import com.almonium.infra.stats.repository.LanguagePulseStore.LemmaCount;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.SenseHistoryResponse.SenseVersion;
import com.almonium.learning.lexicon.repository.EntryReportStore;
import com.almonium.learning.lexicon.repository.EntryReportStore.Target;
import com.almonium.learning.lexicon.repository.SenseComparisonStore;
import com.almonium.learning.lexicon.repository.SenseComparisonStore.SenseFacts;
import com.almonium.learning.lexicon.service.LexiconLookupService;
import com.almonium.learning.lexicon.service.SenseVersions;
import com.almonium.learning.play.dto.response.HigherLowerWord;
import com.almonium.learning.play.repository.HigherLowerWordStore;
import com.almonium.learning.play.repository.SpellTheSoundStore;
import com.almonium.learning.play.repository.SpellTheSoundStore.Reading;
import com.almonium.learning.play.repository.SpellTheSoundStore.WordDetail;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** The dictionary in this backend's own database: each question goes to the query that has always answered it. */
@Component
@HoldsTheDictionary
@RequiredArgsConstructor
public class LocalDictionary implements Dictionary {
    private final LexiconLookupService lookupService;
    private final HigherLowerWordStore higherLowerWords;
    private final SpellTheSoundStore soundSpellings;
    private final LanguagePulseStore pulse;
    private final EntryReportStore reports;
    private final SenseComparisonStore comparisons;
    private final SenseVersions versions;

    @Override
    public Optional<LexiconEntryResponse> lookup(String language, String text) {
        return lookupService.lookup(language, text);
    }

    @Override
    public LexiconMiss explain(String language, String text) {
        return lookupService.explain(language, text);
    }

    @Override
    public List<String> matchingLanguages(String excludedLanguage, String text) {
        return lookupService.matchingLanguages(excludedLanguage, text);
    }

    @Override
    public List<LexiconSuggestion> suggest(String language, String prefix, String fluent, int limit) {
        return lookupService.suggest(language, prefix, fluent, limit);
    }

    @Override
    public List<HigherLowerWord> sample(String language, String fluent, int perBand) {
        return higherLowerWords.sample(language, fluent, perBand);
    }

    @Override
    public List<Reading> readings(String language, String variety) {
        return soundSpellings.readings(language, variety);
    }

    @Override
    public Optional<WordDetail> detail(String language, String variety, String lemma, UUID senseKey) {
        return soundSpellings.detail(language, variety, lemma, senseKey);
    }

    @Override
    public Optional<String> definition(String language, String lemma) {
        return soundSpellings.definition(language, lemma);
    }

    @Override
    public List<LemmaCount> lemmas() {
        return pulse.lemmas();
    }

    @Override
    public Optional<Target> senseTarget(String language, UUID senseKey) {
        return reports.senseTarget(language, senseKey);
    }

    @Override
    public Optional<Target> wordTarget(String language, String headword) {
        return reports.wordTarget(language, headword);
    }

    @Override
    public List<Standing> standing(List<Reported> reported) {
        return reported.stream().map(reports::standing).toList();
    }

    @Override
    public Optional<SenseFacts> facts(UUID senseKey) {
        return comparisons.facts(senseKey);
    }

    @Override
    public List<SenseVersion> senseVersions(UUID senseKey) {
        return versions.of(senseKey);
    }
}
