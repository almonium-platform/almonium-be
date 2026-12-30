package com.almonium.learning.book.library;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;
import org.junit.jupiter.api.Test;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.HttpHeaders;

class LibraryReaderTest {
    @Test
    void negotiatesGzipAndReadsTheShelfWithItsRevision() throws Exception {
        var encoding = new AtomicReference<String>();
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            try (exchange) {
                exchange.getRequestBody().readAllBytes();
                encoding.set(exchange.getRequestHeaders().getFirst(HttpHeaders.ACCEPT_ENCODING));
                exchange.getResponseHeaders().set(HttpHeaders.CONTENT_TYPE, "application/json");
                exchange.getResponseHeaders().set(HttpHeaders.CONTENT_ENCODING, "gzip");
                exchange.getResponseHeaders().set("X-Library-Version", "v1");
                exchange.sendResponseHeaders(200, 0);
                try (var out = new GZIPOutputStream(exchange.getResponseBody())) {
                    out.write("""
                            {"editions":"[]","pitches":"[]","subjects":"[]","blocks":"[]","authors":"[]","shapes":"[]","works":"[]"}
                            """.getBytes(StandardCharsets.UTF_8));
                }
            }
        });
        server.start();
        try {
            var response = LibraryReader.client(new RestTemplateBuilder())
                    .postForEntity("http://127.0.0.1:" + server.getAddress().getPort(), "{}", LibraryRead.Shelf.class);
            assertThat(encoding.get()).contains("gzip");
            assertThat(response.getHeaders().getFirst("X-Library-Version")).isEqualTo("v1");
            assertThat(response.getBody().editions()).isEqualTo("[]");
        } finally {
            server.stop(0);
        }
    }
}
