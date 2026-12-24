package com.almonium.learning.book.cron;

import com.almonium.learning.book.service.BookTextCopies;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Keeps a page of every published book, so that one nobody has opened yet also opens when Studio is away. Production
 * only: elsewhere a page is kept once somebody opens it. The whole library takes about three hours, then one check
 * a day for each book.
 */
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.books.keep-every-text", havingValue = "true")
public class BookTextCopyTask {
    private final BookTextCopies copies;

    @Scheduled(initialDelayString = "PT2M", fixedDelayString = "PT20S")
    public void tick() {
        copies.fillOne();
    }
}
