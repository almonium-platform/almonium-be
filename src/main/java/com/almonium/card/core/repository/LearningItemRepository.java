package com.almonium.card.core.repository;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.learning.review.dto.ReviewBook;
import com.almonium.user.core.model.entity.Learner;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LearningItemRepository extends JpaRepository<LearningItem, UUID> {
    List<LearningItem> findAllByOwner(Learner owner);

    long countByOwner(Learner owner);

    long countBySenseKey(UUID senseKey);

    @Query("select distinct i.senseKey from LearningItem i where i.owner = :owner and i.senseKey in :keys")
    List<UUID> keptSenses(Learner owner, Collection<UUID> keys);

    @Query("""
            select new com.almonium.learning.review.dto.ReviewBook(
              i.sourceBookId, coalesce(b.title, max(i.sourceBookTitle)), b.author, b.workSlug, b.editionSlug,
              count(i), sum(case when i.leech = false and i.dueAt <= :now then 1L else 0L end))
            from LearningItem i left join Book b on b.id = i.sourceBookId
            where i.owner = :owner and i.sourceBookId is not null
            group by i.sourceBookId, b.title, b.author, b.workSlug, b.editionSlug
            order by max(i.createdAt) desc, i.sourceBookId
            """)
    List<ReviewBook> reviewBooks(Learner owner, Instant now);

    @Query("""
            select i from LearningItem i left join fetch i.translations
            where i.owner = :owner and i.sourceBookId = :bookId
            order by i.sourceChapter, i.createdAt, i.id
            """)
    List<LearningItem> bookWords(Learner owner, UUID bookId);

    @Query("""
            select i from LearningItem i where i.owner = :owner and i.sourceBookId = :bookId
            and i.leech = false and i.dueAt <= :now order by i.dueAt, i.id
            """)
    Page<LearningItem> dueFromBook(Learner owner, UUID bookId, Instant now, Pageable page);

    long countByOwnerAndSourceBookId(Learner owner, UUID sourceBookId);

    List<LearningItem> findAllByOwnerAndLanguage(Learner owner, Language language);

    void deleteAllByOwnerAndLanguage(Learner owner, Language language);

    List<LearningItem> findAllByOwnerAndEntryLikeIgnoreCase(Learner owner, String entry);

    Optional<LearningItem> findByIdAndOwnerUserId(UUID id, UUID userId);

    Optional<LearningItem> getByPublicId(UUID id);

    List<LearningItem> findAllByOwnerAndNormalizedFormIn(Learner owner, Collection<String> normalizedForms);

    List<LearningItem> findTop10ByOwnerAndLeechFalseAndDueAtLessThanEqualOrderByDueAtAsc(Learner owner, Instant dueAt);

    List<LearningItem> findAllByOwnerAndLeechFalseAndDueAtLessThanEqualOrderByDueAtAsc(Learner owner, Instant dueAt);

    long countByOwnerAndLeechFalseAndDueAtLessThanEqual(Learner owner, Instant dueAt);

    long countByOwnerAndLeechTrue(Learner owner);

    List<LearningItem> findAllByOwnerAndLeechTrueOrderByUpdatedAtAsc(Learner owner);
}
