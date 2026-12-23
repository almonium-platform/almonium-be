package com.almonium.analyzer.analyzer.service;

import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog;
import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog.AnsweredBy;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.catalog.service.SearchRequester;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Writes one Discover lookup to the log the /ops languages pulse reads. A failed write is logged and dropped: the
 * visitor's word sheet never waits on, or fails because of, the bookkeeping.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DiscoverLookupRecorder {
    private static final Pattern AUTOMATION = Pattern.compile(
            "bot\\b|crawler|spider|headlesschrome|uptimerobot|healthcheck|synthetic-monitor", Pattern.CASE_INSENSITIVE);

    private final DiscoverLookupLog lookupLog;
    private final CurrentMember currentMember;
    private final SearchRequester searchRequester;
    private final Clock clock;

    public void record(
            String entry, Language language, Language translationLanguage, AnsweredBy answeredBy, LexiconMiss miss) {
        try {
            if (!(RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes)) {
                return;
            }
            String agent = attributes.getRequest().getHeader("User-Agent");
            if (agent != null && AUTOMATION.matcher(agent).find()) {
                return;
            }
            UUID member = currentMember.id().orElse(null);
            lookupLog.log(
                    entry,
                    language,
                    translationLanguage,
                    answeredBy,
                    miss,
                    searchRequester.of(member),
                    Instant.now(clock));
        } catch (RuntimeException exception) {
            log.warn("Discover lookup not logged: {}", exception.getClass().getSimpleName());
        }
    }
}
