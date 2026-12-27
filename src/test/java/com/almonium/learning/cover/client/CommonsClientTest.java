package com.almonium.learning.cover.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.queryParam;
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
    void alternativesUseOnlyDistinctCommonsLeadsFromTheSamePersonsBiographies() {
        writer();
        lead("en", "Q9", "Writer.jpg");
        lead("de", "Q1", "Writer_default.jpg");
        lead("fr", "Q1", "Writer_by_Artist.jpg");
        lead("es", "Q1", "Writer_by_Artist.jpg");
        server.expect(requestTo(startsWith("https://commons.wikimedia.org/w/api.php")))
                .andExpect(queryParam("titles", "File%3AWriter%20by%20Artist.jpg"))
                .andRespond(withSuccess("""
                    {"query":{"pages":{"7":{"title":"File:Writer by Artist.jpg",
                      "imageinfo":[{"width":480,"height":650}]}}}}
                    """, MediaType.APPLICATION_JSON));

        assertThat(client.alternativePortraits("Q1"))
                .extracting(CommonsClient.CommonsFile::title)
                .containsExactly("File:Writer by Artist.jpg");
        server.verify();
    }

    @Test
    void rejectsUnrelatedFilesSignaturesAndLandscapeScenes() {
        writer();
        lead("en", "Q1", "OtherWriter.jpg");
        lead("de", "Q1", "Writer.svg");
        lead("fr", "Q1", "Writer_signature.jpg");
        lead("es", "Q1", "Writer_at_home.jpg");
        commonsAnswers("""
            {"query":{"pages":{
              "1":{"title":"File:Writer signature.jpg","imageinfo":[{"width":400,"height":500}]},
              "2":{"title":"File:Writer at home.jpg","imageinfo":[{"width":800,"height":500}]}
            }}}
            """);
        assertThat(client.alternativePortraits("Q1")).isEmpty();
        server.verify();
    }

    private void writer() {
        server.expect(requestTo(startsWith("https://www.wikidata.org/w/api.php")))
                .andRespond(withSuccess("""
                    {"entities":{"Q1":{"claims":{"P18":[{"mainsnak":{"datavalue":{"value":"Writer default.jpg"}}}]},
                    "sitelinks":{"enwiki":{"title":"Writer"},"dewiki":{"title":"Writer"},
                    "frwiki":{"title":"Writer"},"eswiki":{"title":"Writer (poet)"},"itwiki":{"title":"Writer"}}}}}
                    """, MediaType.APPLICATION_JSON));
    }

    private void lead(String language, String person, String file) {
        server.expect(requestTo(startsWith("https://" + language + ".wikipedia.org/w/api.php")))
                .andRespond(withSuccess("""
                    {"query":{"pages":{"1":{"pageprops":{"wikibase_item":"%s"},"pageimage":"%s",
                    "original":{"source":"https://upload.wikimedia.org/wikipedia/commons/1/11/%s"}}}}}
                    """.formatted(person, file, file), MediaType.APPLICATION_JSON));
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
