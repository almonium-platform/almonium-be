package com.almonium.learning.book.service;

import com.almonium.config.properties.CoverProperties;
import com.almonium.learning.book.repository.AuthorStore;
import com.almonium.learning.cover.client.CommonsClient;
import com.almonium.learning.cover.service.CoverLicence;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Profile("!test")
@RequiredArgsConstructor
@Slf4j
public class AuthorPortraits {
    private final AuthorStore store;
    private final CommonsClient commons;
    private final CoverProperties properties;

    @Scheduled(initialDelayString = "PT1M", fixedDelayString = "PT2M")
    void check() {
        String person = store.nextPortrait();
        if (person != null) Thread.startVirtualThread(() -> fetch(person));
    }

    void fetch(String person) {
        try {
            for (var file : commons.portraits(person)) {
                if (file.copyrighted()
                        || CoverLicence.basis(file.hiddenCategories(), properties.getMinYearsSinceDeath())
                                .isEmpty()
                        || !file.pageUrl().startsWith("https://commons.wikimedia.org/wiki/File:")
                        || !(file.imageUrl().startsWith("https://upload.wikimedia.org/")
                                || file.imageUrl().startsWith("https://thumb.wikimedia.org/"))) continue;
                byte[] bytes = commons.download(file.imageUrl());
                if (bytes.length > 2_000_000) continue;
                store.portrait(person, person + (bytes[0] == (byte) 0xff ? ".jpg" : ".png"), file.pageUrl(), bytes);
                return;
            }
            store.noPortrait(person);
        } catch (RuntimeException unavailable) {
            log.warn("Portrait for {} will be retried", person, unavailable);
        }
    }
}
