package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.request.BookPitchRequest;
import com.almonium.learning.book.model.entity.BookPitch;
import com.almonium.learning.book.repository.BookPitchRepository;
import java.time.Instant;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * What the shelf and a book's page say to make a reader want the book. The Studio sends one pitch a work; a work
 * without one, and every reader's own upload, shows its description as before.
 */
@Service
@RequiredArgsConstructor
public class BookPitches {
    /** The interface is English only. A second interface language is a second row a work, asked for by its tag. */
    public static final String LANGUAGE = "en";

    private final BookPitchRepository pitches;

    /** The shelf's line for each of these works that has one. */
    @Transactional(readOnly = true)
    public Map<String, String> hooks(Collection<String> workSlugs) {
        var slugs = workSlugs.stream().filter(Objects::nonNull).distinct().toList();
        if (slugs.isEmpty()) return Map.of();
        return pitches.findByIdLanguageAndIdWorkSlugIn(LANGUAGE, slugs).stream()
                .collect(Collectors.toMap(pitch -> pitch.getId().workSlug(), BookPitch::getHook));
    }

    @Transactional(readOnly = true)
    public Optional<BookPitch> of(String workSlug) {
        return workSlug == null ? Optional.empty() : pitches.findById(new BookPitch.Key(workSlug, LANGUAGE));
    }

    /** The newest pitch the Studio approved replaces the one kept. */
    @Transactional
    public void keep(BookPitchRequest request) {
        var key = new BookPitch.Key(request.workSlug(), request.language().toLowerCase(Locale.ROOT));
        BookPitch pitch = pitches.findById(key).orElseGet(BookPitch::new);
        pitch.setId(key);
        pitch.setHook(request.hook().strip());
        pitch.setWhyRead(request.whyRead().strip());
        pitch.setUpdatedAt(Instant.now());
        pitches.save(pitch);
    }
}
