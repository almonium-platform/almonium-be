package com.almonium.learning.book.repository;

import com.almonium.learning.book.dto.response.BookText;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/** The book_text_copy table: pages Studio gave us, by edition, or by a pair of editions for a parallel page. */
@Repository
@RequiredArgsConstructor
public class BookTextCopyStore {
    private final NamedParameterJdbcTemplate jdbc;

    /** An empty companion means the edition on its own. */
    public record Key(String edition, String companion) {
        public Key(String edition) {
            this(edition, "");
        }

        public boolean isPair() {
            return !companion.isEmpty();
        }
    }

    public record Copy(BookText text, Instant checkedAt) {}

    public Optional<Copy> find(Key key) {
        return jdbc
                .query(
                        """
                        select html, etag, checked_at from book_text_copy
                        where edition_slug = :edition and companion_slug = :companion
                        """,
                        params(key),
                        (row, index) -> new Copy(
                                new BookText(row.getBytes("html"), row.getString("etag")),
                                row.getTimestamp("checked_at").toInstant()))
                .stream()
                .findFirst();
    }

    /**
     * {@code askedAt} is when Studio was asked, not when it answered: a change in between makes the copy due again.
     * changed_at moves only when the text differs from the one kept, so it dates the text and not the asking.
     */
    public void save(Key key, BookText text, Instant askedAt) {
        jdbc.update(
                """
                insert into book_text_copy (edition_slug, companion_slug, html, etag, checked_at, changed_at)
                values (:edition, :companion, :html, :etag, :asked, :asked)
                on conflict (edition_slug, companion_slug) do update
                set html = excluded.html, etag = excluded.etag, checked_at = excluded.checked_at,
                    changed_at = case when book_text_copy.etag = excluded.etag
                        then book_text_copy.changed_at else excluded.changed_at end
                """,
                params(key)
                        .addValue("html", text.gzipped())
                        .addValue("etag", text.etag())
                        .addValue("asked", Timestamp.from(askedAt)));
    }

    public boolean holds(Key key) {
        return Boolean.TRUE.equals(jdbc.queryForObject("""
                select exists (select 1 from book_text_copy
                where edition_slug = :edition and companion_slug = :companion)
                """, params(key), Boolean.class));
    }

    /** Studio was asked at {@code askedAt} and said the page we hold is the one to keep. */
    public void kept(Key key, Instant askedAt) {
        jdbc.update("""
                update book_text_copy set checked_at = :asked
                where edition_slug = :edition and companion_slug = :companion
                """, params(key).addValue("asked", Timestamp.from(askedAt)));
    }

    /** When the text of each edition on its own last changed, for the editions we keep a page of. */
    public Map<String, Instant> changedAt() {
        Map<String, Instant> changed = new HashMap<>();
        jdbc.query("select edition_slug, changed_at from book_text_copy where companion_slug = ''", row -> {
            changed.put(
                    row.getString("edition_slug"),
                    row.getTimestamp("changed_at").toInstant());
        });
        return changed;
    }

    public void delete(Key key) {
        jdbc.update(
                "delete from book_text_copy where edition_slug = :edition and companion_slug = :companion",
                params(key));
    }

    public void deleteAllOf(String edition) {
        jdbc.update(
                "delete from book_text_copy where edition_slug = :edition or companion_slug = :edition",
                new MapSqlParameterSource("edition", edition));
    }

    /** Every page this edition appears on is due again; says which. */
    public List<Key> markDue(String edition) {
        return jdbc.query(
                """
                update book_text_copy set checked_at = 'epoch'
                where edition_slug = :edition or companion_slug = :edition
                returning edition_slug, companion_slug
                """,
                new MapSqlParameterSource("edition", edition),
                (row, index) -> new Key(row.getString("edition_slug"), row.getString("companion_slug")));
    }

    /** One published book whose page is missing or was last checked before {@code before}; missing ones first. */
    public Optional<Key> nextDue(Instant before) {
        return jdbc
                .query(
                        """
                        select book.edition_slug from book
                        left join book_text_copy copy
                            on copy.edition_slug = book.edition_slug and copy.companion_slug = ''
                        where book.withdrawn_at is null and (copy.edition_slug is null or copy.checked_at < :before)
                        order by copy.edition_slug is not null, random() limit 1
                        """,
                        new MapSqlParameterSource("before", Timestamp.from(before)),
                        (row, index) -> new Key(row.getString("edition_slug")))
                .stream()
                .findFirst();
    }

    private static MapSqlParameterSource params(Key key) {
        return new MapSqlParameterSource("edition", key.edition()).addValue("companion", key.companion());
    }
}
