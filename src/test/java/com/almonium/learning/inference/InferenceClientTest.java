package com.almonium.learning.inference;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.json.JsonMapper;

class InferenceClientTest {
    private static final String URL = "https://studio.example/api/v1/internal/ai-requests/";
    private static final String ID = "11111111-1111-1111-1111-111111111111";
    private final RestTemplate http = new RestTemplate();
    private final MockRestServiceServer server =
            MockRestServiceServer.bindTo(http).build();
    private final InferenceClient client =
            new InferenceClient(http, JsonMapper.builder().build(), "https://studio.example/api/v1", "internal");

    private InferenceClient.Completion ask() {
        return client.complete(
                InferenceClient.Job.DAILY_READ,
                "learner/day/1",
                "Write a story",
                List.of(new InferenceClient.Turn("user", "Books")));
    }

    private void submit() {
        server.expect(requestTo(URL))
                .andExpect(method(HttpMethod.POST))
                .andExpect(header("X-Almonium-Studio-Secret", "internal"))
                .andExpect(headerDoesNotExist("Authorization"))
                .andExpect(jsonPath("$.purpose").value("daily_read"))
                .andExpect(jsonPath("$.instructions").value(LearnerGuardrails.BOUNDARY + "Write a story"))
                .andExpect(jsonPath("$.tier").value("fast"))
                .andExpect(jsonPath("$.effort").value("low"))
                .andExpect(jsonPath("$.seat").doesNotExist())
                .andExpect(jsonPath("$.schema.properties.paragraphs.items.type").value("string"))
                .andRespond(withSuccess("{\"id\":\"" + ID + "\",\"status\":\"queued\"}", MediaType.APPLICATION_JSON));
    }

    @Test
    void submitsOnceThenPollsForTheActualModelAndUsage() {
        submit();
        server.expect(requestTo(URL + ID + "/"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("{\"status\":\"queued\"}", MediaType.APPLICATION_JSON));
        server.expect(requestTo(URL + ID + "/"))
                .andExpect(header("X-Almonium-Studio-Secret", "internal"))
                .andRespond(withSuccess("""
                {"status":"completed","model":"fallback","text":"{}","usage":{"input_tokens":41,"output_tokens":7}}
                """, MediaType.APPLICATION_JSON));
        assertThat(ask()).isEqualTo(new InferenceClient.Completion("{}", "fallback", 41, 7));
        server.verify();
    }

    @Test
    void aHoldIsAnOutageAndNeverASecondSubmission() {
        submit();
        server.expect(requestTo(URL + ID + "/"))
                .andRespond(withSuccess("{\"status\":\"held\"}", MediaType.APPLICATION_JSON));
        assertThatThrownBy(this::ask).isInstanceOf(ApiIntegrationException.class);
        server.verify();
    }

    @Test
    void requestsFastFeedbackWithRegionalEvidenceAndQuotedEdits() {
        server.expect(requestTo(URL))
                .andExpect(jsonPath("$.purpose").value("fluency_feedback"))
                .andExpect(jsonPath("$.tier").value("fast"))
                .andExpect(jsonPath("$.schema.properties.variety.anyOf[0].properties.clue.type")
                        .value("string"))
                .andExpect(jsonPath("$.schema.properties.fixes.items.properties.before.type")
                        .value("string"))
                .andRespond(withSuccess("{\"id\":\"" + ID + "\"}", MediaType.APPLICATION_JSON));
        var drafts = new java.util.ArrayList<String>();
        for (int i = 0; i < 2; i++)
            server.expect(requestTo(URL + ID + "/")).andRespond(withSuccess("""
            {"status":"queued","draft":{"natural":"Hello"}}
            """, MediaType.APPLICATION_JSON));
        server.expect(requestTo(URL + ID + "/"))
                .andExpect(request -> assertThat(drafts).containsExactly("Hello"))
                .andRespond(withSuccess("""
                        {"status":"completed","model":"coach","text":"{}"}
                        """, MediaType.APPLICATION_JSON));
        var reply = client.complete(
                InferenceClient.Job.FLUENCY_FEEDBACK,
                "learner",
                "Coach",
                List.of(new InferenceClient.Turn("user", "At the weekend")),
                node -> drafts.add(node.path("natural").asString()));
        assertThat(reply.model()).isEqualTo("coach");
        server.verify();
    }

    @Test
    void allAlmoProvidersSeeTheSameScopeAndEvidenceRequirements() {
        server.expect(requestTo(URL))
                .andExpect(jsonPath("$.purpose").value("almo_chat"))
                .andExpect(jsonPath("$.instructions").value(LearnerGuardrails.BOUNDARY + "Practise"))
                .andExpect(jsonPath("$.schema.properties.memory_suggestion.anyOf[0].type")
                        .value("string"))
                .andExpect(jsonPath("$.schema.properties.memory_scope.anyOf[0].enum[1]")
                        .value("language"))
                .andExpect(jsonPath("$.schema.properties.intent.enum[2]").value("redirect"))
                .andExpect(jsonPath("$.schema.properties.confusion.anyOf[0].properties.surface.type")
                        .value("string"))
                .andExpect(jsonPath("$.tools").doesNotExist())
                .andRespond(withServerError());
        assertThatThrownBy(() -> client.complete(
                        InferenceClient.Job.ALMO_CHAT,
                        "turn",
                        "Practise",
                        List.of(new InferenceClient.Turn("user", "Python"))))
                .isInstanceOf(ApiIntegrationException.class);
        server.verify();
    }

    @Test
    void rejectsTransportFailures() {
        server.expect(requestTo(URL)).andRespond(withServerError());
        assertThatThrownBy(this::ask).isInstanceOf(ApiIntegrationException.class);
    }
}
