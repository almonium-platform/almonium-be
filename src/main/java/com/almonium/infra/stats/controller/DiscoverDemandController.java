package com.almonium.infra.stats.controller;

import com.almonium.infra.stats.dto.DiscoverDemand;
import com.almonium.infra.stats.dto.DiscoverDemand.Filter;
import com.almonium.infra.stats.service.DiscoverDemandService;
import com.almonium.learning.book.controller.internal.StudioSignature;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
public class DiscoverDemandController {
    private final DiscoverDemandService service;
    private final StudioSignature signature;
    private final ObjectMapper mapper;

    @PostMapping("/internal/studio/discover-demand")
    public ResponseEntity<DiscoverDemand> report(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        Filter filter;
        try {
            filter = mapper.readValue(body, Filter.class);
        } catch (tools.jackson.core.JacksonException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid demand filters", e);
        }
        if (filter == null
                || !Set.of(1, 7, 30, 90).contains(filter.days())
                || filter.language() == null
                || !filter.language().matches("(?:[A-Z]{2,3})?")
                || filter.outcome() == null
                || filter.page() < 1
                || filter.page() > 100000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid demand filters");
        }
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(service.report(filter));
    }
}
