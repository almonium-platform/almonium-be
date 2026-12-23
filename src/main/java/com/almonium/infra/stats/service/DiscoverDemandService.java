package com.almonium.infra.stats.service;

import com.almonium.infra.stats.dto.DiscoverDemand;
import com.almonium.infra.stats.dto.DiscoverDemand.Filter;
import com.almonium.infra.stats.repository.DiscoverDemandStore;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DiscoverDemandService {
    private static final int PAGE_SIZE = 50;
    private final DiscoverDemandStore store;
    private final Clock clock;

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public DiscoverDemand report(Filter filter) {
        var today = LocalDate.now(clock.withZone(ZoneOffset.UTC));
        var since = today.minusDays(filter.days() - 1);
        var rows = store.ranking(since, filter, PAGE_SIZE);
        return new DiscoverDemand(
                today, store.daily(since), rows.stream().limit(PAGE_SIZE).toList(), rows.size() > PAGE_SIZE);
    }
}
