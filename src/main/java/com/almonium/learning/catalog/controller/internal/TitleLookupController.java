package com.almonium.learning.catalog.controller.internal;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.catalog.dto.request.TitleLookup;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.catalog.service.CatalogSearchService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/** Run trigram matching beside its index. Staging supplies only a folded title and result limit. */
@RestController
@Profile("!staging & !local")
@RequiredArgsConstructor
public class TitleLookupController {
    private final StudioSignature signature;
    private final ObjectMapper mapper;
    private final CatalogSearchService search;

    @PostMapping("/internal/books/catalog/titles")
    public List<RankedWork> titles(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        TitleLookup query;
        try {
            query = mapper.readValue(body, TitleLookup.class);
        } catch (JacksonException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Malformed title query", exception);
        }
        if (query == null
                || query.folded() == null
                || query.folded().length() < 2
                || query.folded().length() > 600
                || query.limit() < 1
                || query.limit() > 50) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid title query");
        }
        return search.rankedTitles(query.folded(), query.limit());
    }
}
