package com.almonium.learning.cover.service;

import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.model.WorkCover;
import com.almonium.learning.cover.repository.WorkCoverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Serialize the final check across workers and deployment slots. No network waits inside this transaction. */
@Service
@RequiredArgsConstructor
public class CoverStore {
    private final WorkCoverRepository covers;

    @Transactional
    public CoverStatus save(WorkCover cover) {
        covers.lockDecisions();
        String slug = cover.getWorkSlug();
        CoverStatus current = covers.findById(slug).map(WorkCover::getStatus).orElse(null);
        if (current == CoverStatus.REJECTED
                || current == CoverStatus.APPROVED && cover.getStatus() == CoverStatus.NONE) {
            throw new IllegalArgumentException("A search cannot undo an approval or a takedown");
        }
        if (cover.getSourcePageUrl() != null && covers.taken(cover.getSourcePageUrl(), slug)) {
            throw new IllegalArgumentException("Another work already uses this artwork");
        }
        covers.save(cover);
        return cover.getStatus();
    }
}
