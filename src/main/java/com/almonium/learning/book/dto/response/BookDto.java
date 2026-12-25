package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.ChapterPlace;
import java.util.List;
import java.util.UUID;

public record BookDto(
        UUID id,
        String editionSlug,
        String workSlug,
        String title,
        String author,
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
        String hook) {}
