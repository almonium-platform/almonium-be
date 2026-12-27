package com.almonium.learning.catalog.client;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.request.TitleLookup;
import com.almonium.learning.catalog.dto.response.RankedWork;
import java.time.Clock;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

/** postgres_fdw cannot push the trigram word-similarity operator down to the publisher's index. */
@Component
@Profile("staging")
@RequiredArgsConstructor
public class ProductionTitleSearch {
    private static final String URL = "https://api.almonium.com/v1/internal/books/catalog/titles";
    private final RestTemplate http;
    private final ObjectMapper mapper;
    private final StudioSignature signature;
    private final Clock clock;

    public List<RankedWork> search(String folded, int limit) {
        byte[] body = mapper.writeValueAsBytes(new TitleLookup(folded, limit));
        long timestamp = clock.instant().getEpochSecond();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Almonium-Studio-Timestamp", Long.toString(timestamp));
        headers.set("X-Almonium-Studio-Signature", signature.sign(timestamp, body));
        try {
            RankedWork[] hits = http.postForObject(URL, new HttpEntity<>(body, headers), RankedWork[].class);
            if (hits != null) return List.of(hits);
        } catch (RestClientException exception) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Title search unavailable", exception);
        }
        throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Missing title search results");
    }
}
