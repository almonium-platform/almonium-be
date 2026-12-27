package com.almonium.learning.lexicon.repository;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Only the reusable answer crosses environments. Requests, quotas and model spend stay local. */
@Repository
@Profile("staging")
@RequiredArgsConstructor
public class PublishedComparisons {
    private final JdbcClient jdbc;

    public Optional<String> summary(String hash) {
        return jdbc.sql("select summary from published_sense_comparison where content_hash = ?")
                .param(hash)
                .query(String.class)
                .optional();
    }
}
