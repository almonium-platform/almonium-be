package com.almonium.learning.cover.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.CoverProperties;
import java.time.Duration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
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
        // no waiting in a test: the pace's own behaviour is WikimediaPaceTest's
        client = new CommonsClient(restTemplate, properties, new WikimediaPace(time -> {}, () -> 0L, Duration.ZERO));
    }

    @Test
    void aSearchTooBusyToAnswerIsNotAnEmptyResult() {
        for (int asked = 0; asked <= WikimediaPace.RETRIES; asked++) {
            commonsAnswers("""
                    {"error": {"code": "cirrussearch-too-busy-error",
                               "info": "Search is currently too busy. Please try again later."}}""");
        }

        assertThatThrownBy(() -> client.search("sailing ship painting"))
                .isInstanceOf(WikimediaBusyException.class)
                .isInstanceOf(ApiIntegrationException.class)
                .hasMessageContaining("cirrussearch-too-busy-error");
        server.verify();
    }

    @Test
    void aSearchTooBusyAtFirstIsAskedAgain() {
        commonsAnswers("""
                {"error": {"code": "cirrussearch-too-busy-error",
                           "info": "Search is currently too busy. Please try again later."}}""");
        commonsAnswers("""
                {"query": {"search": []}}""");

        assertThat(client.search("sailing ship painting")).isEmpty();
        // The failed answer was retried, and the successful one is reused across attempts.
        assertThat(client.search("sailing ship painting")).isEmpty();
        server.verify();
    }

    @Test
    void aRefusalForTooManyRequestsIsWaitedOutAndAskedAgain() {
        server.expect(requestTo(startsWith("https://commons.wikimedia.org/w/api.php")))
                .andRespond(withStatus(HttpStatus.TOO_MANY_REQUESTS).header("Retry-After", "7"));
        commonsAnswers("""
                {"query": {"search": []}}""");

        assertThat(client.search("sailing ship painting")).isEmpty();
        // The failed answer was retried, and the successful one is reused across attempts.
        assertThat(client.search("sailing ship painting")).isEmpty();
        server.verify();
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

    @Test
    void aChallengePageCannotBeSavedAsArtwork() {
        String url = "https://images.metmuseum.org/CRDImages/dp/web-large/DP123.jpg";
        server.expect(requestTo(url)).andRespond(withSuccess("<html>please wait</html>", MediaType.TEXT_HTML));
        assertThatThrownBy(() -> client.download(url)).isInstanceOf(ApiIntegrationException.class);
    }

    private void commonsAnswers(String body) {
        server.expect(requestTo(startsWith("https://commons.wikimedia.org/w/api.php")))
                .andRespond(withSuccess(body, MediaType.APPLICATION_JSON));
    }
}
