package com.almonium.learning.book.dto.request;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.BookOutline;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.enums.EditionSpelling;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

/**
 * {@code editionId} is the processor's own id for the edition and {@code externalJobId} the id we handed it when we
 * asked for the work (a library suggestion); both are optional so an older processor can still publish, as is
 * {@code editionNote}, editorial's one sentence about the edition for the book page. {@code adaptsTo} is the work's
 * adaptation floor as the processor found it, null until a level is reached; {@code reachedLevels} rides beside it in
 * the payload and is not stored yet. {@code levelProvisional} is true for a text that went to the shelf before its
 * level was judged ({@code cefrLevel} is then the processor's stand-in); absent means judged. {@code vocabulary} is
 * absent until the processor has counted the edition's words, which for a live book is after its first publication.
 * {@code spelling} is absent for a text that is not English, or that has too few telling words to say.
 * {@code spellingUpdated} is true for an original whose spelling the processor brought to today's, in the English
 * its author wrote, without changing a word; absent means the text is spelled as it was taken in.
 * {@code chapterCount} counts the author's chapters and {@code outline} says which pieces each was cut into.
 * {@code sample} is sent for a level published as its first chapter alone; absent means the book is all there.
 */
public record BookPublicationRequest(
        @NotBlank String editionSlug,
        @NotBlank String sourceHash,
        @NotBlank String workSlug,
        @NotBlank String title,
        @NotBlank String author,
        String description,
        @NotNull Language originalLanguage,
        @NotNull Language language,
        @NotBlank String editionType,
        String literaryRegister,
        String sourceEditionSlug,
        String translator,
        int publicationYear,
        String coverUrl,
        @NotNull CEFR cefrLevel,
        int wordCount,
        UUID editionId,
        UUID externalJobId,
        String editionNote,
        Integer chapterCount,
        CEFR adaptsTo,
        List<CEFR> reachedLevels,
        Boolean levelProvisional,
        VocabularyProfile vocabulary,
        EditionSpelling spelling,
        Boolean spellingUpdated,
        BookOutline outline,
        @Valid BookSample sample) {

    /** A publication with a judged level, as every processor sent it before a text could arrive unjudged. */
    public BookPublicationRequest(
            String editionSlug,
            String sourceHash,
            String workSlug,
            String title,
            String author,
            String description,
            Language originalLanguage,
            Language language,
            String editionType,
            String literaryRegister,
            String sourceEditionSlug,
            String translator,
            int publicationYear,
            String coverUrl,
            CEFR cefrLevel,
            int wordCount,
            UUID editionId,
            UUID externalJobId,
            String editionNote,
            Integer chapterCount,
            CEFR adaptsTo,
            List<CEFR> reachedLevels) {
        this(
                editionSlug,
                sourceHash,
                workSlug,
                title,
                author,
                description,
                originalLanguage,
                language,
                editionType,
                literaryRegister,
                sourceEditionSlug,
                translator,
                publicationYear,
                coverUrl,
                cefrLevel,
                wordCount,
                editionId,
                externalJobId,
                editionNote,
                chapterCount,
                adaptsTo,
                reachedLevels,
                null,
                null,
                null,
                null,
                null,
                null);
    }
}
