package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.request.BookSubjectsRequest;
import com.almonium.learning.book.model.entity.BookSubjects;
import com.almonium.learning.book.repository.BookSubjectsRepository;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * What each work is about, in the codes the Studio sends. A work nobody has described yet, and every reader's own
 * upload, has none.
 */
@Service
@RequiredArgsConstructor
public class BookSubjectsService {
    private final BookSubjectsRepository subjects;

    /** The codes of each of these works that has any. */
    @Transactional(readOnly = true)
    public Map<String, List<String>> of(Collection<String> workSlugs) {
        var slugs = workSlugs.stream().filter(Objects::nonNull).distinct().toList();
        if (slugs.isEmpty()) return Map.of();
        return subjects.findByWorkSlugIn(slugs).stream()
                .collect(Collectors.toMap(BookSubjects::getWorkSlug, BookSubjects::getCodes));
    }

    /** The newest answer the Studio sends replaces the one kept, whole. */
    @Transactional
    public void keep(BookSubjectsRequest request) {
        BookSubjects kept = subjects.findById(request.workSlug()).orElseGet(BookSubjects::new);
        kept.setWorkSlug(request.workSlug());
        kept.setScheme(request.scheme());
        kept.setCodes(request.codes().stream().distinct().toList());
        kept.setUpdatedAt(Instant.now());
        subjects.save(kept);
    }
}
