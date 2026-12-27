package com.almonium.learning.catalog.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.request.TitleLookup;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.rights.model.RightsStatus;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class ProductionTitleSearchTest {
    private static final String URL = "https://api.almonium.com/v1/internal/books/catalog/titles";
    private final ObjectMapper mapper = new ObjectMapper();
    private final Clock clock = Clock.fixed(Instant.ofEpochSecond(42), ZoneOffset.UTC);
    private final StudioSignature signature = new StudioSignature("test");
    private final RestTemplate http = new RestTemplate();
    private final MockRestServiceServer server =
            MockRestServiceServer.bindTo(http).build();
    private final ProductionTitleSearch search = new ProductionTitleSearch(http, mapper, signature, clock);

    @Test
    void sendsOnlyTitleAndLimitAndPreservesPublisherIds() {
        RankedWork hit = new RankedWork(
                UUID.randomUUID(), "Emma", null, "en", 1815, "Jane Austen", 10, "emma", RightsStatus.FREE, null, 2.0);
        byte[] bytes = mapper.writeValueAsBytes(new TitleLookup("emma", 20));
        server.expect(requestTo(URL))
                .andExpect(header("X-Almonium-Studio-Timestamp", "42"))
                .andExpect(header("X-Almonium-Studio-Signature", signature.sign(42, bytes)))
                .andExpect(content().bytes(bytes))
                .andRespond(withSuccess(mapper.writeValueAsBytes(List.of(hit)), MediaType.APPLICATION_JSON));
        assertThat(search.search("emma", 20)).containsExactly(hit);
        server.verify();
    }

    @Test
    void publisherOutageIsNotAnEmptySearch() {
        server.expect(requestTo(URL)).andRespond(withServerError());
        assertThatThrownBy(() -> search.search("emma", 10))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("503");
        server.verify();
    }
}
