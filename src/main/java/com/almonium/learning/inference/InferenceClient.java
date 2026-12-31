package com.almonium.learning.inference;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.aspect.SkipLogging;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/** Live, structured requests to Studio. Only Studio knows which provider and account can answer. */
@Component
@SkipLogging
public class InferenceClient {
    private static final Duration WAIT = Duration.ofSeconds(29);
    private final RestTemplate http;
    private final ObjectMapper json;
    private final String endpoint;
    private final String secret;

    public InferenceClient(
            RestTemplate http,
            ObjectMapper json,
            @Value("${app.books.studio-url}") String url,
            @Value("${app.books.publisher-secret}") String secret) {
        this.http = http;
        this.json = json;
        this.endpoint = url + "/internal/ai-requests/";
        this.secret = secret;
    }

    public record Turn(String role, String content) {}

    public record Completion(String content, String model, int promptTokens, int completionTokens) {}

    public enum Job {
        DAILY_READ(
                "fast",
                "low",
                object(Map.of("title", string(), "interest", nullable(string()), "paragraphs", array(string())))),
        FLUENCY_PROMPTS(
                "fast",
                "low",
                object(Map.of("exercises", array(object(Map.of("source", string(), "example", string())))))),
        FLUENCY_FEEDBACK(
                "fast",
                "low",
                object(Map.of(
                        "natural",
                        string(),
                        "note",
                        string(),
                        "fixes",
                        array(object(Map.of(
                                "kind",
                                string(),
                                "before",
                                string(),
                                "after",
                                string(),
                                "why",
                                string(),
                                "practice",
                                nullable(string()),
                                "pattern",
                                nullable(string())))),
                        "applied",
                        Map.of("type", "boolean"),
                        "casual",
                        tone(),
                        "formal",
                        tone(),
                        "variety",
                        nullable(object(Map.of("clue", string(), "why", string())))))),
        SENSE_COMPARISON("balanced", "low", object(Map.of("summary", string()))),
        ALMO_CHAT(
                "fast",
                "low",
                object(Map.of(
                        "intent",
                        Map.of("type", "string", "enum", List.of("conversation", "practice", "redirect")),
                        "reply",
                        string(),
                        "translation",
                        string(),
                        "mistake",
                        nullable(object(Map.of(
                                "before",
                                string(),
                                "after",
                                string(),
                                "pattern",
                                string(),
                                "kind",
                                string(),
                                "practice",
                                string()))),
                        "memory_suggestion",
                        nullable(string()),
                        "memory_scope",
                        nullable(Map.of("type", "string", "enum", List.of("personal", "language"))),
                        "reply_words",
                        words(),
                        "learner_words",
                        words(),
                        "contrast",
                        nullable(array(string())),
                        "confusion",
                        nullable(object(Map.of("misused", string(), "intended", string(), "surface", string()))))));

        final String tier;
        final String effort;
        final Map<String, Object> schema;

        Job(String tier, String effort, Map<String, Object> schema) {
            this.tier = tier;
            this.effort = effort;
            this.schema = schema;
        }

        private static Map<String, Object> object(Map<String, Object> fields) {
            return Map.of(
                    "type",
                    "object",
                    "properties",
                    fields,
                    "required",
                    fields.keySet().stream().sorted().toList(),
                    "additionalProperties",
                    false);
        }

        private static Map<String, Object> string() {
            return Map.of("type", "string");
        }

        private static Map<String, Object> array(Map<String, Object> item) {
            return Map.of("type", "array", "items", item);
        }

        private static Map<String, Object> tone() {
            return object(Map.of("text", string(), "why", string()));
        }

        private static Map<String, Object> words() {
            return array(object(Map.of("entry", string(), "surface", string())));
        }

        private static Map<String, Object> nullable(Map<String, Object> item) {
            return Map.of("anyOf", List.of(item, Map.of("type", "null")));
        }
    }

    public Completion complete(Job job, String salt, String system, List<Turn> history) {
        return complete(job, salt, system, history, draft -> {});
    }

    public Completion complete(Job job, String salt, String system, List<Turn> history, Consumer<JsonNode> onDraft) {
        JsonNode lastDraft = null;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Almonium-Studio-Secret", secret);
        var request = Map.of(
                "purpose",
                job.name().toLowerCase(Locale.ROOT),
                "tier",
                job.tier,
                "effort",
                job.effort,
                "salt",
                UUID.nameUUIDFromBytes(salt.getBytes(StandardCharsets.UTF_8)).toString(),
                "instructions",
                LearnerGuardrails.BOUNDARY + system,
                "input",
                json.writeValueAsString(history),
                "schema",
                job.schema);
        long start = System.nanoTime();
        try {
            var queued = http.postForObject(endpoint, new HttpEntity<>(request, headers), JsonNode.class);
            if (queued == null) throw unavailable();
            UUID id = UUID.fromString(queued.path("id").asString(""));
            while (System.nanoTime() - start < WAIT.toNanos()) {
                // Catch the first preview promptly without polling faster for an entire slow turn.
                boolean firstPreview = (job == Job.FLUENCY_FEEDBACK || job == Job.ALMO_CHAT)
                        && lastDraft == null
                        && System.nanoTime() - start < Duration.ofSeconds(3).toNanos();
                Thread.sleep(firstPreview ? 120 : 350);
                var answer = http.exchange(
                                endpoint + id + "/", HttpMethod.GET, new HttpEntity<>(headers), JsonNode.class)
                        .getBody();
                if (answer == null) throw unavailable();
                String status = answer.path("status").asString("");
                if ("queued".equals(status)) {
                    var draft = answer.path("draft");
                    if (draft.isObject() && !draft.equals(lastDraft)) {
                        onDraft.accept(draft);
                        lastDraft = draft;
                    }
                    continue;
                }
                if (!"completed".equals(status)
                        || !answer.path("text").isString()
                        || !answer.path("model").isString()) throw unavailable();
                return new Completion(
                        answer.path("text").asString(),
                        answer.path("model").asString(),
                        answer.at("/usage/input_tokens").asInt(0),
                        answer.at("/usage/output_tokens").asInt(0));
            }
            throw unavailable();
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw unavailable();
        } catch (RestClientException | IllegalArgumentException e) {
            throw new ApiIntegrationException("Studio inference request failed", e);
        }
    }

    private static ApiIntegrationException unavailable() {
        return new ApiIntegrationException("Studio could not provide a live answer");
    }
}
