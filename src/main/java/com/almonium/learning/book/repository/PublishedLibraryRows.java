package com.almonium.learning.book.repository;

import com.almonium.learning.book.library.LibraryRead.Shelf;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** The publisher's allowlist. Never serialize a whole table row or accept SQL or table names from a client. */
@Repository
@Profile("prod")
@RequiredArgsConstructor
public class PublishedLibraryRows {
    private final JdbcClient jdbc;

    private static final String WORKS = """
        select coalesce(json_agg(w order by id)::text, '[]') from (
            select id, wikidata_id, gutenberg_id, title, original_title, original_language, publication_year,
                   author_display, authors, popularity, work_slug, production_status, production_free_from,
                   updated_at, publisher, literary, series_wikidata_id, series_title, series_position,
                   found_publication_year
              from catalog_work where id in (select id from chosen)
                 or series_wikidata_id in (select series_wikidata_id from chosen where series_wikidata_id is not null)
        ) w
        """;

    public Shelf shelf(List<String> curated) {
        return new Shelf(
                jdbc.sql("""
                    select coalesce(json_agg(b order by id)::text, '[]') from (
                        select id, title, author, publication_year, language, word_count, original_book_id, translator,
                               edition_slug, work_slug, source_hash, cover_url, original_language, cefr_level,
                               edition_type, description, withdrawn_at, edition_note, chapter_count, adapts_to,
                               literary_register, level_provisional, vocabulary, spelling, spelling_updated, outline,
                               sample
                          from book
                    ) b
                    """).query(String.class).single(),
                jdbc.sql("""
                    select coalesce(json_agg(p order by work_slug,language)::text, '[]')
                    from (select work_slug,language,hook,why_read,updated_at from book_pitch) p
                    """).query(String.class).single(),
                jdbc.sql("""
                    select coalesce(json_agg(s order by work_slug,scheme)::text, '[]')
                    from (select work_slug,scheme,codes,updated_at from book_subjects) s
                    """).query(String.class).single(),
                jdbc.sql("""
                    select coalesce(json_agg(b order by work_slug,country)::text, '[]')
                    from (select work_slug,country,source from work_rights_block) b
                    """).query(String.class).single(),
                jdbc.sql("""
                    select coalesce(json_agg(a order by person)::text, '[]')
                    from (select person,name,dates,biography,guide,photo,file_name,credit from author_profile) a
                    """).query(String.class).single(),
                jdbc.sql("""
                    select coalesce(json_agg(s order by download_url)::text, '[]')
                    from (select download_url,verdict,checked_at from catalog_source_shape) s
                    """).query(String.class).single(),
                jdbc.sql("""
                    with chosen as (select id,series_wikidata_id from catalog_work
                        where work_slug is not null or wikidata_id in (:curated))
                    """ + WORKS)
                        .param("curated", curated)
                        .query(String.class)
                        .single());
    }

    public String works(List<UUID> ids) {
        if (ids.isEmpty()) return "[]";
        return jdbc.sql("""
            with chosen as (select id,series_wikidata_id from catalog_work where id in (:ids))
            """ + WORKS).param("ids", ids).query(String.class).single();
    }

    public String sources(List<UUID> ids) {
        if (ids.isEmpty()) return "[]";
        return jdbc.sql("""
            select coalesce(json_agg(s order by id)::text, '[]') from (
                select id,catalog_work_id,kind,language,reference,label,translation,translators,edition
                from catalog_text_source where catalog_work_id in (:ids)
            ) s
            """).param("ids", ids).query(String.class).single();
    }
}
