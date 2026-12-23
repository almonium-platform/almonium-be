package com.almonium.analyzer.analyzer.repository;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import java.sql.Timestamp;
import java.text.Normalizer;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Every Discover word sheet opened, for the /ops languages pulse: which languages people look words up in and which
 * words the lexicon could not answer. The word is kept lowercased, as the lexicon matches it.
 */
@Repository
@RequiredArgsConstructor
public class DiscoverLookupLog {
    static final int QUERY_LENGTH = 100;

    /** Who answered the sheet: the lexicon, the old translation provider, or nobody. */
    public enum AnsweredBy {
        LEXICON,
        PROVIDER,
        NOTHING
    }

    private final JdbcTemplate jdbc;

    public void log(
            String entry,
            Language language,
            Language translationLanguage,
            AnsweredBy answeredBy,
            LexiconMiss miss,
            String requester,
            Instant at) {
        String query = normalize(entry);
        if (query.isBlank() || query.codePointCount(0, query.length()) > QUERY_LENGTH) {
            return;
        }
        jdbc.update(
                """
                insert into discover_lookup
                    (language, translation_language, query, answered_by, miss_kind, generation, headword, suggestion_indexed, requester, created_at)
                values (?, ?, ?, ?, ?, ?, ?, ?, encode(sha256(convert_to(?, 'UTF8')), 'hex'), ?)
                """,
                language.name(),
                translationLanguage.name(),
                query,
                answeredBy.name(),
                miss == null ? null : miss.kind().name(),
                miss == null || miss.generation() == null
                        ? null
                        : miss.generation().name(),
                miss == null || miss.word() == null ? null : normalize(miss.word()),
                miss == null ? null : miss.suggestionIndexed(),
                requester,
                Timestamp.from(at));
    }

    private static String normalize(String word) {
        return Normalizer.normalize(
                word.replaceAll("(?U)\\s+", " ").strip().toLowerCase(Locale.ROOT), Normalizer.Form.NFC);
    }

    public void archiveBefore(LocalDate cutoff) {
        jdbc.update("""
                insert into discover_demand_archive
                select * from discover_demand_recent where day < ?
                """, cutoff);
        jdbc.update(
                "delete from discover_lookup where created_at < ?",
                Timestamp.from(cutoff.atStartOfDay(ZoneOffset.UTC).toInstant()));
    }
}
