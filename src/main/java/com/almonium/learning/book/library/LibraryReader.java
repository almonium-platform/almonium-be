package com.almonium.learning.book.library;

import com.almonium.learning.book.controller.internal.StudioSignature;
import java.time.Clock;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpRedirects;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

/** No general-purpose URL, database login, credentials from the browser or publisher key. */
@Component
@Profile("local")
public class LibraryReader {
    private static final String URL = "https://api.almonium.com/v1/internal/books/catalog/reader";
    private final StudioSignature signature;
    private final RestTemplate http;
    private final ObjectMapper mapper;
    private final Clock clock;

    public LibraryReader(
            @Value("${app.books.reader-secret}") String secret,
            RestTemplateBuilder builder,
            ObjectMapper mapper,
            Clock clock) {
        if (secret.isBlank() || secret.length() < 32)
            throw new IllegalArgumentException("Set LIBRARY_READER_SECRET in .env");
        this.signature = new StudioSignature(secret);
        this.http = client(builder);
        this.mapper = mapper;
        this.clock = clock;
    }

    // Negotiate and stream compressed snapshots. The shared URLConnection client buffers the entire plain shelf.
    static RestTemplate client(RestTemplateBuilder builder) {
        return builder.requestFactoryBuilder(ClientHttpRequestFactoryBuilder.httpComponents())
                .redirects(HttpRedirects.DONT_FOLLOW)
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(15))
                .build();
    }

    public <T> ResponseEntity<T> read(LibraryRead request, Class<T> type) {
        long now = clock.instant().getEpochSecond();
        byte[] bytes = mapper.writeValueAsBytes(request);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Library-Time", Long.toString(now));
        headers.set("X-Library-Signature", signature.sign(now, bytes));
        return http.postForEntity(URL, new HttpEntity<>(bytes, headers), type);
    }
}
