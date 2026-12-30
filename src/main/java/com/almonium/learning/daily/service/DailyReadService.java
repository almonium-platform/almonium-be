package com.almonium.learning.daily.service;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.daily.dto.DailyRead.*;
import com.almonium.learning.daily.repository.DailyReadStore;
import com.almonium.user.core.model.entity.User;
import jakarta.persistence.EntityNotFoundException;
import java.time.*;
import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
@RequiredArgsConstructor
@SkipLogging
public class DailyReadService {
    private static final int PAGE_SIZE = 15;
    private final LearnerFinder learners;
    private final DailyReadStore store;
    private final DailyReadWriter writer;

    private LocalDate today(int offsetMinutes) {
        return LocalDate.now(ZoneOffset.ofTotalSeconds(offsetMinutes * 60));
    }

    public Shelf shelf(User user, Language language, int offset) {
        var learner = learners.findActiveLearner(user, language);
        UUID owner = user.getId();
        LocalDate day = today(offset);
        return new Shelf(
                day,
                Objects.requireNonNullElse(learner.getSelfReportedLevel(), CEFR.B1),
                store.interests(owner),
                store.queue(owner, language).size(),
                store.find(owner, language, day, null).orElse(null));
    }

    public Issue open(User user, Language language, UUID id) {
        return store.find(user.getId(), language, null, id).orElseThrow(EntityNotFoundException::new);
    }

    public History history(User user, Language language, boolean saved, LocalDate before) {
        var items = store.history(
                user.getId(), language, saved, before == null ? LocalDate.of(9999, 12, 31) : before, PAGE_SIZE + 1);
        return new History(items.stream().limit(PAGE_SIZE).toList(), items.size() > PAGE_SIZE);
    }

    public void bookmark(User user, Language language, UUID id, boolean saved) {
        if (!store.bookmark(user.getId(), language, id, saved)) throw new EntityNotFoundException();
    }

    public Issue create(User user, Language language, int offset, boolean queue) {
        Shelf shelf = shelf(user, language, offset);
        if (shelf.today() != null) return shelf.today();
        UUID owner = user.getId();
        UUID id = UUID.randomUUID();
        var attempt = store.claim(id, owner, language, shelf.day());
        if (attempt.isEmpty()) {
            var ready = store.find(owner, language, shelf.day(), null);
            if (ready.isPresent()) return ready.get();
            if (store.exhausted(owner, language, shelf.day())) {
                throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Try again tomorrow.");
            }
            throw busy();
        }
        try {
            var previous = store.history(owner, language, false, shelf.day(), 5).stream()
                    .map(Summary::title)
                    .toList();
            var passage = writer.write(
                    id,
                    owner + "/" + shelf.day() + "/" + attempt.get(),
                    language,
                    shelf.level(),
                    shelf.interests(),
                    queue ? store.queue(owner, language) : List.of(),
                    queue,
                    previous);
            if (!store.publish(id, passage)) throw busy();
            return new Issue(id, shelf.day(), false, passage);
        } catch (ApiIntegrationException e) {
            store.release(id);
            log.warn("Daily Read provider unavailable for {}", language, e);
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Daily Read is temporarily unavailable.");
        } catch (RuntimeException e) {
            store.release(id);
            throw e;
        }
    }

    private ResponseStatusException busy() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "Your story is still being written.");
    }
}
