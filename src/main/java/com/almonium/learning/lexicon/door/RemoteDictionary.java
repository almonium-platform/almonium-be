package com.almonium.learning.lexicon.door;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.infra.stats.repository.LanguagePulseStore.LemmaCount;
import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.lexicon.dto.response.AffixEntry;
import com.almonium.learning.lexicon.dto.response.EntryCount;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.SenseHistoryResponse.SenseVersion;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.dto.response.WordFormation;
import com.almonium.learning.lexicon.repository.EntryReportStore.Target;
import com.almonium.learning.lexicon.repository.SenseComparisonStore.SenseFacts;
import com.almonium.learning.play.dto.response.HigherLowerWord;
import java.lang.reflect.Method;
import java.time.Clock;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * The dictionary service, asked over its signed internal surface. There is one, and production, staging and a
 * developer's machine all ask it, so entries are published, voiced and corrected in one place only. An answer that does not come is a failed integration: the caller's request answers 502.
 */
@Component
public class RemoteDictionary implements Dictionary {
    static final String PATH = "/internal/lexicon/ask";

    private final RestTemplate restTemplate;
    private final StudioSignature signature;
    private final DictionaryWire wire;
    private final Clock clock;
    private final String remoteUrl;

    public RemoteDictionary(
            RestTemplate restTemplate,
            DictionaryWire wire,
            Clock clock,
            @Value("${app.lexicon.url}") String remoteUrl,
            @Value("${app.lexicon.secret}") String secret) {
        if (remoteUrl == null || remoteUrl.isBlank()) {
            throw new IllegalStateException("app.lexicon.url (LEXICON_URL) must name the dictionary service to ask");
        }
        this.restTemplate = restTemplate;
        this.signature = new StudioSignature(secret);
        this.wire = wire;
        this.clock = clock;
        this.remoteUrl = remoteUrl.replaceAll("/+$", "");
    }

    @Override
    public List<WordFormation> formations(String language, String word) {
        return ask("formations", language, word);
    }

    @Override
    public List<AffixEntry> affixes(String language) {
        return ask("affixes", language);
    }

    @Override
    public Optional<LexiconEntryResponse> lookup(String language, String text) {
        return ask("lookup", language, text);
    }

    @Override
    public LexiconMiss explain(String language, String text) {
        return ask("explain", language, text);
    }

    @Override
    public Wanted want(String language, String text) {
        return ask("want", language, text);
    }

    @Override
    public Wanted requestEntry(String language, String text) {
        return ask("requestEntry", language, text);
    }

    @Override
    public boolean recognizes(String language, String text) {
        return ask("recognizes", language, text);
    }

    @Override
    public Wanted awaited(String language, String text, int seconds) {
        return ask("awaited", language, text, seconds);
    }

    @Override
    public Wanted awaitedSince(String language, String text, int seconds, String phase) {
        return ask("awaitedSince", language, text, seconds, phase);
    }

    @Override
    public List<String> matchingLanguages(String excludedLanguage, String text) {
        return ask("matchingLanguages", excludedLanguage, text);
    }

    @Override
    public List<LexiconSuggestion> suggest(String language, String prefix, String fluent, int limit) {
        return ask("suggest", language, prefix, fluent, limit);
    }

    @Override
    public DeckCount deckCount(String language, Map<String, List<String>> rules) {
        return ask("deckCount", language, rules);
    }

    @Override
    public DeckPage deck(String language, String fluent, Map<String, List<String>> rules, int offset, int limit) {
        return ask("deck", language, fluent, rules, offset, limit);
    }

    @Override
    public List<HigherLowerWord> sample(String language, String fluent, int perBand) {
        return ask("sample", language, fluent, perBand);
    }

    @Override
    public List<Reading> readings(String language, String variety) {
        return ask("readings", language, variety);
    }

    @Override
    public Optional<WordDetail> detail(String language, String variety, String lemma, UUID senseKey) {
        return ask("detail", language, variety, lemma, senseKey);
    }

    @Override
    public Optional<String> definition(String language, String lemma) {
        return ask("definition", language, lemma);
    }

    @Override
    public List<LemmaCount> lemmas() {
        return ask("lemmas");
    }

    @Override
    public List<EntryCount> entryCounts() {
        return ask("entryCounts");
    }

    @Override
    public Optional<LexiconEntryResponse> publishedEntry(String language, String headword) {
        return ask("publishedEntry", language, headword);
    }

    @Override
    public List<LanguageRevision> sitemapRevisions() {
        return ask("sitemapRevisions");
    }

    @Override
    public List<PublishedWord> sitemapWords(String language, String after, int limit) {
        return ask("sitemapWords", language, after, limit);
    }

    @Override
    public Optional<Target> senseTarget(String language, UUID senseKey) {
        return ask("senseTarget", language, senseKey);
    }

    @Override
    public Optional<Target> wordTarget(String language, String headword) {
        return ask("wordTarget", language, headword);
    }

    @Override
    public List<Standing> standing(List<Reported> reported) {
        return reported.isEmpty() ? List.of() : ask("standing", reported);
    }

    @Override
    public Map<UUID, List<String>> senseTranslations(String language, String fluent, List<UUID> keys) {
        return keys.isEmpty() ? Map.of() : ask("senseTranslations", language, fluent, keys);
    }

    @Override
    public Optional<SenseFacts> facts(UUID senseKey) {
        return ask("facts", senseKey);
    }

    @Override
    public List<SenseVersion> senseVersions(UUID senseKey) {
        return ask("senseVersions", senseKey);
    }

    @SuppressWarnings("unchecked")
    private <T> T ask(String question, Object... arguments) {
        Method method = DictionaryWire.question(question).orElseThrow();
        byte[] body = wire.ask(question, arguments);
        long timestamp = clock.instant().getEpochSecond();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Almonium-Studio-Timestamp", Long.toString(timestamp));
        headers.set("X-Almonium-Studio-Signature", signature.sign(timestamp, body));
        byte[] answer;
        try {
            answer = restTemplate
                    .exchange(remoteUrl + PATH, HttpMethod.POST, new HttpEntity<>(body, headers), byte[].class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("The dictionary did not answer: " + question, exception);
        }
        if (answer == null) {
            throw new ApiIntegrationException("The dictionary answered nothing: " + question);
        }
        return (T) wire.answered(method, answer);
    }
}
