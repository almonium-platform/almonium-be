package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.config.GoogleCloudTestConfig;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.book.dto.response.AuthorCandidate;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.AuthorStore;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Import(GoogleCloudTestConfig.class)
@ImportTestcontainers(PostgresContainer.class)
@Transactional
class AuthorLibraryTest {
    @Autowired
    AuthorStore store;

    @Autowired
    AuthorProfiles profiles;

    @Autowired
    AuthorFollows follows;

    @Autowired
    JdbcClient jdbc;

    @Autowired
    EntityManager entities;

    @Test
    void aNewWriterAppearsAtOnceThenGetsOneIntroductionAndOneAlertForTheNextTitle() {
        var reader = UUID.randomUUID();
        jdbc.sql(
                        "insert into user_core(id,email,email_verified,username,registered,setup_step) values (?, 'test@example.org',true,'test',now(),'COMPLETED')")
                .param(reader)
                .update();
        jdbc.sql("insert into profile(id,last_login,book_email_notifications) values (?,now(),false)")
                .param(reader)
                .update();
        jdbc.sql("""
             insert into book(id,title,author,publication_year,language,word_count,edition_slug,work_slug,source_hash,original_language,cefr_level,edition_type)
             values (?, 'Debut','Writer',1850,'EN',5000,'debut-en','debut',repeat('c',64),'EN','B1','original')
             """).param(UUID.randomUUID()).update();
        for (String work : List.of("debut", "later")) {
            jdbc.sql("""
                insert into catalog_work(id,title,production_status,updated_at,work_slug,authors)
                values (?,?,'FREE',now(),?,'[{"name":"Writer","wikidataId":"Q123","birthYear":1800,"deathYear":1878,"diedForFrance":false,"repressed":false}]')
                """).params(UUID.randomUUID(), work, work).update();
        }
        assertThat(writer().guide()).isEmpty();
        assertThat(profiles.next()).isEqualTo(new AuthorCandidate("Q123", "Writer", "1800–1878"));
        profiles.keep("Q123", "Biography", "Reading tip");
        assertThat(writer().guide()).isEqualTo("Reading tip");
        assertThat(profiles.next()).isNull();
        follows.follow(reader, "Q123");
        var book = new Book();
        book.setId(UUID.randomUUID());
        book.setTitle("Later");
        book.setAuthor("Writer");
        book.setEditionSlug("later-en");
        book.setWorkSlug("later");
        follows.published(new AuthorFollows.NewOriginal(book));
        follows.published(new AuthorFollows.NewOriginal(book));
        entities.flush();
        assertThat(jdbc.sql("select action_path from notification where recipient_id=?")
                        .param(reader)
                        .query(String.class)
                        .list())
                .containsExactly("/books/later-en");
    }

    private LibraryDirectory.Author writer() {
        return profiles.visible().authors().stream()
                .filter(author -> "Q123".equals(author.wikidataId()))
                .findFirst()
                .orElseThrow();
    }

    @Test
    void onlyOneWorkerClaimsTheWriterAndOneAnswerSurvivesRetries() {
        var person = new AuthorCandidate("Q123", "Writer", "1800–1878");
        var ids = List.of(person.wikidataId());
        store.register(person);
        assertThat(store.lease(ids)).isEqualTo(person);
        assertThat(store.lease(ids)).isNull();
        profiles.keep("Q123", "Biography", "Guide");
        profiles.keep("Q123", "Retry", "Retry");
        assertThat(store.lease(ids)).isNull();
        assertThat(store.nextPortrait()).isEqualTo("Q123");
        store.portrait("Q123", "Q123.png", "source", new byte[] {1, 2});
        assertThat(profiles.portrait("Q123.png")).containsExactly(1, 2);
        assertThat(store.profiles())
                .contains(new AuthorStore.Profile("Q123", "Biography", "Guide", "Q123.png", "source"));
    }

    @Test
    void privateFollowsAreIdempotentAndCoauthorsProduceOneDeliveryPerWork() {
        var reader = UUID.randomUUID();
        jdbc.sql(
                        "insert into user_core(id,email,email_verified,username,registered,setup_step) values (?, 'reader@example.org',true,'reader',now(),'COMPLETED')")
                .param(reader)
                .update();
        assertThatThrownBy(() -> follows.follow(reader, "Q0")).isInstanceOf(EntityNotFoundException.class);
        store.follow(reader, "Q1");
        store.follow(reader, "Q1");
        store.follow(reader, "Q2");
        follows.unfollow(UUID.randomUUID(), "Q1");
        assertThat(follows.following(reader)).containsExactly("Q1", "Q2");
        assertThat(store.followers(List.of("Q1", "Q2"))).containsExactly(reader);
        assertThat(store.firstRelease("story", UUID.randomUUID())).isTrue();
        assertThat(store.firstRelease("story", UUID.randomUUID())).isFalse();
        follows.unfollow(reader, "Q1");
        assertThat(follows.following(reader)).containsExactly("Q2");
    }
}
