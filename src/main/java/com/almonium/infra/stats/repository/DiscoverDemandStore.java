package com.almonium.infra.stats.repository;

import com.almonium.infra.stats.dto.DiscoverDemand.Day;
import com.almonium.infra.stats.dto.DiscoverDemand.Expression;
import com.almonium.infra.stats.dto.DiscoverDemand.Filter;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DiscoverDemandStore {
    private final JdbcTemplate jdbc;

    public List<Day> daily(LocalDate since) {
        return jdbc.query(
                """
                select day, language, sum(lookups), sum(misses)
                from discover_demand_daily where day >= ?
                group by day, language order by day, language
                """,
                (row, i) ->
                        new Day(row.getObject(1, LocalDate.class), row.getString(2), row.getLong(3), row.getLong(4)),
                since);
    }

    /** Keep counts for all misses even when the latest lookup succeeded. Never sum daily distinct counts. */
    public List<Expression> ranking(LocalDate since, Filter filter, int pageSize) {
        return jdbc.query(
                """
                with events as (
                    select language, query, requester, created_at, id, answered_by <> 'LEXICON' as missed,
                           case when answered_by = 'LEXICON' then 'SERVED'
                                when generation = 'APPROVED' then 'APPROVED'
                                when generation = 'ON_DEMAND' then 'ON_DEMAND'
                                when miss_kind = 'SHORTENED_OR_MISSPELLED' then 'SPELLING'
                                when miss_kind in ('NAME','FRAGMENT') then miss_kind
                                when suggestion_indexed or miss_kind = 'NOT_WRITTEN' then 'INDEX_ONLY'
                                when miss_kind = 'UNKNOWN' then 'UNKNOWN'
                                else 'UNEXPLAINED' end as outcome
                    from discover_lookup
                    where created_at >= ? and (? = '' or language = ?)
                ), ranked as (
                    select language, query, count(distinct requester) filter (where missed) as requesters,
                           count(*) filter (where missed) as misses,
                           (array_agg(outcome order by created_at desc, id desc))[1] as latest,
                           max(created_at) filter (where missed) as last_miss
                    from events group by language, query
                )
                select language, query, requesters, misses, latest, last_miss
                from ranked where requesters >= ? and (? = 'ALL' or latest = ?)
                order by requesters desc, misses desc, last_miss desc, language, query
                limit ? offset ?
                """,
                (row, i) -> new Expression(
                        row.getString(1),
                        row.getString(2),
                        row.getLong(3),
                        row.getLong(4),
                        row.getString(5),
                        row.getTimestamp(6).toInstant()),
                Timestamp.from(since.atStartOfDay(ZoneOffset.UTC).toInstant()),
                filter.language(),
                filter.language(),
                filter.repeated() ? 2 : 1,
                filter.outcome().name(),
                filter.outcome().name(),
                pageSize + 1,
                (filter.page() - 1) * pageSize);
    }
}
