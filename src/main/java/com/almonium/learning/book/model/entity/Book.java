package com.almonium.learning.book.model.entity;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.enums.EditionSpelling;
import com.almonium.util.uuid.UuidV7;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedEntityGraph;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.dialect.type.PostgreSQLEnumJdbcType;
import org.hibernate.type.SqlTypes;

@Entity
// Shelves use the edition's own fields. A fetch graph with no associations skips the eager originalBook lookup.
@NamedEntityGraph(name = "Book.shelf")
// A withdrawn book is invisible to every catalogue and reader query, including
// the language-variant subselects, but its row stays: learner progress,
// favourites and translation orders reference it and must survive a takedown.
@SQLRestriction("withdrawn_at is null")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
@EqualsAndHashCode(of = {"id"})
public class Book {
    @Id
    @UuidV7
    UUID id;

    String editionSlug;
    String workSlug;
    String sourceHash;

    // Reference to original book (null if this IS the original)
    @ManyToOne
    @JoinColumn(name = "original_book_id")
    Book originalBook;

    String title;
    String author;
    String description;
    int publicationYear;
    String coverUrl;
    int wordCount;

    /** Null until the processor has counted the words of this edition. */
    @JdbcTypeCode(SqlTypes.JSON)
    VocabularyProfile vocabulary;

    /** Null for a text that is neither English nor German, has too few telling words, or has not been counted. */
    @Enumerated(EnumType.STRING)
    EditionSpelling spelling;

    /**
     * The processor brought this original's spelling to today's, in the English its author wrote (a British printing
     * of an American novel put back into American), and changed no word. Readers are told so beside the spelling.
     */
    boolean spellingUpdated;

    /** How many chapters the author wrote; what the shelf's "chapter 3 of 24" counts against. Null before it was sent. */
    Integer chapterCount;

    /** Which pieces make up each of those chapters; null for a book the processor has not sent it for. */
    @JdbcTypeCode(SqlTypes.JSON)
    BookOutline outline;

    /** This level holds only the first chapter of the story; null for a whole edition. */
    @JdbcTypeCode(SqlTypes.JSON)
    BookSample sample;

    @Enumerated(EnumType.STRING)
    Language language;

    @Enumerated(EnumType.STRING)
    Language originalLanguage;

    @Enumerated(EnumType.STRING)
    @JdbcType(PostgreSQLEnumJdbcType.class)
    CEFR cefrLevel;

    /**
     * Nobody has judged the level yet: a reader asked for the text and it went to the shelf as it arrived, filed
     * under the level an unadapted original usually has. Cleared when the processor publishes a judged level.
     */
    boolean levelProvisional;

    /**
     * The lowest level a faithful adaptation of this work has reached both of its gates at, found per book by the
     * processor and never promised in advance; null until a level is reached. The same for every edition of a work.
     */
    @Enumerated(EnumType.STRING)
    @JdbcType(PostgreSQLEnumJdbcType.class)
    CEFR adaptsTo;

    String editionType;
    String literaryRegister;
    String translator;

    /** Editorial's one sentence about this edition, shown under the Edition chips on the book page (G15). */
    @Column(length = 500)
    String editionNote;

    Instant withdrawnAt;

    /** How many pieces the processor serves the book in, which is more than its chapters when a long one was cut. */
    public Integer getPieceCount() {
        return outline == null ? chapterCount : Integer.valueOf(outline.pieceCount());
    }
}
