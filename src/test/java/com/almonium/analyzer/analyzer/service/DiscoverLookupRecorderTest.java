package com.almonium.analyzer.analyzer.service;

import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog;
import com.almonium.analyzer.analyzer.repository.DiscoverLookupLog.AnsweredBy;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.catalog.service.SearchRequester;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

class DiscoverLookupRecorderTest {
    @Test
    void skipsBackgroundWorkAndDeclaredBotsAndRecordsGuestSheets() {
        var log = mock(DiscoverLookupLog.class);
        var requester = new SearchRequester();
        var recorder = new DiscoverLookupRecorder(
                log, mock(CurrentMember.class), requester, Clock.fixed(Instant.EPOCH, ZoneOffset.UTC));
        Runnable submit = () -> recorder.record("shoe", Language.EN, Language.FR, AnsweredBy.LEXICON, null);
        var previous = RequestContextHolder.getRequestAttributes();
        try {
            RequestContextHolder.resetRequestAttributes();
            submit.run();
            var request = new MockHttpServletRequest();
            request.addHeader("User-Agent", "Googlebot/2.1");
            RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
            submit.run();
            verifyNoInteractions(log);
            request.removeHeader("User-Agent");
            submit.run();
            verify(log)
                    .log("shoe", Language.EN, Language.FR, AnsweredBy.LEXICON, null, requester.of(null), Instant.EPOCH);
        } finally {
            RequestContextHolder.setRequestAttributes(previous);
        }
    }
}
