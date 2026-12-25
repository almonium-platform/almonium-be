package com.almonium.learning.book.repository;

import com.almonium.learning.book.model.entity.UserBookImport;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface UserBookImportRepository extends JpaRepository<UserBookImport, UUID> {
    long countByUserId(UUID userId);

    List<UserBookImport> findByUserIdOrderByCreatedAtDesc(UUID userId);

    Optional<UserBookImport> findByIdAndUserId(UUID id, UUID userId);

    /** Only this column, so a page being read never writes over what the processor reports meanwhile. */
    @Modifying
    @Query("update UserBookImport b set b.readingPercentage = :percentage where b.id = :id and b.user.id = :userId")
    int saveReadingPercentage(UUID id, UUID userId, int percentage);
}
