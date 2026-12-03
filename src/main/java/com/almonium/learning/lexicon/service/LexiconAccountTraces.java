package com.almonium.learning.lexicon.service;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * What the dictionary keeps of an account: who reported an entry and who asked for a comparison of two senses. The
 * dictionary may be shared by environments with accounts of their own, so those ids are plain values and no foreign
 * key clears them when the account goes; this does. The reports and comparisons stay, as they did under the keys.
 */
@Service
@RequiredArgsConstructor
public class LexiconAccountTraces {
    private final NamedParameterJdbcTemplate jdbc;

    @Transactional
    public void forget(UUID userId) {
        MapSqlParameterSource user = new MapSqlParameterSource("user", userId);
        jdbc.update("update lexicon.entry_report set reporter_id = null where reporter_id = :user", user);
        jdbc.update("update lexicon.sense_comparison set requested_by = null where requested_by = :user", user);
    }
}
