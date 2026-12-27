package com.almonium.learning.cover.client;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverCopy;
import java.time.Clock;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

/** Read only from the canonical product API. Never send a signed request to an artwork source. */
@Component
@Profile("staging")
@RequiredArgsConstructor
public class ProductionCovers {
    private static final String API = "https://api.almonium.com/v1";
    private final RestTemplate http;
    private final StudioSignature signature;
    private final ObjectMapper mapper;
    private final Clock clock;

    public List<CoverArt> index() {
        return List.of(http.getForObject(API + "/public/covers", CoverArt[].class));
    }

    public CoverCopy copy(String slug) {
        byte[] body = mapper.writeValueAsBytes(Map.of("copyWork", slug));
        long timestamp = clock.instant().getEpochSecond();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Almonium-Studio-Timestamp", Long.toString(timestamp));
        headers.set("X-Almonium-Studio-Signature", signature.sign(timestamp, body));
        return http.postForObject(API + "/internal/covers/copy", new HttpEntity<>(body, headers), CoverCopy.class);
    }
}
