package com.almonium.learning.book.model.entity;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.enums.EditionSpelling;
import java.util.UUID;

public interface BookDetailsProjection {
    UUID getId();

    String getEditionSlug();

    String getWorkSlug();

    String getTitle();

    String getAuthor();

    /** Read for one book only ({@code findBookDtoById}); the shelves never show it, so they do not carry it. */
    String getDescription();

    Integer getPublicationYear();

    String getCoverUrl();

    Integer getWordCount();

    Language getLanguage();

    CEFR getCefrLevel();

    /** The level is a stand-in until the processor judges it. */
    Boolean getLevelProvisional();

    /** The work's adaptation floor, as the processor found it; null until a level is reached. */
    CEFR getAdaptsTo();

    /** original, adaptation, machine_translation or human_translation, as the processor names it. */
    String getEditionType();

    String getLiteraryRegister();

    Boolean getOnShelf();

    java.time.Instant getOpenedAt();

    java.time.Instant getFinishedAt();

    Integer getProgressPercentage();

    /** The piece the reader is in, by the processor's number; null until a reader sends it. */
    Integer getCurrentChapter();

    /** How many chapters the author wrote; null for an edition published before it said. */
    Integer getChapterCount();

    BookOutline getOutline();

    /** The first chapter alone is here; null for a whole edition. */
    BookSample getSample();

    default ChapterPlace getPlace() {
        return BookOutline.place(getOutline(), getCurrentChapter());
    }

    Boolean getHasTranslation();

    Boolean getIsTranslation();

    Language getOriginalLanguage();

    UUID getOriginalId();

    /** The original's title when this edition is titled differently (a translation); null otherwise. */
    String getOriginalTitle();

    String getTranslator();

    /** Read for one book only ({@code findBookDtoById}); the shelves do not carry it. */
    VocabularyProfile getVocabulary();

    /** The shelves carry it too: a reader picks British or American, Brazilian or European, from the whole shelf. */
    EditionSpelling getSpelling();

    /** Read for one book only, like the spelling it speaks of. */
    Boolean getSpellingUpdated();
}
