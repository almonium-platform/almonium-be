package com.almonium.learning.book.model.entity;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.user.core.model.entity.Learner;
import com.almonium.util.uuid.UuidV7;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
@EqualsAndHashCode(of = {"id"})
@EntityListeners(AuditingEntityListener.class)
@Table(
        name = "learner_book_progress",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"book_id", "learner_id"})})
public class LearnerBookProgress {
    @Id
    @UuidV7
    UUID id;

    @ManyToOne
    @JoinColumn(name = "book_id", referencedColumnName = "id")
    Book book;

    @ManyToOne
    @JoinColumn(name = "learner_id", referencedColumnName = "id")
    Learner learner;

    int progressPercentage;

    /** The chapter being read, as the processor numbers it; null until a reader sends it. */
    Integer currentChapter;

    @CreatedDate
    Instant startedAt;

    Instant lastReadAt;
    boolean onShelf;
    Instant finishedAt;
    /** Only this timestamp is cleared by history controls. */
    Instant openedAt;
    /** A removal or completion starts qualification afresh. */
    Instant visitedAt;

    public int open(Instant now) {
        boolean returning = visitedAt != null && !now.isBefore(visitedAt.plusSeconds(60));
        openedAt = now;
        visitedAt = now;
        return returning ? 15 : 180;
    }

    public void finish(Instant now) {
        if (finishedAt == null) finishedAt = now;
        onShelf = false;
        visitedAt = null;
        progressPercentage = 100;
    }

    public void resetPlace() {
        progressPercentage = 0;
        currentChapter = null;
    }

    public LearnerBookProgress(Learner learner, Book book, int progressPercentage) {
        this.learner = learner;
        this.book = book;
        this.progressPercentage = progressPercentage;
    }
}
