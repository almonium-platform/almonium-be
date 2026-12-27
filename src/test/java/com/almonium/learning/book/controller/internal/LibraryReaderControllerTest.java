package com.almonium.learning.book.controller.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.service.LibraryReads;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class LibraryReaderControllerTest {
    private final String key = "k".repeat(40);
    private final ObjectMapper mapper = new ObjectMapper();
    private final LibraryReads reads = mock(LibraryReads.class);
    private final LibraryReaderController controller = new LibraryReaderController(key, mapper, reads);
    private final StudioSignature reader = new StudioSignature(key);
    private final long now = Instant.now().getEpochSecond();

    @Test
    void readerAndPublisherKeysAreSeparateAndQueriesBounded() {
        var publisher = new StudioSignature("publisher");
        byte[] body =
                mapper.writeValueAsBytes(new LibraryRead(LibraryRead.Operation.TITLES, "emma", 51, 0, null, null));
        assertThatThrownBy(() -> controller.read(now, publisher.sign(now, body), body))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("401");
        assertThatThrownBy(() -> publisher.verify(now, reader.sign(now, body), body))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("401");
        assertThatThrownBy(() -> controller.read(now, reader.sign(now, body), body))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("400");
        verifyNoInteractions(reads);
    }

    @Test
    void anUnchangedShelfNeedsNoSecondDownload() throws Exception {
        when(reads.shelf()).thenReturn(new LibraryRead.Shelf("[]", "[]", "[]", "[]", "[]", "[]", "[]"));
        byte[] first = mapper.writeValueAsBytes(new LibraryRead(LibraryRead.Operation.SHELF, null, 0, 0, null, null));
        var response = controller.read(now, reader.sign(now, first), first);
        String version = response.getHeaders().getFirst("X-Library-Version");
        assertThat(version).hasSize(64);
        byte[] next = mapper.writeValueAsBytes(new LibraryRead(LibraryRead.Operation.SHELF, version, 0, 0, null, null));
        assertThat(controller
                        .read(now, reader.sign(now, next), next)
                        .getStatusCode()
                        .value())
                .isEqualTo(204);
    }
}
