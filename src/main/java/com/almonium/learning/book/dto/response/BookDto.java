package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.model.enums.EditionSpelling;
import java.util.List;
import java.util.UUID;

public record BookDto(
        UUID id,
        String editionSlug,
        String workSlug,
        String title,
        String author,
        /** Always null: no shelf shows it, and it was a quarter of the answer. The book's own page carries it. */
        String description,
        Integer publicationYear,
        String coverUrl,
        Integer wordCount,
        Language language,
        CEFR cefrLevel,
        String editionType,
        String literaryRegister,
        Integer progressPercentage,
        Integer currentChapter,
        Integer chapterCount,
        ChapterPlace place,
        boolean hasTranslation,
        boolean hasParallelTranslation,
        boolean isTranslation,
        CEFR adaptsTo,
        boolean levelProvisional,
        List<String> otherTitles,
        /** One line that sells the book, in the interface language; null where the work has no pitch. */
        String hook,
        /** British or American, Brazilian or European, reformed German or not; null where the text does not say. */
        EditionSpelling spelling,
        /**
         * What the work is about, in the codes of the Thema subject list, the most telling first: genre, themes,
         * form, and where and when it is set. Empty where nobody has described the work.
         */
        List<String> subjects,
        /** This level holds only the first chapter; null for a whole edition. */
        BookSample sample) {}
