package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.library.LibraryReader;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

class StudioClientTest {

    @Test
    void passiveWordLookupSendsTheLengthOfItsUtf8Body() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/internal/resolve/cached/", exchange -> {
            try (exchange) {
                byte[] body = exchange.getRequestBody().readAllBytes();
                boolean readable = Integer.toString(body.length)
                                .equals(exchange.getRequestHeaders().getFirst("Content-Length"))
                        && new String(body, StandardCharsets.UTF_8).contains("turned");
                byte[] reply = "{}".getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
                exchange.sendResponseHeaders(readable ? 200 : 400, reply.length);
                exchange.getResponseBody().write(reply);
            }
        });
        server.start();
        try {
            var client = new StudioClient(new RestTemplate(), java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort());
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");
            assertThat(client.peekWord(Language.EN, "🙂 She turned the job down", "down", 21)
                            .getStatusCode()
                            .value())
                    .isEqualTo(200);
        } finally {
            server.stop(0);
        }
    }

    @Test
    void retriesOneSlowReadOfTheSavedWord() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var attempts = new java.util.concurrent.atomic.AtomicInteger();
        server.createContext("/internal/resolve/cached/", exchange -> {
            try (exchange) {
                exchange.getRequestBody().readAllBytes();
                if (attempts.incrementAndGet() == 1) Thread.sleep(1100);
                byte[] reply = "{}".getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
                exchange.sendResponseHeaders(200, reply.length);
                exchange.getResponseBody().write(reply);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        });
        server.start();
        try {
            var client = new StudioClient(new RestTemplate(), java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort());
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");
            assertThat(client.peekWord(Language.EN, "A bank", "bank", 2)
                            .getStatusCode()
                            .value())
                    .isEqualTo(200);
            assertThat(attempts.get()).isEqualTo(2);
        } finally {
            server.stop(0);
        }
    }

    @Test
    void passiveWordLookupStopsWaitingForASlowCache() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/internal/resolve/cached/", exchange -> {
            try (exchange) {
                exchange.getRequestBody().readAllBytes();
                Thread.sleep(3000);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        });
        server.start();
        try {
            StudioClient client = new StudioClient(new RestTemplate(), java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort());
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");
            assertThatThrownBy(() -> client.peekWord(Language.EN, "A bank", "bank", 2))
                    .isInstanceOf(ApiIntegrationException.class)
                    .hasRootCauseInstanceOf(java.net.SocketTimeoutException.class);
        } finally {
            server.stop(0);
        }
    }

    @Test
    void localPublicationRequestsCannotReachEitherStudioOrTheReadApi() {
        var http = mock(RestTemplate.class);
        var reader = mock(LibraryReader.class);
        var local = new StudioClient(http, java.util.Optional.of(reader));
        assertThat(local.booksAreOnlyRead()).isTrue();
        assertThatThrownBy(() ->
                        local.startTranslation(java.util.UUID.randomUUID(), "emma", Language.DE, "standard", "full"))
                .isInstanceOf(org.springframework.web.server.ResponseStatusException.class)
                .hasMessageContaining("409");
        verifyNoInteractions(reader);
        org.mockito.Mockito.verify(http).getMessageConverters();
        org.mockito.Mockito.verifyNoMoreInteractions(http);
    }

    @Test
    void summaryIndexAndApprovedCopyUseTheInternalStudioContract() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        String index = """
                {"workSlug":"story","editionSlug":"story-en","sourceHash":"abc","chapterCount":1,"language":"en"}
                """.strip();
        String detail = """
                {"workSlug":"story","editionSlug":"story-en","sourceHash":"abc","chapterCount":1,"language":"en",
                 "nutshell":"Plot","quick":"Quick","detailed":"Detailed","ending":"Ending","themes":[],
                 "characters":[{"label":"Someone","explanation":"Visitor"}],
                 "chapters":[{"sequence":0,"heading":"Opening","recap":"Arrival"}]}
                """;
        server.createContext("/internal/book-summaries/", exchange -> {
            boolean authorized =
                    "test-secret".equals(exchange.getRequestHeaders().getFirst("X-Almonium-Studio-Secret"));
            String path = exchange.getRequestURI().getPath();
            boolean french = "language=fr".equals(exchange.getRequestURI().getQuery());
            String body = !path.endsWith("/story/")
                    ? "[" + index.replace("}", ",\"translations\":[" + index.replace("\"en\"", "\"fr\"") + "]}") + "]"
                    : french ? detail.replace("\"en\"", "\"fr\"") : detail;
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
            exchange.sendResponseHeaders(!authorized ? 403 : path.endsWith("/missing/") ? 404 : 200, bytes.length);
            try (var out = exchange.getResponseBody()) {
                out.write(bytes);
            }
        });
        server.start();
        try {
            var http = new com.almonium.config.RestTemplateConfig().restTemplate(new RestTemplateBuilder());
            var guideRequests = new java.util.ArrayList<String>();
            http.getInterceptors().add((request, body, execution) -> {
                guideRequests.add(request.getURI().getPath());
                return execution.execute(request, body);
            });
            StudioClient client = new StudioClient(http, java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort());
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");
            assertThat(client.summaryIndex().getFirst().editionSlug()).isEqualTo("story-en");
            assertThat(client.summaryIndex()
                            .getFirst()
                            .translations()
                            .getFirst()
                            .language())
                    .isEqualTo("fr");
            assertThat(client.summary("story", "fr").orElseThrow().language()).isEqualTo("fr");
            var page = client.summary("story", null).orElseThrow();
            assertThat(page.language()).isEqualTo("en");
            assertThat(page.characters().getFirst().label()).isEqualTo("Someone");
            assertThat(page.chapters().getFirst().sequence()).isZero();
            assertThat(client.summary("missing", null)).isEmpty();
            // Both calls need the normal timeout budget, even when word examples are time-limited.
            assertThat(guideRequests).contains("/internal/book-summaries/", "/internal/book-summaries/story/");
        } finally {
            server.stop(0);
        }
    }

    @Test
    void sendsMultipartImportsWithContentLength() throws Exception {
        AtomicReference<HttpHeaders> requestHeaders = new AtomicReference<>();
        AtomicReference<byte[]> requestBody = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/internal/imports/", exchange -> {
            HttpHeaders headers = new HttpHeaders();
            headers.putAll(exchange.getRequestHeaders());
            requestHeaders.set(headers);
            requestBody.set(exchange.getRequestBody().readAllBytes());
            byte[] response = "{}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
            exchange.sendResponseHeaders(202, response.length);
            try (var output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();

        try {
            RestTemplate restTemplate =
                    new com.almonium.config.RestTemplateConfig().restTemplate(new RestTemplateBuilder());
            StudioClient client = new StudioClient(restTemplate, java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1");
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");

            client.createPrivateImport(
                    java.util.UUID.randomUUID(),
                    java.util.UUID.randomUUID(),
                    "private-reader",
                    new MockMultipartFile("file", "book.xml", "text/xml", "<TEI/>".getBytes(StandardCharsets.UTF_8)),
                    "Title",
                    "Author",
                    "Description",
                    Language.EN,
                    1999);
        } finally {
            server.stop(0);
        }

        assertThat(requestHeaders.get().getContentLength()).isGreaterThan(0);
        assertThat(requestHeaders.get().getFirst(HttpHeaders.TRANSFER_ENCODING)).isNull();
        assertThat(new String(requestBody.get(), StandardCharsets.UTF_8))
                .contains("name=\"source_file\"", "filename=\"book.xml\"", "<TEI/>");
    }

    @Test
    void sendsConfirmedMetadataAsJsonPut() throws Exception {
        AtomicReference<String> requestMethod = new AtomicReference<>();
        AtomicReference<String> requestUri = new AtomicReference<>();
        AtomicReference<byte[]> requestBody = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/internal/imports/", exchange -> {
            requestMethod.set(exchange.getRequestMethod());
            requestUri.set(exchange.getRequestURI().toString());
            requestBody.set(exchange.getRequestBody().readAllBytes());
            byte[] response = "{}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
            exchange.sendResponseHeaders(200, response.length);
            try (var output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();
        java.util.UUID importId = java.util.UUID.randomUUID();
        java.util.UUID ownerId = java.util.UUID.randomUUID();

        try {
            RestTemplate restTemplate =
                    new com.almonium.config.RestTemplateConfig().restTemplate(new RestTemplateBuilder());
            StudioClient client = new StudioClient(restTemplate, java.util.Optional.empty());
            ReflectionTestUtils.setField(
                    client,
                    "studioUrl",
                    "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1");
            ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");

            client.updatePrivateImportMetadata(importId, ownerId, "Title", "Author", null, Language.DE, null);
        } finally {
            server.stop(0);
        }

        assertThat(requestMethod.get()).isEqualTo("PUT");
        assertThat(requestUri.get())
                .isEqualTo("/api/v1/internal/imports/" + importId + "/metadata/?owner_id=" + ownerId);
        assertThat(new String(requestBody.get(), StandardCharsets.UTF_8))
                .contains(
                        "\"title\":\"Title\"",
                        "\"language\":\"de\"",
                        "\"description\":\"\"",
                        "\"publication_year\":null");
    }

    @Test
    void wrapsProcessorHttpFailuresAsApiIntegrationException() {
        RestTemplate restTemplate = new RestTemplate();
        StudioClient client = new StudioClient(restTemplate, java.util.Optional.empty());
        ReflectionTestUtils.setField(client, "studioUrl", "http://127.0.0.1:1/api/v1");
        ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");

        assertThatThrownBy(() -> client.createPrivateImport(
                        java.util.UUID.randomUUID(),
                        java.util.UUID.randomUUID(),
                        "private-reader",
                        new MockMultipartFile(
                                "file", "book.xml", "text/xml", "<TEI/>".getBytes(StandardCharsets.UTF_8)),
                        "Title",
                        "Author",
                        "Description",
                        Language.EN,
                        1999))
                .isInstanceOf(ApiIntegrationException.class)
                .hasMessage("studio request failed");
    }

    @Test
    void readsAnEstimateAndPostsATranslationJobInTheProcessorsShape() throws Exception {
        AtomicReference<String> estimateUri = new AtomicReference<>();
        AtomicReference<byte[]> jobBody = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/internal/translations/estimate/", exchange -> {
            estimateUri.set(exchange.getRequestURI().toString());
            respond(exchange, 200, """
                {"edition_id": "6f1d7d6a-1c2e-4b1e-9f3a-2f6d1c0a9b11", "edition_slug": "effi-briest-de-original",
                 "target_language": "uk", "tier": "quality", "mode": "batch", "chapters": 36, "blocks": 1420,
                 "source_chars": 612340, "estimated_input_tokens": 190000, "estimated_output_tokens": 210000,
                 "estimated_cost_usd": "1.800000"}
                """);
        });
        server.createContext("/api/v1/internal/translations/", exchange -> {
            jobBody.set(exchange.getRequestBody().readAllBytes());
            respond(exchange, 202, """
                {"edition_id": "0d2c2f2e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "edition_slug": "effi-briest-uk-parallel",
                 "source_edition_slug": "effi-briest-de-original", "target_language": "uk", "status": "processing",
                 "phase": "translating", "progress": {"completed": 9, "total": 24}, "estimated_cost_usd": "0.412000",
                 "error": "", "started_at": "2026-09-13T12:04:00.123456+00:00", "published_at": null,
                 "published_book_id": null}
                """);
        });
        server.start();

        try {
            StudioClient client = client(server);

            var estimate = client.estimateTranslation("effi-briest-de-original", Language.UK, "quality", "batch");
            var status = client.startTranslation(
                    java.util.UUID.fromString("11111111-2222-3333-4444-555555555555"),
                    "effi-briest-de-original",
                    Language.UK,
                    "quality",
                    "batch");

            assertThat(estimateUri.get())
                    .isEqualTo("/api/v1/internal/translations/estimate/"
                            + "?edition_slug=effi-briest-de-original&target_language=uk&tier=quality&mode=batch");
            assertThat(estimate.chapters()).isEqualTo(36);
            assertThat(estimate.estimatedCostUsd()).isEqualByComparingTo("1.8");
            assertThat(new String(jobBody.get(), StandardCharsets.UTF_8))
                    .contains(
                            "\"job_id\":\"11111111-2222-3333-4444-555555555555\"",
                            "\"target_language\":\"uk\"",
                            "\"auto_publish\":true",
                            "\"register\":\"contemporary neutral\"");
            assertThat(status.phase()).isEqualTo("translating");
            assertThat(status.progressCompleted()).isEqualTo(9);
            assertThat(status.progressTotal()).isEqualTo(24);
            assertThat(status.editionSlug()).isEqualTo("effi-briest-uk-parallel");
            assertThat(status.startedAt()).isEqualTo(java.time.Instant.parse("2026-09-13T12:04:00.123456Z"));
            assertThat(status.publishedBookId()).isNull();
        } finally {
            server.stop(0);
        }
    }

    @Test
    void postsALibraryIngestAndToleratesAnAlreadyForgottenImport() throws Exception {
        AtomicReference<byte[]> ingestBody = new AtomicReference<>();
        AtomicReference<String> deleteMethod = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/internal/library-ingests/", exchange -> {
            ingestBody.set(exchange.getRequestBody().readAllBytes());
            respond(exchange, 202, """
                {"edition_id": "0d2c2f2e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "slug": "pending-abc", "status": "queued",
                 "phase": "ingesting", "progress": 5, "error": "", "published_at": null, "published_book_id": null}
                """);
        });
        server.createContext("/api/v1/internal/imports/", exchange -> {
            deleteMethod.set(exchange.getRequestMethod());
            respond(exchange, 404, "{\"detail\": \"Private import not found.\"}");
        });
        server.start();
        java.util.UUID importId = java.util.UUID.randomUUID();
        java.util.UUID ownerId = java.util.UUID.randomUUID();

        try {
            StudioClient client = client(server);

            var status = client.startLibraryIngest(
                    java.util.UUID.randomUUID(),
                    importId,
                    ownerId,
                    "Der Schimmelreiter",
                    "Theodor Storm",
                    null,
                    Language.DE,
                    1888);
            client.deletePrivateImport(importId, ownerId);

            assertThat(new String(ingestBody.get(), StandardCharsets.UTF_8))
                    .contains(
                            "\"import_id\":\"" + importId + "\"",
                            "\"language\":\"de\"",
                            "\"publication_year\":1888",
                            "\"description\":\"\"");
            assertThat(status.phase()).isEqualTo("ingesting");
            assertThat(status.progress()).isEqualTo(5);
            assertThat(deleteMethod.get()).isEqualTo("DELETE");
        } finally {
            server.stop(0);
        }
    }

    @Test
    void besideAnotherEnvironmentsProcessorItOrdersNothingAndStillReadsAndForgets() throws Exception {
        java.util.List<String> asked = new java.util.concurrent.CopyOnWriteArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/", exchange -> {
            asked.add(
                    exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            respond(exchange, 200, "{\"estimated_cost_usd\":\"1.50\"}");
        });
        server.start();

        try {
            StudioClient client = client(server);
            ReflectionTestUtils.setField(client, "readOnly", true);
            java.util.UUID id = java.util.UUID.randomUUID();
            java.util.UUID owner = java.util.UUID.randomUUID();
            var file = new MockMultipartFile("file", "book.xml", "text/xml", "<TEI/>".getBytes(StandardCharsets.UTF_8));

            java.util.List<org.assertj.core.api.ThrowableAssert.ThrowingCallable> orders = java.util.List.of(
                    () -> client.createPrivateImport(id, owner, "reader", file, "T", "A", "", Language.EN, 1999),
                    () -> client.updatePrivateImportMetadata(id, owner, "T", "A", "", Language.EN, 1999),
                    () -> client.startTranslation(id, "emma", Language.DE, "standard", "full"),
                    () -> client.cancelTranslation(id),
                    () -> client.startLibraryIngest(id, id, owner, "T", "A", "", Language.EN, 1999),
                    () -> client.startSourceIngest(
                            id,
                            "https://example.org/emma.txt",
                            "gutenberg",
                            "https://example.org/emma",
                            "T",
                            "A",
                            Language.EN,
                            1815));
            for (var order : orders) {
                assertThatThrownBy(order)
                        .isInstanceOfSatisfying(
                                org.springframework.web.server.ResponseStatusException.class,
                                refusal -> assertThat(refusal.getStatusCode().value())
                                        .isEqualTo(409));
            }
            assertThat(asked).isEmpty();

            assertThat(client.estimateTranslation("emma", Language.DE, "standard", "full")
                            .estimatedCostUsd())
                    .isEqualByComparingTo("1.50");
            client.deletePrivateImport(id, owner);
            // the one order that goes through: a translation a payment stands behind
            client.startPaidTranslation(id, "emma", Language.DE, "standard", "full");
            assertThat(asked)
                    .containsExactly(
                            "GET /api/v1/internal/translations/estimate/",
                            "DELETE /api/v1/internal/imports/" + id + "/",
                            "POST /api/v1/internal/translations/");
        } finally {
            server.stop(0);
        }
    }

    @Test
    void readsBookSentencesFromThePublicRouteAndLeavesOutRowsItCannotUse() throws Exception {
        AtomicReference<String> asked = new AtomicReference<>();
        AtomicReference<HttpHeaders> requestHeaders = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/public/examples/", exchange -> {
            asked.set(exchange.getRequestURI().getRawPath() + "?"
                    + exchange.getRequestURI().getRawQuery());
            HttpHeaders headers = new HttpHeaders();
            headers.putAll(exchange.getRequestHeaders());
            requestHeaders.set(headers);
            respond(exchange, 200, """
                {"language": "de", "word": "Maß & Ziel", "examples": [
                  {"senseKey": "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "editionSlug": "effi-briest-de-original",
                   "chapterSequence": 3, "blockId": "b-000123", "text": "Sie kannte weder Maß & Ziel 😀 noch Ruhe.",
                   "wordStart": 17, "wordEnd": 27, "clear": true, "score": 0.97},
                  {"senseKey": "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "editionSlug": "effi-briest-de-original",
                   "chapterSequence": 4, "text": "😀 Ziel", "wordStart": 2, "wordEnd": 6},
                  {"senseKey": "", "editionSlug": "no-sense", "chapterSequence": 1, "text": "Maß",
                   "wordStart": 0, "wordEnd": 3, "clear": true, "score": 0.9},
                  {"senseKey": "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "chapterSequence": 1, "text": "Maß",
                   "wordStart": 0, "wordEnd": 3, "clear": true, "score": 0.9},
                  {"senseKey": "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "editionSlug": "past-the-end",
                   "chapterSequence": 1, "text": "😀 Maß", "wordStart": 2, "wordEnd": 6, "clear": true, "score": 0.9},
                  {"senseKey": "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", "editionSlug": "no-offsets",
                   "chapterSequence": 1, "text": "Maß", "clear": true, "score": 0.9},
                  "not a row"
                ]}
                """);
        });
        server.start();

        try {
            var sentences = client(server).bookSentences(Language.DE, "Maß & Ziel");

            // Encoded once: a word with a space, an ampersand or an umlaut arrives as one parameter.
            assertThat(asked.get()).isEqualTo("/api/v1/public/examples/?language=de&word=Ma%C3%9F%20%26%20Ziel");
            // A public route: the publisher's secret is not sent.
            assertThat(requestHeaders.get().getFirst("X-Almonium-Studio-Secret"))
                    .isNull();
            assertThat(sentences)
                    .containsExactly(
                            new StudioClient.BookSentence(
                                    "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f",
                                    "effi-briest-de-original",
                                    3,
                                    "Sie kannte weder Maß & Ziel 😀 noch Ruhe.",
                                    17,
                                    27,
                                    true,
                                    0.97),
                            // Offsets count code points, so the emoji is one; a row silent on clear and score
                            // is neither.
                            new StudioClient.BookSentence(
                                    "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f",
                                    "effi-briest-de-original",
                                    4,
                                    "😀 Ziel",
                                    2,
                                    6,
                                    false,
                                    0));
        } finally {
            server.stop(0);
        }
    }

    @Test
    void aStudioThatDoesNotServeBookSentencesIsAnEmptyListNotAnError() throws Exception {
        AtomicReference<Integer> status = new AtomicReference<>(404);
        AtomicReference<String> answer = new AtomicReference<>("{\"detail\": \"Not found.\"}");
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/v1/public/examples/", exchange -> respond(exchange, status.get(), answer.get()));
        server.start();

        try {
            StudioClient client = client(server);
            // Until Studio releases the route it answers 404.
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            status.set(400);
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            status.set(503);
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            status.set(200);
            answer.set("{\"examples\": [");
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            answer.set("{\"language\": \"en\", \"word\": \"bank\"}");
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            answer.set("[]");
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            answer.set("{\"examples\": []}");
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
        } finally {
            server.stop(0);
        }
        // Nobody listening at all.
        assertThat(client(server).bookSentences(Language.EN, "bank")).isEmpty();
    }

    @Test
    void doesNotWaitLongForBookSentences() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        java.util.concurrent.CountDownLatch released = new java.util.concurrent.CountDownLatch(1);
        server.createContext("/api/v1/public/examples/", exchange -> {
            try {
                released.await(20, java.util.concurrent.TimeUnit.SECONDS);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
            respond(exchange, 200, "{\"examples\": []}");
        });
        server.setExecutor(java.util.concurrent.Executors.newSingleThreadExecutor());
        server.start();

        try {
            StudioClient client = client(server);
            long started = System.nanoTime();
            assertThat(client.bookSentences(Language.EN, "bank")).isEmpty();
            // Three seconds, where every other Studio call waits fifteen.
            assertThat(java.time.Duration.ofNanos(System.nanoTime() - started))
                    .isBetween(java.time.Duration.ofSeconds(2), java.time.Duration.ofSeconds(6));
        } finally {
            released.countDown();
            server.stop(0);
        }
    }

    private static StudioClient client(HttpServer server) {
        RestTemplate restTemplate =
                new com.almonium.config.RestTemplateConfig().restTemplate(new RestTemplateBuilder());
        StudioClient client = new StudioClient(restTemplate, java.util.Optional.empty());
        ReflectionTestUtils.setField(
                client, "studioUrl", "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1");
        ReflectionTestUtils.setField(client, "sharedSecret", "test-secret");
        return client;
    }

    private static void respond(com.sun.net.httpserver.HttpExchange exchange, int status, String json)
            throws java.io.IOException {
        byte[] response = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
        exchange.sendResponseHeaders(status, response.length);
        try (var output = exchange.getResponseBody()) {
            output.write(response);
        }
    }
}
