package com.almonium.learning.book.controller.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.almonium.learning.book.dto.request.BookSubjectsRequest;
import com.almonium.learning.book.service.BookSubjectsService;
import jakarta.validation.Validation;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class BookSubjectsControllerTest {
    private final BookSubjectsService subjects = mock(BookSubjectsService.class);
    private final StudioSignature signature = new StudioSignature("test-publisher-secret");
    private final BookSubjectsController controller = new BookSubjectsController(
            subjects,
            signature,
            new ObjectMapper(),
            Validation.buildDefaultValidatorFactory().getValidator());

    @Test
    void keepsSignedSubjectsInTheOrderSent() {
        byte[] body = """
                {"workSlug": "max-havelaar", "scheme": "thema-1.7", "codes": ["FBC", "FXP", "1FMN", "3MNQ"]}
                """.getBytes(StandardCharsets.UTF_8);
        long timestamp = now();

        var response = controller.keep(timestamp, signature.sign(timestamp, body), body);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(subjects)
                .keep(new BookSubjectsRequest("max-havelaar", "thema-1.7", List.of("FBC", "FXP", "1FMN", "3MNQ")));
    }

    @Test
    void refusesSubjectsNobodySigned() {
        byte[] body = "{}".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> controller.keep(now(), "0".repeat(64), body))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        refused -> assertThat(refused.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED));
        verify(subjects, never()).keep(any());
    }

    @Test
    void refusesNoCodesAndAnythingThatIsNotACode() {
        for (String codes : new String[] {"[]", "[\"\"]", "[\"Crime fiction\"]", "[\"fbc\"]"}) {
            byte[] body = """
                    {"workSlug": "max-havelaar", "scheme": "thema-1.7", "codes": %s}
                    """.formatted(codes).getBytes(StandardCharsets.UTF_8);
            long timestamp = now();

            assertThatThrownBy(() -> controller.keep(timestamp, signature.sign(timestamp, body), body))
                    .isInstanceOfSatisfying(
                            ResponseStatusException.class,
                            refused -> assertThat(refused.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST));
        }
        verify(subjects, never()).keep(any());
    }

    private static long now() {
        return System.currentTimeMillis() / 1000;
    }
}
