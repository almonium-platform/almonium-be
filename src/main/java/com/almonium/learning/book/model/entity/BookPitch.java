package com.almonium.learning.book.model.entity;

import static lombok.AccessLevel.PRIVATE;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * What a reader is told to make them want a book they have never heard of: one line for the shelf and one paragraph
 * for the book's page. It belongs to the work, so every edition of it shows the same, and it is written in an
 * interface language, not the book's. The Studio writes it, has a second model check its claims, and sends it here.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
@EqualsAndHashCode(of = {"id"})
@Table(name = "book_pitch")
public class BookPitch {
    @EmbeddedId
    Key id;

    /** One line, for a card on the shelf. */
    String hook;

    /** Two or three sentences: what the book is about and why it is worth reading. */
    String whyRead;

    Instant updatedAt;

    @Embeddable
    public record Key(
            @Column(name = "work_slug", length = 180) String workSlug,
            @Column(name = "language", length = 12) String language) {}
}
