package com.almonium.learning.book.controller.open;

import com.almonium.learning.book.service.BookSummaries;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class BookSummaryOpenController {
    private final BookSummaries summaries;

    @GetMapping("/public/summaries")
    public ResponseEntity<List<BookSummaries.Title>> titles() {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(summaries.titles());
    }

    @GetMapping("/public/summaries/{workSlug}")
    public ResponseEntity<BookSummaries.Summary> read(@PathVariable String workSlug) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(summaries.read(workSlug));
    }

    @GetMapping("/public/summary-pages/{workSlug}")
    public ResponseEntity<Void> page(@PathVariable String workSlug) {
        return ResponseEntity.status(summaries.exists(workSlug) ? HttpStatus.NO_CONTENT : HttpStatus.FORBIDDEN)
                .build();
    }
}
