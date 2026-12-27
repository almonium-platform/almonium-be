package com.almonium.learning.cover.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.cover.controller.internal.CoverChoiceController;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverCopy;
import com.almonium.learning.cover.service.CoverService;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.http.client.MockClientHttpRequest;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class ProductionCoversTest {
    ObjectMapper mapper = new ObjectMapper();
    StudioSignature signature = new StudioSignature("test");
    CoverService service = mock(CoverService.class);
    CoverChoiceController controller = new CoverChoiceController(service, signature, null, mapper, null);

    @Test
    void theCopyRequestIsSignedAndTheResponseCarriesTheImageAndProvenance() {
        var http = new RestTemplate();
        var api = MockRestServiceServer.createServer(http);
        var client = new ProductionCovers(http, signature, mapper, Clock.systemUTC());
        var art = new CoverArt("example", 25, 0, "a12871fee210fb8619291eae");
        var row = new CoverCopy(
                        art,
                        new byte[] {1, 2},
                        "image/png",
                        "https://example.org/plate",
                        "Artist",
                        "Public domain",
                        "PD-old",
                        "Selection",
                        null,
                        Instant.EPOCH)
                .approved();
        when(service.image("example")).thenReturn(Optional.of(row));
        api.expect(requestTo("https://api.almonium.com/v1/public/covers"))
                .andRespond(withSuccess(mapper.writeValueAsBytes(List.of(art)), MediaType.APPLICATION_JSON));
        api.expect(requestTo("https://api.almonium.com/v1/internal/covers/copy"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(request -> {
                    var headers = request.getHeaders();
                    var result = controller.copy(
                            Long.parseLong(headers.getFirst("X-Almonium-Studio-Timestamp")),
                            headers.getFirst("X-Almonium-Studio-Signature"),
                            ((MockClientHttpRequest) request).getBodyAsBytes());
                    assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
                    return withSuccess(mapper.writeValueAsBytes(result.getBody()), MediaType.APPLICATION_JSON)
                            .createResponse(request);
                });
        assertThat(client.index()).containsExactly(art);
        assertThat(client.copy("example")).usingRecursiveComparison().isEqualTo(CoverCopy.from(row));
        api.verify();
    }

    @Test
    void invalidSignaturesCannotReadApprovalsAndAnUnapprovedWorkReturnsNoCopy() {
        byte[] body = mapper.writeValueAsBytes(java.util.Map.of("copyWork", "missing"));
        long now = Instant.now().getEpochSecond();
        assertThatThrownBy(() -> controller.copy(now, "wrong", body))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED));
        verifyNoInteractions(service);
        assertThat(controller.copy(now, signature.sign(now, body), body).getStatusCode())
                .isEqualTo(HttpStatus.NOT_FOUND);
    }
}
