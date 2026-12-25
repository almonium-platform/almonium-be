package com.almonium.learning.book.controller.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.almonium.learning.book.dto.request.BookPitchRequest;
import com.almonium.learning.book.service.BookPitches;
import jakarta.validation.Validation;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class BookPitchControllerTest {
    private final BookPitches pitches = mock(BookPitches.class);
    private final StudioSignature signature = new StudioSignature("test-publisher-secret");
    private final BookPitchController controller = new BookPitchController(
            pitches,
            signature,
            new ObjectMapper(),
            Validation.buildDefaultValidatorFactory().getValidator());

    @Test
    void keepsASignedPitch() {
        byte[] body = """
                {"workSlug": "max-havelaar", "language": "en", "hook": "The novel that shamed an empire.",
                 "whyRead": "A colonial official tells what Dutch coffee cost the Javanese."}
                """.getBytes(StandardCharsets.UTF_8);
        long timestamp = now();

        var response = controller.keep(timestamp, signature.sign(timestamp, body), body);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(pitches)
                .keep(new BookPitchRequest(
                        "max-havelaar",
                        "en",
                        "The novel that shamed an empire.",
                        "A colonial official tells what Dutch coffee cost the Javanese."));
    }

    @Test
    void refusesAPitchNobodySigned() {
        byte[] body = "{}".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> controller.keep(now(), "0".repeat(64), body))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        refused -> assertThat(refused.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED));
        verify(pitches, never()).keep(any());
    }

    @Test
    void refusesAPitchWithoutItsLineOrWithOneTooLongForACard() {
        for (String hook : new String[] {"", "x".repeat(161)}) {
            byte[] body = """
                    {"workSlug": "max-havelaar", "language": "en", "hook": "%s", "whyRead": "Why."}
                    """.formatted(hook).getBytes(StandardCharsets.UTF_8);
            long timestamp = now();

            assertThatThrownBy(() -> controller.keep(timestamp, signature.sign(timestamp, body), body))
                    .isInstanceOfSatisfying(
                            ResponseStatusException.class,
                            refused -> assertThat(refused.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST));
        }
        verify(pitches, never()).keep(any());
    }

    private static long now() {
        return System.currentTimeMillis() / 1000;
    }
}
