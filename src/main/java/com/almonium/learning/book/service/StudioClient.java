package com.almonium.learning.book.service;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.dto.response.BooksSpendLine;
import com.almonium.learning.book.dto.response.ProcessorIngestStatus;
import com.almonium.learning.book.dto.response.ProcessorTranslationEstimate;
import com.almonium.learning.book.dto.response.ProcessorTranslationStatus;
import com.almonium.learning.book.dto.response.StoredFile;
import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.library.LibraryReader;
import java.math.BigDecimal;
import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;

@Slf4j
@Service
public class StudioClient {
    /** A reader's open dictionary sheet waits for the book examples, so Studio gets this long and no longer. */
    private static final Duration EXAMPLES_TIMEOUT = Duration.ofSeconds(3);

    private final RestTemplate restTemplate;
    private final RestTemplate hurried;
    private final RestTemplate wordCache;

    @Value("${app.books.studio-url}")
    private String studioUrl;

    @Value("${app.books.published-url:}")
    private String publishedUrl = "";

    @Value("${app.books.publisher-secret}")
    private String sharedSecret;

    /**
     * True where the processor is another environment's: staging reads production's books and may ask it to make
     * none. A private import or a wanted book ordered from here would be made there, reported to production's
     * backend only, and never arrive.
     */
    @Value("${app.books.read-only:false}")
    private boolean readOnly;

    private final Optional<LibraryReader> library;

    public StudioClient(RestTemplate restTemplate, Optional<LibraryReader> library) {
        this.library = library;
        this.restTemplate = restTemplate;
        var converters = restTemplate.getMessageConverters();
        this.hurried = withTimeout(EXAMPLES_TIMEOUT, converters);
        this.wordCache = withTimeout(Duration.ofMillis(900), converters);
    }

