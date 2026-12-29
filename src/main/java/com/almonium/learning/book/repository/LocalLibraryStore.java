package com.almonium.learning.book.repository;

import com.almonium.learning.book.library.LibraryRead.Matches;
import com.almonium.learning.book.library.LibraryRead.Shelf;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Apply a complete published revision without deleting books referenced by local accounts. */
@Repository
@Profile("local")
@RequiredArgsConstructor
public class LocalLibraryStore {
    private final JdbcTemplate jdbc;

    public void replace(Shelf shelf) {
        jdbc.update("""
            insert into book select * from json_populate_recordset(null::book, ?::json)
            on conflict (id) do update set
                title=excluded.title, author=excluded.author, publication_year=excluded.publication_year,
                language=excluded.language, word_count=excluded.word_count, original_book_id=excluded.original_book_id,
                translator=excluded.translator, edition_slug=excluded.edition_slug, work_slug=excluded.work_slug,
                source_hash=excluded.source_hash, cover_url=excluded.cover_url, original_language=excluded.original_language,
                cefr_level=excluded.cefr_level, edition_type=excluded.edition_type, description=excluded.description,
                withdrawn_at=excluded.withdrawn_at, edition_note=excluded.edition_note, chapter_count=excluded.chapter_count,
                adapts_to=excluded.adapts_to, literary_register=excluded.literary_register,
                level_provisional=excluded.level_provisional, vocabulary=excluded.vocabulary,
                spelling=excluded.spelling, spelling_updated=excluded.spelling_updated, outline=excluded.outline,
                sample=excluded.sample
            """, shelf.editions());
        jdbc.update("""
            update book set withdrawn_at=now() where withdrawn_at is null and id not in
              (select id from json_to_recordset(?::json) as current_books(id uuid))
            """, shelf.editions());
        jdbc.update("delete from book_pitch");
        jdbc.update(
                "insert into book_pitch select * from json_populate_recordset(null::book_pitch, ?::json)",
                shelf.pitches());
        jdbc.update("delete from book_subjects");
        jdbc.update(
                "insert into book_subjects select * from json_populate_recordset(null::book_subjects, ?::json)",
                shelf.subjects());
        jdbc.update("delete from author_profile");
        jdbc.update("""
            insert into author_profile(person,name,dates,biography,guide,photo,file_name,credit)
            select person,name,dates,biography,guide,photo,file_name,credit
            from json_populate_recordset(null::author_profile, ?::json)
            """, shelf.authors());
        jdbc.update("delete from work_rights_block");
        jdbc.update(
                "insert into work_rights_block select * from json_populate_recordset(null::work_rights_block, ?::json)",
                shelf.blocks());
        jdbc.update("delete from catalog_source_shape");
        jdbc.update(
                "insert into catalog_source_shape select * from json_populate_recordset(null::catalog_source_shape, ?::json)",
                shelf.shapes());
        jdbc.update("update catalog_work set work_slug=null where work_slug is not null");
        works(shelf.works());
    }

    public void remember(Matches matches, UUID requested) {
        works(matches.works());
        if (requested != null) jdbc.update("delete from catalog_text_source where catalog_work_id=?", requested);
        jdbc.update("""
            insert into catalog_text_source select * from json_populate_recordset(null::catalog_text_source, ?::json)
            on conflict (id) do update set catalog_work_id=excluded.catalog_work_id, kind=excluded.kind,
                language=excluded.language, reference=excluded.reference, label=excluded.label,
                translation=excluded.translation, translators=excluded.translators, edition=excluded.edition
            """, matches.sources());
    }

    private void works(String json) {
        jdbc.update("""
            insert into catalog_work select * from json_populate_recordset(null::catalog_work, ?::json)
            on conflict (id) do update set wikidata_id=excluded.wikidata_id, gutenberg_id=excluded.gutenberg_id,
                title=excluded.title, original_title=excluded.original_title, original_language=excluded.original_language,
                publication_year=excluded.publication_year, author_display=excluded.author_display, authors=excluded.authors,
                popularity=excluded.popularity, work_slug=excluded.work_slug, production_status=excluded.production_status,
                production_free_from=excluded.production_free_from, updated_at=excluded.updated_at, publisher=excluded.publisher,
                literary=excluded.literary, series_wikidata_id=excluded.series_wikidata_id, series_title=excluded.series_title,
                series_position=excluded.series_position, found_publication_year=excluded.found_publication_year
            """, json);
    }
}
