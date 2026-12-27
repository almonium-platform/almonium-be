package com.almonium.learning.almo.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.AlmoProperties;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

class OpenAiChatClientTest {
    private static final String URL = "https://api.openai.com/v1/chat/completions";
    private static final String ANSWER = """
            {"model":"gpt-6-luna","choices":[{"message":{"content":"{\\"reply\\":\\"Hi\\"}"}}],
             "usage":{"prompt_tokens":41,"completion_tokens":7}}
            """;

    private MockRestServiceServer server;
    private AlmoProperties properties;
    private OpenAiChatClient client;

    @BeforeEach
    void setUp() {
        RestTemplate restTemplate = new RestTemplate();
        server = MockRestServiceServer.bindTo(restTemplate).build();
        properties = new AlmoProperties();
        properties.getOpenAi().setApiKey("chat-key");
        client = new OpenAiChatClient(restTemplate, properties);
    }

    @Test
    void asksTheCheapModelOfTheDayToAnswerWithoutThinkingLong() {
        server.expect(requestTo(URL))
                .andExpect(method(POST))
                .andExpect(header("Authorization", "Bearer chat-key"))
                .andExpect(jsonPath("$.model").value("gpt-6-luna"))
                .andExpect(jsonPath("$.reasoning_effort").value("low"))
                .andExpect(jsonPath("$.max_completion_tokens").value(500))
                .andExpect(jsonPath("$.response_format.type").value("json_object"))
                .andExpect(jsonPath("$.messages[0].role").value("system"))
                .andExpect(jsonPath("$.messages[1].content").value("Hello"))
                .andRespond(withSuccess(ANSWER, MediaType.APPLICATION_JSON));

        OpenAiChatClient.Completion completion =
                client.complete("You are Almo.", List.of(new OpenAiChatClient.Turn("user", "Hello")));

        assertThat(completion).isEqualTo(new OpenAiChatClient.Completion("{\"reply\":\"Hi\"}", "gpt-6-luna", 41, 7));
        server.verify();
    }

    @Test
    void aModelThatTakesNoSuchSettingIsSentNone() {
        properties.getOpenAi().setModel("gpt-4.1-mini");
        properties.getOpenAi().setReasoningEffort("");
        server.expect(requestTo(URL))
                .andExpect(jsonPath("$.model").value("gpt-4.1-mini"))
                .andExpect(jsonPath("$.reasoning_effort").doesNotExist())
                .andRespond(withSuccess(ANSWER, MediaType.APPLICATION_JSON));

        client.complete("You are Almo.", List.of(new OpenAiChatClient.Turn("user", "Hello")));

        server.verify();
    }

    @Test
    void aFailedCallIsAnIntegrationFailure() {
        server.expect(requestTo(URL)).andRespond(withServerError());

        assertThatThrownBy(() -> client.complete("You are Almo.", List.of()))
                .isInstanceOf(ApiIntegrationException.class);
    }
}
