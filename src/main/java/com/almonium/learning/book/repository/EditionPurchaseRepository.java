package com.almonium.learning.book.repository;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.EditionPurchase;
import com.almonium.learning.book.model.enums.EditionPurchaseStatus;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EditionPurchaseRepository extends JpaRepository<EditionPurchase, UUID> {
    boolean existsByUserIdAndBookIdAndLanguageAndStatusIn(
            UUID userId, UUID bookId, Language language, Collection<EditionPurchaseStatus> statuses);

    /** Whether the reader paid for this same edition earlier than a given payment: the later one is a double. */
    boolean existsByUserIdAndBookIdAndLanguageAndStatusInAndPaidAtBefore(
            UUID userId, UUID bookId, Language language, Collection<EditionPurchaseStatus> statuses, Instant paidAt);

    /** Whether this account has paid for an edition before, whatever became of it. */
    boolean existsByUserIdAndPaidAtIsNotNull(UUID userId);

    boolean existsByBookIdAndLanguageAndStatus(UUID bookId, Language language, EditionPurchaseStatus status);

    List<EditionPurchase> findByBookIdAndLanguageAndStatus(
            UUID bookId, Language language, EditionPurchaseStatus status);

    @Query("select purchase.id from EditionPurchase purchase where purchase.status = :status order by purchase.paidAt")
    List<UUID> findIdsByStatus(@Param("status") EditionPurchaseStatus status);

    /**
     * Held until the transaction ends. Both application slots run the follow-up task during a release, and two
     * readers may pay for the same book and language; one lock for all of it keeps a pair from getting two jobs.
     */
    @Query(value = "select 1 from pg_advisory_xact_lock(4920261226)", nativeQuery = true)
    int lockFollowUp();
}
