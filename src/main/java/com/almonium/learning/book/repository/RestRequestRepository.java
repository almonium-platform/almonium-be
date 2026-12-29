package com.almonium.learning.book.repository;

import com.almonium.learning.book.model.entity.RestRequest;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface RestRequestRepository extends JpaRepository<RestRequest, UUID> {
    boolean existsByUserIdAndBookIdAndSettledAtIsNull(UUID userId, UUID bookId);

    void deleteByUserIdAndBookIdAndSettledAtIsNull(UUID userId, UUID bookId);

    List<RestRequest> findByBookIdAndSettledAtIsNull(UUID bookId);

    /** Two taps at once make one request (the unique key), and neither fails. */
    @Modifying
    @Query(value = """
            insert into book_rest_request (id, user_id, book_id, created_at) values (:id, :userId, :bookId, :now)
            on conflict (user_id, book_id) where settled_at is null do nothing
            """, nativeQuery = true)
    void ask(UUID id, UUID userId, UUID bookId, Instant now);

    interface Waiting {
        String getEditionSlug();

        long getReaders();

        Instant getFirstAskedAt();
    }

    /** The first chapters whose rest is wanted, most readers first, ties by who asked first. */
    @Query("""
            select b.editionSlug as editionSlug, count(r) as readers, min(r.createdAt) as firstAskedAt
            from RestRequest r join r.book b
            where r.settledAt is null
            group by b.editionSlug
            order by count(r) desc, min(r.createdAt)
            """)
    List<Waiting> waiting();
}
