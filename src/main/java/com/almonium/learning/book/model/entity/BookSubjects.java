package com.almonium.learning.book.model.entity;

import static lombok.AccessLevel.PRIVATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * What a work is about, in the codes of a published subject list (Thema, EDItEUR's, since 26 December 2026): its
 * genre, the themes it turns on, its form, and where and when it is set. They belong to the work, so every edition
 * carries the same. The Studio asks a model once for all of them and sends them here; the shelf filters by them.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
@EqualsAndHashCode(of = {"workSlug"})
@Table(name = "book_subjects")
public class BookSubjects {
    @Id
    @Column(name = "work_slug", length = 180)
    String workSlug;

    /** The list the codes come from and its version, {@code thema-1.7}. */
    String scheme;

    /** The list's own codes as the Studio sent them, the most telling first. */
    @JdbcTypeCode(SqlTypes.JSON)
    List<String> codes;

    Instant updatedAt;
}
