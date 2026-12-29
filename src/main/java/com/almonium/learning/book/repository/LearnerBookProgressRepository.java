package com.almonium.learning.book.repository;

import com.almonium.learning.book.model.entity.LearnerBookProgress;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface LearnerBookProgressRepository extends JpaRepository<LearnerBookProgress, UUID> {

    /** A book that held its first chapter alone is whole now: the same place is a smaller part of it. */
    @Modifying(flushAutomatically = true)
    @Query("""
            update LearnerBookProgress p
            set p.progressPercentage = cast(floor(p.progressPercentage * :before * 1.0 / :now) as integer)
            where p.book.id = :bookId
            """)
    int rescale(UUID bookId, int before, int now);

    /** A book that held one story of a collection is whole now: a reader of that story is at the book's beginning. */
    @Modifying(flushAutomatically = true)
    @Query(
            "update LearnerBookProgress p set p.progressPercentage = 0, p.currentChapter = null where p.book.id = :bookId")
    int startOver(UUID bookId);

    // Serialize first opens and progress writes even when the progress row does not exist yet.
    @Query(value = "select id from learner where user_id = :userId order by id for update", nativeQuery = true)
    java.util.List<UUID> lockReader(UUID userId);

    @Modifying(flushAutomatically = true)
    @Query(value = """
        update learner_book_progress set opened_at = null where id in (
            select id from learner_book_progress where learner_id = :learnerId and opened_at is not null
            order by opened_at desc, id desc offset 30)
        """, nativeQuery = true)
    int trimRecent(UUID learnerId);

    @Modifying
    @Query(
            "update LearnerBookProgress p set p.openedAt = null where p.learner.id = :learnerId and p.openedAt is not null")
    int clearRecent(UUID learnerId);

    @Query("select p from LearnerBookProgress p where p.book.id = :bookId and p.learner.user.id = :userId")
    Optional<LearnerBookProgress> findByUserIdAndBookId(UUID userId, UUID bookId);

    long countByLearnerIdAndFinishedAtIsNotNull(UUID learnerId);
}
