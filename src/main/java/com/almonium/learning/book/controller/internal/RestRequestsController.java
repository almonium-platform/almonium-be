package com.almonium.learning.book.controller.internal;

import com.almonium.learning.book.dto.response.RestRequestRow;
import com.almonium.learning.book.service.RestRequestService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** The Studio reads which first chapters readers want the rest of. A POST with an empty body, signed like the rest. */
@RestController
@RequestMapping("/internal/books/samples")
@RequiredArgsConstructor
public class RestRequestsController {
    private final RestRequestService restRequests;
    private final StudioSignature signature;

    @PostMapping("/requests")
    public ResponseEntity<List<RestRequestRow>> requests(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        return ResponseEntity.ok(restRequests.waiting());
    }
}
