package com.almonium.learning.book.repository;

import com.almonium.learning.book.dto.response.AuthorCandidate;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AuthorStore {
    private final JdbcClient jdbc;

    public record Profile(String person, String biography, String guide, String fileName, String credit) {}

    public List<Profile> profiles() {
        return jdbc.sql("select person, biography, guide, file_name, credit from author_profile")
                .query(Profile.class)
                .list();
    }

    public void register(AuthorCandidate author) {
        jdbc.sql("insert into author_profile(person, name, dates) values (?, ?, ?) on conflict do nothing")
                .params(author.wikidataId(), author.name(), author.dates())
                .update();
    }

    public AuthorCandidate lease(List<String> published) {
        if (published.isEmpty()) return null;
        return jdbc.sql("""
                update author_profile set leased_until=now()+interval '1 hour'
                where person=(select person from author_profile
                    where person in (:published) and guide is null and (leased_until is null or leased_until<now())
                    order by leased_until nulls first, person limit 1 for update skip locked)
                returning person as wikidata_id, name, dates
                """)
                .param("published", published)
                .query(AuthorCandidate.class)
                .optional()
                .orElse(null);
    }

    public void introduce(String person, String biography, String guide) {
        jdbc.sql("update author_profile set biography=?, guide=?, leased_until=null where person=? and guide is null")
                .params(biography, guide, person)
                .update();
    }

    public String nextPortrait() {
        return jdbc.sql("""
            update author_profile set next_photo_check=now()+interval '1 hour'
            where person=(select person from author_profile where photo is null and next_photo_check<=now()
            order by next_photo_check limit 1 for update skip locked) returning person
            """).query(String.class).optional().orElse(null);
    }

    public void noPortrait(String person) {
        jdbc.sql("update author_profile set next_photo_check=now()+interval '30 days' where person=?")
                .param(person)
                .update();
    }

    public void portrait(String person, String file, String credit, byte[] bytes) {
        jdbc.sql("update author_profile set file_name=?, credit=?, photo=? where person=?")
                .params(file, credit, bytes, person)
                .update();
    }

    public byte[] portrait(String file) {
        return jdbc.sql("select photo from author_profile where file_name=?")
                .param(file)
                .query((rs, i) -> rs.getBytes(1))
                .optional()
                .orElse(null);
    }

    public List<String> following(UUID user) {
        return jdbc.sql("select person from author_follow where user_id=? order by person")
                .param(user)
                .query(String.class)
                .list();
    }

    public void follow(UUID user, String person) {
        jdbc.sql("insert into author_follow(person,user_id) values (?,?) on conflict do nothing")
                .params(person, user)
                .update();
    }

    public void unfollow(UUID user, String person) {
        jdbc.sql("delete from author_follow where person=? and user_id=?")
                .params(person, user)
                .update();
    }

    public List<UUID> followers(List<String> people) {
        if (people.isEmpty()) return List.of();
        return jdbc.sql("select distinct user_id from author_follow where person in (:people)")
                .param("people", people)
                .query(UUID.class)
                .list();
    }

    /** Include withdrawn editions. A revival, another original or concurrent publish is not a new work. */
    public boolean firstRelease(String work, UUID book) {
        return jdbc.sql("""
            insert into author_release(work_slug)
            select :work where not exists(select 1 from book where work_slug=:work and id<>:book)
            on conflict do nothing
            """).param("work", work).param("book", book).update() == 1;
    }
}