    private static RestTemplate withTimeout(
            Duration timeout, List<org.springframework.http.converter.HttpMessageConverter<?>> converters) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(timeout);
        factory.setReadTimeout(timeout);
        // Django reads the JSON body by Content-Length. Streaming a chunked POST loses the word selection.
        var client = new RestTemplate(new BufferingClientHttpRequestFactory(factory));
        if (converters != null && !converters.isEmpty()) client.setMessageConverters(converters);
        return client;
    }

    public void createPrivateImport(
            UUID importId,
            UUID ownerId,
            String ownerLabel,
            MultipartFile source,
            String title,
            String author,
            String description,
            Language language,
            Integer publicationYear) {
        refuseIfReadOnly(readOnly);
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("import_id", importId.toString());
        body.add("owner_id", ownerId.toString());
        body.add("owner_label", ownerLabel == null ? "" : ownerLabel);
        // Whatever the owner left blank is detected from the file after ingestion.
        if (title != null && !title.isBlank()) body.add("title", title);
        if (author != null && !author.isBlank()) body.add("author", author);
        body.add("description", description == null ? "" : description);
        if (language != null) body.add("language", processorCode(language));
        if (publicationYear != null) body.add("publication_year", publicationYear.toString());
        try {
            body.add("source_file", new NamedByteArrayResource(source.getBytes(), source.getOriginalFilename()));
        } catch (java.io.IOException exception) {
            throw new IllegalArgumentException("Could not read uploaded book", exception);
        }

        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        try {
            restTemplate.exchange(
                    studioUrl + "/internal/imports/", HttpMethod.POST, new HttpEntity<>(body, headers), JsonNode.class);
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
    }

    /** Replaces the processor's copy of the owner's confirmed details. */
    public void updatePrivateImportMetadata(
            UUID importId,
            UUID ownerId,
            String title,
            String author,
            String description,
            Language language,
            Integer publicationYear) {
        refuseIfReadOnly(readOnly);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("title", title);
        body.put("author", author);
        body.put("description", description == null ? "" : description);
        body.put("language", processorCode(language));
        body.put("publication_year", publicationYear);
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/imports/{id}/metadata/")
                .queryParam("owner_id", ownerId)
                .buildAndExpand(importId)
                .toUriString();
        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        try {
            restTemplate.exchange(url, HttpMethod.PUT, new HttpEntity<>(body, headers), JsonNode.class);
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
    }

    /** Submit or poll the same passage. Studio returns 202 until sense resolution finishes. */
    public ResponseEntity<JsonNode> resolvePassage(Language language, String text, String entry, Integer wordStart) {
        return passage(restTemplate, language, text, entry, wordStart, "/internal/resolve/");
    }

    public ResponseEntity<JsonNode> cachedPassage(Language language, String text, String entry, Integer wordStart) {
        return passage(restTemplate, language, text, entry, wordStart, "/internal/resolve/cached/");
    }

    /** Opening a word can fall back to its ordinary sheet. Trial checks and paid work keep their usual timeout. */
    public ResponseEntity<JsonNode> peekWord(Language language, String text, String entry, Integer wordStart) {
        try {
            return passage(wordCache, language, text, entry, wordStart, "/internal/resolve/cached/");
        } catch (ApiIntegrationException unavailable) {
            // Retry only a transient cache read. Never resubmit a paid request here.
            if (!(unavailable.getCause() instanceof org.springframework.web.client.ResourceAccessException))
                throw unavailable;
            return passage(wordCache, language, text, entry, wordStart, "/internal/resolve/cached/");
        }
    }

    public ResponseEntity<JsonNode> grammar(String ref, Language target, boolean generate) {
        var payload = Map.of("ref", ref, "target", processorCode(target), "generate", generate);
        try {
            var result = hurried.postForEntity(
                    studioUrl + "/internal/resolve/grammar/",
                    new HttpEntity<>(payload, internalHeaders()),
                    JsonNode.class);
            return ResponseEntity.status(result.getStatusCode()).body(result.getBody());
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio grammar translation unavailable", exception);
        }
    }

    private ResponseEntity<JsonNode> passage(
            RestTemplate client, Language language, String text, String entry, Integer wordStart, String path) {
        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        var payload = new java.util.HashMap<String, Object>();
        if (wordStart != null) payload.put("wordStart", wordStart);
        payload.put("language", processorCode(language));
        payload.put("text", text);
        if (entry != null && !entry.isBlank()) payload.put("entry", entry.strip());
        try {
            var result = client.exchange(
                    studioUrl + path, HttpMethod.POST, new HttpEntity<>(payload, headers), JsonNode.class);
            return ResponseEntity.status(result.getStatusCode()).body(result.getBody());
        } catch (HttpClientErrorException.BadRequest unsupported) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported passage or resolver language");
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio resolution unavailable", exception);
        }
    }

    /**
     * One sentence of a published book that shows a word, as Studio picked it: the dictionary sense it shows, where
     * it stands, the looked-up form's code-point offsets in {@code text} (end exclusive), whether a learner can
     * follow it alone, and how good an example Studio's free rules think it is.
     */
    public record BookSentence(
            String senseKey,
            String editionSlug,
            int chapterSequence,
            String text,
            int wordStart,
            int wordEnd,
            boolean clear,
            double score) {}

    /**
     * The book sentences Studio keeps for a word, in its order. Discover shows them beside a sheet that is already
     * open, so a Studio that is slow, down, answering nonsense or not yet serving this route is an empty list and
     * never an error. A row that lacks a field or whose offsets fall outside its text is left out.
     */
    public List<BookSentence> bookSentences(Language language, String word) {
        URI url = UriComponentsBuilder.fromUriString(
                        (publishedUrl.isBlank() ? studioUrl : publishedUrl) + "/public/examples/")
                .queryParam("language", "{language}")
                .queryParam("word", "{word}")
                .encode()
                .buildAndExpand(processorCode(language), word)
                .toUri();
        JsonNode body;
        try {
            body = hurried.exchange(url, HttpMethod.GET, null, JsonNode.class).getBody();
        } catch (HttpClientErrorException.NotFound notServed) {
            log.debug("Studio returned 404 for book examples");
            return List.of();
        } catch (RestClientException unavailable) {
            log.warn(
                    "Studio book examples unavailable: {}",
                    unavailable.getClass().getSimpleName());
            return List.of();
        }
        if (body == null || !body.path("examples").isArray()) {
            log.warn("Studio returned a book examples response without a list");
            return List.of();
        }
        List<BookSentence> sentences = new ArrayList<>();
        for (JsonNode row : body.path("examples")) {
            String senseKey = row.path("senseKey").asString("");
            String editionSlug = row.path("editionSlug").asString("");
            String text = row.path("text").asString("");
            int chapter = row.path("chapterSequence").asInt(-1);
            int start = row.path("wordStart").asInt(-1);
            int end = row.path("wordEnd").asInt(-1);
            if (senseKey.isBlank()
                    || editionSlug.isBlank()
                    || chapter < 0
                    || start < 0
                    || end <= start
                    || end > text.codePointCount(0, text.length())) continue;
            sentences.add(new BookSentence(
                    senseKey,
                    editionSlug,
                    chapter,
                    text,
                    start,
                    end,
                    row.path("clear").asBoolean(false),
                    row.path("score").asDouble(0)));
        }
        return sentences;
    }

    /** The processor speaks lower-case ISO 639-1 codes. */
    static String processorCode(Language language) {
        return language.name().toLowerCase(java.util.Locale.ROOT);
    }

    /** One resource of a reader's own upload; Studio checks the owner again. */
    public <T> T privateImport(UUID importId, UUID ownerId, String resource, Class<T> shape) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/imports/{id}/" + resource)
                .queryParam("owner_id", ownerId)
                .buildAndExpand(importId)
                .toUriString();
        return restTemplate
                .exchange(url, HttpMethod.GET, new HttpEntity<>(internalHeaders()), shape)
                .getBody();
    }

    List<BookSummaries.Copy> summaryIndex() {
        if (library.isPresent()) {
            var request = new LibraryRead(LibraryRead.Operation.GUIDES, null, 0, 0, null, null);
            return List.of(Objects.requireNonNull(
                    library.get().read(request, BookSummaries.Copy[].class).getBody()));
        }
        // The full guide index can take longer than the three-second word-example budget.
        BookSummaries.Copy[] rows = restTemplate
                .exchange(
                        studioUrl + "/internal/book-summaries/",
                        HttpMethod.GET,
                        new HttpEntity<>(internalHeaders()),
                        BookSummaries.Copy[].class)
                .getBody();
        return rows == null ? List.of() : List.of(rows);
    }

    /** The original's guide, or with a language the guide of our translation into it. */
    Optional<BookSummaries.Copy> summary(String workSlug, String language) {
        try {
            if (library.isPresent()) {
                var request = new LibraryRead(LibraryRead.Operation.GUIDE, workSlug, 0, 0, null, language);
                return Optional.ofNullable(
                        library.get().read(request, BookSummaries.Copy.class).getBody());
            }
            var url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/book-summaries/{slug}/");
            if (language != null) url.queryParam("language", language);
            return Optional.ofNullable(restTemplate
                    .exchange(
                            url.buildAndExpand(workSlug).toUri(),
                            HttpMethod.GET,
                            new HttpEntity<>(internalHeaders()),
                            BookSummaries.Copy.class)
                    .getBody());
        } catch (HttpClientErrorException.NotFound missing) {
            return Optional.empty();
        } catch (RestClientException failure) {
            throw new ApiIntegrationException("Studio summary unavailable", failure);
        }
    }

    /** The processor's AI run ledger summed per purpose and model; the processor prices its own runs. */
    public List<BooksSpendLine> aiSpend(Instant since, Instant until) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/ai-spend/")
                .queryParam("since", since.toString())
                .queryParam("until", until.toString())
                .toUriString();
        JsonNode body;
        try {
            body = restTemplate
                    .exchange(url, HttpMethod.GET, new HttpEntity<>(internalHeaders()), JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (body == null) {
            throw new ApiIntegrationException("studio answered the spend request with nothing");
        }
        List<BooksSpendLine> lines = new ArrayList<>();
        body.path("lines")
                .forEach(line -> lines.add(new BooksSpendLine(
                        line.path("purpose").asString(""),
                        line.path("model").asString(""),
                        line.path("runs").asLong(0),
                        line.path("input_tokens").asLong(0),
                        line.path("cached_input_tokens").asLong(0),
                        line.path("output_tokens").asLong(0),
                        line.path("reasoning_tokens").asLong(0),
                        new BigDecimal(line.path("estimated_cost_usd").asString("0")))));
        return lines;
    }

    /** Forgets the processor's copy of a private import. A copy it no longer has is already as deleted as it gets. */
    public void deletePrivateImport(UUID importId, UUID ownerId) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/imports/{id}/")
                .queryParam("owner_id", ownerId)
                .buildAndExpand(importId)
                .toUriString();
        try {
            restTemplate.exchange(url, HttpMethod.DELETE, new HttpEntity<>(internalHeaders()), Void.class);
        } catch (HttpClientErrorException.NotFound alreadyGone) {
            // nothing to do
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
    }

    /** The cover image the owner's upload carries; empty when the processor finds none in the file. */
    public Optional<StoredFile> privateImportCover(UUID importId, UUID ownerId) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/imports/{id}/cover/")
                .queryParam("owner_id", ownerId)
                .buildAndExpand(importId)
                .toUriString();
        try {
            ResponseEntity<byte[]> response =
                    restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(internalHeaders()), byte[].class);
            MediaType type = response.getHeaders().getContentType();
            return response.getBody() == null || type == null
                    ? Optional.empty()
                    : Optional.of(new StoredFile(response.getBody(), "cover", type.toString()));
        } catch (HttpClientErrorException.NotFound missing) {
            return Optional.empty();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
    }

    /** The owner's upload, streamed through for a reviewer; the processor keeps the only copy. */
    public StoredFile downloadPrivateImportSource(UUID importId, UUID ownerId) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/imports/{id}/source/")
                .queryParam("owner_id", ownerId)
                .buildAndExpand(importId)
                .toUriString();
        ResponseEntity<byte[]> response;
        try {
            response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(internalHeaders()), byte[].class);
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        String filename = response.getHeaders().getContentDisposition().getFilename();
        MediaType type = response.getHeaders().getContentType();
        return new StoredFile(
                response.getBody() == null ? new byte[0] : response.getBody(),
                filename == null || filename.isBlank() ? "book" : filename,
                type == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : type.toString());
    }

    /** What a translation would cost before it is approved; the processor prices its own models. */
    public ProcessorTranslationEstimate estimateTranslation(
            String editionSlug, Language language, String tier, String mode) {
        String url = UriComponentsBuilder.fromUriString(studioUrl + "/internal/translations/estimate/")
                .queryParam("edition_slug", editionSlug)
                .queryParam("target_language", processorCode(language))
                .queryParam("tier", tier)
                .queryParam("mode", mode)
                .toUriString();
        JsonNode body = getJson(url, "estimate");
        return new ProcessorTranslationEstimate(
                uuid(body.path("edition_id")),
                body.path("edition_slug").asString(""),
                body.path("chapters").asInt(0),
                body.path("blocks").asInt(0),
                new BigDecimal(body.path("estimated_cost_usd").asString("0")));
    }

    /** Posts one translation job. Idempotent on {@code jobId}: the processor returns the edition it already made. */
    public ProcessorTranslationStatus startTranslation(
            UUID jobId, String editionSlug, Language language, String tier, String mode) {
        refuseIfReadOnly(booksAreOnlyRead());
        return postTranslation(jobId, editionSlug, language, tier, mode);
    }

    /**
     * The job a reader's payment starts. It is the one thing an environment that only reads books may ask the
     * processor to make: there only an operator can pay, to try the purchase with test money, and a translation's
     * publication is announced to every backend, so the edition does arrive where it was paid for.
     */
    public ProcessorTranslationStatus startPaidTranslation(
            UUID jobId, String editionSlug, Language language, String tier, String mode) {
        return postTranslation(jobId, editionSlug, language, tier, mode);
    }

    private ProcessorTranslationStatus postTranslation(
            UUID jobId, String editionSlug, Language language, String tier, String mode) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("job_id", jobId.toString());
        body.put("edition_slug", editionSlug);
        body.put("target_language", processorCode(language));
        body.put("tier", tier);
        body.put("mode", mode);
        body.put("register", "contemporary neutral");
        body.put("auto_publish", true);
        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        JsonNode response;
        try {
            response = restTemplate
                    .exchange(
                            studioUrl + "/internal/translations/",
                            HttpMethod.POST,
                            new HttpEntity<>(body, headers),
                            JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (response == null) {
            throw new ApiIntegrationException("studio answered the translation request with nothing");
        }
        return translationStatus(response);
    }

    public ProcessorTranslationStatus translationStatus(UUID editionId) {
        return translationStatus(getJson(studioUrl + "/internal/translations/" + editionId + "/", "translation"));
    }

    /** Best effort on the processor's side too: a batch already running may not stop, but nothing new starts. */
    public ProcessorTranslationStatus cancelTranslation(UUID editionId) {
        // the processor finds the job by its edition alone, whoever asks
        refuseIfReadOnly(booksAreOnlyRead());
        JsonNode response;
        try {
            response = restTemplate
                    .exchange(
                            studioUrl + "/internal/translations/" + editionId + "/cancel/",
                            HttpMethod.POST,
                            new HttpEntity<>(internalHeaders()),
                            JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (response == null) {
            throw new ApiIntegrationException("studio answered the cancellation with nothing");
        }
        return translationStatus(response);
    }

    /** Posts one library ingest seeded from a private import. Idempotent on {@code suggestionId}. */
    public ProcessorIngestStatus startLibraryIngest(
            UUID suggestionId,
            UUID importId,
            UUID ownerId,
            String title,
            String author,
            String description,
            Language language,
            Integer publicationYear) {
        refuseIfReadOnly(booksAreOnlyRead());
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("suggestion_id", suggestionId.toString());
        body.put("import_id", importId.toString());
        body.put("owner_id", ownerId.toString());
        body.put("title", title);
        body.put("author", author);
        body.put("description", description == null ? "" : description);
        body.put("language", processorCode(language));
        body.put("publication_year", publicationYear);
        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        JsonNode response;
        try {
            response = restTemplate
                    .exchange(
                            studioUrl + "/internal/library-ingests/",
                            HttpMethod.POST,
                            new HttpEntity<>(body, headers),
                            JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (response == null) {
            throw new ApiIntegrationException("studio answered the ingest request with nothing");
        }
        return ingestStatus(response);
    }

    /**
     * Asks the processor to fetch a free text from an approved source (Gutenberg, Wikisource's export) and ingest it
     * as a public source edition. Idempotent on {@code externalId}.
     */
    public ProcessorIngestStatus startSourceIngest(
            UUID externalId,
            String downloadUrl,
            String sourceKind,
            String sourcePageUrl,
            String title,
            String author,
            Language language,
            Integer publicationYear) {
        return startSourceIngest(
                externalId,
                new SourceText(downloadUrl, sourceKind, sourcePageUrl),
                title,
                author,
                language,
                publicationYear,
                false,
                List.of());
    }

    /** One free text as the processor is told of it: the file, the library's kind in its spelling, the human page. */
    public record SourceText(String downloadUrl, String sourceKind, String sourcePageUrl) {
        Map<String, Object> body() {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("download_url", downloadUrl);
            body.put("source_kind", sourceKind);
            body.put("source_page_url", sourcePageUrl);
            return body;
        }
    }

    /**
     * The same request with a reader waiting ({@code live}): the processor fetches and splits the text on its live
     * queue, does not wait for a library that is down, and shelves the book as it arrives. {@code fallbacks} are
     * other free texts of the same book, tried in order when {@code source} cannot be had.
     */
    public ProcessorIngestStatus startSourceIngest(
            UUID externalId,
            SourceText source,
            String title,
            String author,
            Language language,
            Integer publicationYear,
            boolean live,
            List<SourceText> fallbacks) {
        refuseIfReadOnly(booksAreOnlyRead());
        String downloadUrl = source.downloadUrl();
        String sourceKind = source.sourceKind();
        String sourcePageUrl = source.sourcePageUrl();
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("external_id", externalId.toString());
        body.put("download_url", downloadUrl);
        body.put("source_kind", sourceKind);
        body.put("source_page_url", sourcePageUrl);
        body.put("title", title);
        body.put("author", author == null ? "" : author);
        body.put("language", processorCode(language));
        body.put("publication_year", publicationYear);
        if (live) {
            body.put("live", true);
        }
        if (!fallbacks.isEmpty()) {
            body.put("fallbacks", fallbacks.stream().map(SourceText::body).toList());
        }
        HttpHeaders headers = internalHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        JsonNode response;
        try {
            response = restTemplate
                    .exchange(
                            studioUrl + "/internal/source-ingests/",
                            HttpMethod.POST,
                            new HttpEntity<>(body, headers),
                            JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (response == null) {
            throw new ApiIntegrationException("studio answered the source ingest request with nothing");
        }
        return ingestStatus(response);
    }

    public ProcessorIngestStatus sourceIngestStatus(UUID editionId) {
        return ingestStatus(getJson(studioUrl + "/internal/source-ingests/" + editionId + "/", "source ingest"));
    }

    public ProcessorIngestStatus libraryIngestStatus(UUID editionId) {
        return ingestStatus(getJson(studioUrl + "/internal/library-ingests/" + editionId + "/", "ingest"));
    }

    /** Publications are read-only on both staging and local. Private imports still use the laptop’s own Studio. */
    public boolean booksAreOnlyRead() {
        return readOnly || library.isPresent();
    }

    private static void refuseIfReadOnly(boolean forbidden) {
        if (forbidden) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This environment reads production's library. Books are imported and made in production.");
        }
    }

    private JsonNode getJson(String url, String what) {
        JsonNode body;
        try {
            body = restTemplate
                    .exchange(url, HttpMethod.GET, new HttpEntity<>(internalHeaders()), JsonNode.class)
                    .getBody();
        } catch (RestClientException exception) {
            throw new ApiIntegrationException("studio request failed", exception);
        }
        if (body == null) {
            throw new ApiIntegrationException("studio answered the " + what + " request with nothing");
        }
        return body;
    }

    private static ProcessorTranslationStatus translationStatus(JsonNode body) {
        JsonNode progress = body.path("progress");
        return new ProcessorTranslationStatus(
                uuid(body.path("edition_id")),
                body.path("edition_slug").asString(""),
                body.path("status").asString(""),
                body.path("phase").asString(""),
                progress.isObject() ? progress.path("completed").asInt(0) : null,
                progress.isObject() ? progress.path("total").asInt(0) : null,
                new BigDecimal(body.path("estimated_cost_usd").asString("0")),
                body.path("error").asString(""),
                instant(body.path("started_at")),
                instant(body.path("published_at")),
                uuid(body.path("published_book_id")));
    }

    private static ProcessorIngestStatus ingestStatus(JsonNode body) {
        return ProcessorIngestStatus.from(body);
    }

    private static UUID uuid(JsonNode node) {
        String text = node.asString("");
        return text.isBlank() ? null : UUID.fromString(text);
    }

    private static Instant instant(JsonNode node) {
        String text = node.asString("");
        return text.isBlank() ? null : OffsetDateTime.parse(text).toInstant();
    }

    private HttpHeaders internalHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Almonium-Studio-Secret", sharedSecret);
        return headers;
    }

    private static final class NamedByteArrayResource extends ByteArrayResource {
        private final String filename;

        private NamedByteArrayResource(byte[] bytes, String filename) {
            super(bytes);
            this.filename = filename == null ? "book.epub" : filename;
        }

        @Override
        public String getFilename() {
            return filename;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) return true;
            if (!(object instanceof NamedByteArrayResource other)) return false;
            return super.equals(object) && Objects.equals(filename, other.filename);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), filename);
        }
    }
}
