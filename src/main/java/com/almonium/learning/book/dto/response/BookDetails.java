package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.enums.EditionSpelling;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookDetails {
    UUID id;
    String editionSlug;
    String workSlug;
    boolean hasSummary;
    /** Where this edition's guide is read, in the edition's language; null without one. */
    String summaryPath;

    String title;
    String author;
    String description;
    /** One line that sells the book, in the interface language; null where the work has no pitch. */
    String hook;

    /**
     * What the book is about and why it is worth reading, in the interface language. Shown in place of the
     * description, which is in the book's language; null where the work has no pitch.
     */
    String whyRead;

    Integer publicationYear;
    String coverUrl;
    Integer wordCount;
    /** How large a vocabulary the text asks for; null until the processor has counted it. */
    VocabularyProfile vocabulary;

    /** British, American or both, for an English text; null when it cannot be said. */
    EditionSpelling spelling;

    /** The spelling is not the printing's: it was brought to today's, in the author's English, and no word changed. */
    boolean spellingUpdated;

    Language language;
    CEFR cefrLevel;
    /** Nobody has judged the level yet: the text went to the shelf as it arrived, and {@code cefrLevel} is a stand-in. */
    boolean levelProvisional;
    /**
     * For a text nobody has checked yet: the library it was fetched from and when, so the reader can be told plainly
     * (W22). Both null once the book is checked, and for a book that did not arrive that way.
     */
    String arrivedFrom;

    Instant arrivedAt;

    /** The work's adaptation floor, as the processor found it; null until a level is reached. */
    CEFR adaptsTo;

    String editionType;
    String literaryRegister;
    Integer progressPercentage;
    /** The piece the reader is in, for a link; {@code place} is what they are told. */
    Integer currentChapter;

    Integer chapterCount;
    ChapterPlace place;
    /** This level holds only the first chapter; null for a whole edition. */
    BookSample sample;

    Boolean hasTranslation;
    Boolean hasParallelTranslation;
    Boolean isTranslation;
    List<BookLanguageVariant> languageVariants;
    boolean favorite;
    boolean onShelf;
    Language originalLanguage;
    UUID originalId;
    String originalTitle;
    String translator;
}
