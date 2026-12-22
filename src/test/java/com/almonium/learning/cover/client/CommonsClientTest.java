package com.almonium.learning.cover.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.CoverProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

class CommonsClientTest {
    CommonsClient client;
    MockRestServiceServer server;

    @BeforeEach
    void setUp() {
        CoverProperties properties = new CoverProperties();
        properties.setUserAgent("Almonium-test/1.0");
        RestTemplate restTemplate = new RestTemplate();
        server = MockRestServiceServer.createServer(restTemplate);
        client = new CommonsClient(restTemplate, properties);
    }

    @Test
    void aSearchTooBusyToAnswerIsNotAnEmptyResult() {
        commonsAnswers("""
                {"error": {"code": "cirrussearch-too-busy-error",
                           "info": "Search is currently too busy. Please try again later."}}""");

        assertThatThrownBy(() -> client.search("sailing ship painting"))
                .isInstanceOf(ApiIntegrationException.class)
                .hasMessageContaining("cirrussearch-too-busy-error");
    }

    @Test
    void aSearchThatFindsNothingIsAnEmptyResult() {
        commonsAnswers("""
                {"query": {"search": []}}""");

        assertThat(client.search("sailing ship painting")).isEmpty();
    }

    @Test
    void anErrorThatSaysTheThingIsNotThereIsAnEmptyResult() {
        commonsAnswers("""
                {"error": {"code": "invalidcategory", "info": "The category name you entered is not valid."}}""");

        assertThat(client.search("sailing ship painting")).isEmpty();
    }

    private void commonsAnswers(String body) {
        server.expect(requestTo(startsWith("https://commons.wikimedia.org/w/api.php")))
                .andRespond(withSuccess(body, MediaType.APPLICATION_JSON));
    }
}
