package com.almonium.learning.catalog.controller.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.request.TitleLookup;
import com.almonium.learning.catalog.service.CatalogSearchService;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class TitleLookupControllerTest {
    private final StudioSignature signature = new StudioSignature("test");
    private final ObjectMapper mapper = new ObjectMapper();
    private final CatalogSearchService search = mock(CatalogSearchService.class);
    private final TitleLookupController controller = new TitleLookupController(signature, mapper, search);
    private final long now = Instant.now().getEpochSecond();

    @Test
    void verifiesTheBodyAndBoundsBeforeRanking() {
        byte[] body = mapper.writeValueAsBytes(new TitleLookup("frankenstein", 51));
        assertThatThrownBy(() -> controller.titles(now, "bad", body))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("401");
        assertThatThrownBy(() -> controller.titles(now, signature.sign(now, body), body))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("400");
        verifyNoInteractions(search);
    }

    @Test
    void returnsRawMatchesWithoutCountingAReader() {
        byte[] body = mapper.writeValueAsBytes(new TitleLookup("frankenstein", 20));
        assertThat(controller.titles(now, signature.sign(now, body), body)).isEmpty();
        verify(search).rankedTitles("frankenstein", 20);
        verifyNoMoreInteractions(search);
    }
}
