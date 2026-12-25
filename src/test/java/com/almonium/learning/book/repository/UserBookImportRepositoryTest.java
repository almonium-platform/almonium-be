package com.almonium.learning.book.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.model.entity.UserBookImport;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.enums.BookImportMetadataStatus;
import com.almonium.learning.book.model.enums.BookImportStatus;
import com.almonium.user.core.model.entity.Learner;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class UserBookImportRepositoryTest {
    @Autowired
    UserBookImportRepository imports;

    @Autowired
    EntityManager entityManager;

    @Test
    @Sql("classpath:db/add-relationships.sql")
    void keepsTheOwnersPlaceBesideTheWordCountsAndTakesNobodyElses() {
        var user = entityManager
                .find(Learner.class, UUID.fromString("01956ce3-1111-7000-8000-000000000001"))
                .getUser();
        var counted =
                new VocabularyProfile(120, 4, 80, 12.5, 3100, null, List.of(new VocabularyProfile.Coverage(1000, 0.8)));
        UserBookImport upload = new UserBookImport();
        upload.setId(UUID.randomUUID());
        upload.setUser(user);
        upload.setTitle("Mine");
        upload.setAuthor("");
        upload.setDescription("");
        upload.setStatus(BookImportStatus.READY);
        upload.setMetadataStatus(BookImportMetadataStatus.CONFIRMED);
        upload.setMetadataProvenance(Map.of());
        upload.setError("");
        upload.setVocabulary(counted);
        upload.setCreatedAt(Instant.now());
        upload.setUpdatedAt(Instant.now());
        imports.saveAndFlush(upload);

        assertThat(imports.saveReadingPercentage(upload.getId(), user.getId(), 40))
                .isEqualTo(1);
        assertThat(imports.saveReadingPercentage(upload.getId(), UUID.randomUUID(), 90))
                .isZero();

        entityManager.clear();
        var stored = imports.findById(upload.getId()).orElseThrow();
        assertThat(stored.getReadingPercentage()).isEqualTo(40);
        assertThat(stored.getVocabulary()).isEqualTo(counted);
    }
}
