package com.almonium.learning.wanted.dto.response;

import com.almonium.analyzer.translator.model.enums.Language;
import java.util.List;
import java.util.UUID;

/**
 * Who wants a shelf work in the languages it is not in yet (W11): what the "Not made yet" rows of a book page count
 * and toggle. {@code catalogWorkId} is what a want is placed against; null when the work has no catalogue entry, and
 * then nothing can be wanted. {@code readers} is null below three, as everywhere.
 */
public record EditionWants(UUID catalogWorkId, List<LanguageWant> languages) {

    public record LanguageWant(Language language, Integer readers, boolean wantedByMe) {}
}
