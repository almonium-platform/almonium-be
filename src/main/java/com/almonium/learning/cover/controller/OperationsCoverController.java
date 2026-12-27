package com.almonium.learning.cover.controller;

import com.almonium.auth.common.annotation.Auth;
import com.almonium.auth.common.annotation.RequireRecentLogin;
import com.almonium.learning.cover.dto.CoverRow;
import com.almonium.learning.cover.service.CoverService;
import com.almonium.learning.rights.dto.response.RightsReportRow;
import com.almonium.learning.rights.service.RightsOperationsService;
import com.almonium.user.core.model.entity.User;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** /ops → covers: what was chosen for each work and why, a way to take one down, and a way to have it looked at again. */
@RestController
@RequestMapping("/ops")
@Profile("!staging & !local")
@RequiredArgsConstructor
public class OperationsCoverController {
    private final CoverService coverService;

    private final RightsOperationsService rightsOperationsService;

    @GetMapping("/covers")
    public ResponseEntity<List<CoverRow>> covers() {
        return ResponseEntity.ok(coverService.rows());
    }

    /** The works the judge has not looked at yet: what the next run of the plan script will take. */
    @GetMapping("/covers/pending")
    public ResponseEntity<List<String>> pending() {
        return ResponseEntity.ok(coverService.pending());
    }

    /** Puts one work back among the pending, so the next run looks again. */
    @PostMapping("/covers/{workSlug}/retry")
    public ResponseEntity<Void> retry(@PathVariable String workSlug) {
        coverService.forget(workSlug);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/covers/{workSlug}/reject")
    public ResponseEntity<Void> reject(@PathVariable String workSlug) {
        coverService.reject(workSlug);
        return ResponseEntity.noContent().build();
    }

    /** Settles a report about a cover image: the image comes down and the work keeps its typographic cover. */
    @PostMapping("/rights/reports/{id}/cover-takedown")
    @RequireRecentLogin
    public ResponseEntity<RightsReportRow> takeCoverDown(@Auth User operator, @PathVariable UUID id) {
        return ResponseEntity.ok(rightsOperationsService.takeCoverDown(operator, id));
    }
}
