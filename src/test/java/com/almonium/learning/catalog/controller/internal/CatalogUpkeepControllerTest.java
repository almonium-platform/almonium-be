package com.almonium.learning.catalog.controller.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.response.FoundYear;
import com.almonium.learning.catalog.service.CatalogImportService;
import com.almonium.learning.catalog.service.CatalogImportService.ImportRun;
import com.almonium.learning.catalog.service.CatalogYears;
import jakarta.validation.Validation;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HexFormat;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

class CatalogUpkeepControllerTest {
    private static final String SECRET = "test-publisher-secret";

    CatalogImportService imports = mock(CatalogImportService.class);
    CatalogYears years = mock(CatalogYears.class);
    CatalogUpkeepController controller = new CatalogUpkeepController(
            imports,
            years,
            new StudioSignature(SECRET),
            new ObjectMapper(),
            Validation.buildDefaultValidatorFactory().getValidator());

    @Test
    void aSignedCallStartsAnImportAndReadsTheLastOne() {
        ImportRun running = new ImportRun("RUNNING", Instant.now(), null, 0, 0, 0, null);
        when(imports.startImport()).thenReturn(running);
        when(imports.lastRun()).thenReturn(running);
        long now = System.currentTimeMillis() / 1000;
        byte[] body = "{}".getBytes(StandardCharsets.UTF_8);

        var started = controller.startImport(now, sign(now, body), body);
        assertThat(started.getStatusCode()).isEqualTo(HttpStatus.ACCEPTED);
        assertThat(started.getBody()).isEqualTo(running);
        assertThat(controller.lastImport(now, sign(now, body), body).getBody()).isEqualTo(running);
    }

    @Test
    void anUnsignedCallStartsNothing() {
        long now = System.currentTimeMillis() / 1000;
        byte[] body = "{}".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> controller.startImport(now, "0".repeat(64), body))
                .isInstanceOf(ResponseStatusException.class)
                .extracting(error -> ((ResponseStatusException) error).getStatusCode())
                .isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThatThrownBy(() -> controller.foundYear(now - 3600, sign(now - 3600, body), body))
                .isInstanceOf(ResponseStatusException.class);
        verify(imports, never()).startImport();
        verify(years, never()).record(any(), anyInt());
    }

    @Test
    void theYearTheStudioFoundIsRecorded() {
        UUID work = UUID.randomUUID();
        when(years.record(work, 1836)).thenReturn(new FoundYear(1836, true));
        long now = System.currentTimeMillis() / 1000;
        byte[] body =
                ("{\"catalogWorkId\":\"" + work + "\",\"publicationYear\":1836}").getBytes(StandardCharsets.UTF_8);

        assertThat(controller.foundYear(now, sign(now, body), body).getBody()).isEqualTo(new FoundYear(1836, true));

        byte[] none = ("{\"catalogWorkId\":\"" + work + "\"}").getBytes(StandardCharsets.UTF_8);
        assertThatThrownBy(() -> controller.foundYear(now, sign(now, none), none))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("publicationYear");
    }

    private static String sign(long timestamp, byte[] body) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            mac.update((timestamp + ".").getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(mac.doFinal(body));
        } catch (Exception exception) {
            throw new IllegalStateException(exception);
        }
    }
}
