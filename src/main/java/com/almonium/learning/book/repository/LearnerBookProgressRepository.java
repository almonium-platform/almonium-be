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

    @Modifying
    @Query("delete from LearnerBookProgress p where p.book.id = :bookId and p.learner.user.id = :userId")
    int deleteByUserIdAndBookId(UUID userId, UUID bookId);

    @Query("select p from LearnerBookProgress p where p.book.id = :bookId and p.learner.user.id = :userId")
    Optional<LearnerBookProgress> findByUserIdAndBookId(UUID userId, UUID bookId);

    long countByLearnerIdAndProgressPercentageGreaterThanEqual(UUID learnerId, int progressPercentage);
}
