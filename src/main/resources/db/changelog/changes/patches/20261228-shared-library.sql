-- Discard the disposable staging references before replacing locally allocated IDs.
TRUNCATE learner_book_progress, book_favorite, book_certificate, translation_order,
    translation_job, edition_purchase, rights_override, rights_report, catalog_search,
    want, preparation, book_request, library_suggestion, author_release, book_text_copy,
    work_cover;
UPDATE card SET source_book_id = NULL WHERE source_book_id IS NOT NULL;

-- Foreign keys cannot reference foreign tables. List the ones removed so
-- unexpected dependencies stop the migration and roll the reset back.
ALTER TABLE catalog_search DROP CONSTRAINT fk_catalog_search_work;
ALTER TABLE preparation DROP CONSTRAINT fk_preparation_work;
ALTER TABLE want DROP CONSTRAINT fk_want_catalog_work;
ALTER TABLE book_favorite DROP CONSTRAINT book_favorite_book_id_fkey;
ALTER TABLE edition_purchase DROP CONSTRAINT edition_purchase_book_fk;
ALTER TABLE book_certificate DROP CONSTRAINT fk_book_certificate_book;
ALTER TABLE book_request DROP CONSTRAINT fk_book_request_published_book;
ALTER TABLE library_suggestion DROP CONSTRAINT fk_library_suggestion_library_book;
ALTER TABLE rights_report DROP CONSTRAINT fk_rights_report_book;
ALTER TABLE translation_job DROP CONSTRAINT fk_translation_job_book;
ALTER TABLE translation_job DROP CONSTRAINT fk_translation_job_published_book;
ALTER TABLE translation_order DROP CONSTRAINT fk_translation_order_fulfilled_book;
ALTER TABLE want DROP CONSTRAINT fk_want_arrived_book;
ALTER TABLE learner_book_progress DROP CONSTRAINT learner_book_progress_book_id_fkey;
ALTER TABLE translation_order DROP CONSTRAINT translation_order_book_id_fkey;

DROP TABLE book, book_pitch, book_subjects, author_profile, catalog_title,
    catalog_text_source, catalog_source_shape, catalog_alias, catalog_work, work_rights_block;

CREATE FOREIGN TABLE book (
    id uuid,
    title character varying(255),
    author character varying(255),
    publication_year integer,
    language character varying(10),
    word_count integer,
    original_book_id uuid,
    translator character varying(255),
    edition_slug character varying(180),
    work_slug character varying(160),
    source_hash character varying(64),
    cover_url character varying(1000),
    original_language character varying(10),
    cefr_level cefr_level,
    edition_type character varying(32),
    description text,
    withdrawn_at timestamp without time zone,
    edition_note character varying(500),
    chapter_count integer,
    adapts_to cefr_level,
    literary_register character varying(32),
    level_provisional boolean,
    vocabulary jsonb,
    spelling character varying(16),
    spelling_updated boolean,
    outline jsonb
) SERVER published_library OPTIONS (schema_name 'public', table_name 'book');

CREATE FOREIGN TABLE catalog_work (
    id uuid,
    wikidata_id character varying(16),
    gutenberg_id integer,
    title character varying(1000),
    original_title character varying(1000),
    original_language character varying(16),
    publication_year integer,
    author_display character varying(1000),
    authors jsonb,
    popularity integer,
    work_slug character varying(180),
    production_status character varying(16),
    production_free_from integer,
    updated_at timestamp with time zone,
    publisher character varying(500),
    literary boolean,
    series_wikidata_id character varying(16),
    series_title character varying(500),
    series_position character varying(32),
    found_publication_year integer
) SERVER published_library OPTIONS (schema_name 'public', table_name 'catalog_work');

CREATE FOREIGN TABLE catalog_title (
    id bigint,
    catalog_work_id uuid,
    text character varying(1000),
    language character varying(16),
    kind character varying(8),
    normalized character varying(1000)
) SERVER published_library OPTIONS (schema_name 'public', table_name 'catalog_title');

CREATE FOREIGN TABLE catalog_alias (
    normalized character varying(200),
    catalog_work_id uuid
) SERVER published_library OPTIONS (schema_name 'public', table_name 'catalog_alias');

CREATE FOREIGN TABLE catalog_text_source (
    id uuid,
    catalog_work_id uuid,
    kind character varying(16),
    language character varying(16),
    reference character varying(1000),
    label character varying(1000),
    translation boolean,
    translators jsonb,
    edition boolean
) SERVER published_library OPTIONS (schema_name 'public', table_name 'catalog_text_source');

CREATE FOREIGN TABLE catalog_source_shape (
    download_url character varying(1000),
    verdict character varying(12),
    checked_at timestamp with time zone
) SERVER published_library OPTIONS (schema_name 'public', table_name 'catalog_source_shape');

CREATE FOREIGN TABLE author_profile (
    person character varying(32),
    biography text,
    guide text,
    photo bytea,
    file_name text,
    credit text
) SERVER published_library OPTIONS (schema_name 'public', table_name 'author_profile');

CREATE FOREIGN TABLE book_pitch (
    work_slug character varying(180),
    language character varying(12),
    hook character varying(160),
    why_read text,
    updated_at timestamp with time zone
) SERVER published_library OPTIONS (schema_name 'public', table_name 'book_pitch');

CREATE FOREIGN TABLE book_subjects (
    work_slug character varying(180),
    scheme character varying(24),
    codes jsonb,
    updated_at timestamp with time zone
) SERVER published_library OPTIONS (schema_name 'public', table_name 'book_subjects');

CREATE FOREIGN TABLE work_rights_block (
    work_slug character varying(180),
    country character varying(2),
    source character varying(16)
) SERVER published_library OPTIONS (schema_name 'public', table_name 'work_rights_block');

CREATE FOREIGN TABLE published_sense_comparison (
    content_hash character varying(64),
    summary text
) SERVER published_library OPTIONS (schema_name 'public', table_name 'sense_comparison');

-- Exercise the mapping inside the same transaction before discarding any data.
SELECT id FROM book LIMIT 1;
SELECT id FROM catalog_work LIMIT 1;
SELECT country FROM work_rights_block LIMIT 1;
