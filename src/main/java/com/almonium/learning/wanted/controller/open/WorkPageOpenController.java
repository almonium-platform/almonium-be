package com.almonium.learning.wanted.controller.open;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.wanted.dto.response.WorkPage;
import com.almonium.learning.wanted.service.WorkPageService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** The page of a work that is not on the shelf (W15–W17), open to guests: a shared link lands somewhere. */
@RestController
@RequestMapping("/public/catalog/works")
@RequiredArgsConstructor
public class WorkPageOpenController {
    private final WorkPageService workPageService;

    /** With {@code language}, the reading language, the answer also says the work's place in the queue. */
    @GetMapping("/{id}/page")
    public ResponseEntity<WorkPage> page(@PathVariable UUID id, @RequestParam(required = false) Language language) {
        return ResponseEntity.ok(workPageService.page(id, language));
    }
}
