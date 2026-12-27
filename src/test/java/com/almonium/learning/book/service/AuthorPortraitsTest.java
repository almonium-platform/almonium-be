package com.almonium.learning.book.service;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.config.properties.CoverProperties;
import com.almonium.learning.book.repository.AuthorStore;
import com.almonium.learning.cover.client.CommonsClient;
import com.almonium.learning.cover.client.CommonsClient.CommonsFile;
import java.util.List;
import org.junit.jupiter.api.Test;

class AuthorPortraitsTest {
    private static final String PAGE = "https://commons.wikimedia.org/wiki/File:Portrait.jpg";
    private static final String IMAGE = "https://upload.wikimedia.org/portrait.jpg";
    private final AuthorStore store = mock(AuthorStore.class);
    private final CommonsClient commons = mock(CommonsClient.class);
    private final AuthorPortraits portraits = new AuthorPortraits(store, commons, new CoverProperties());

    @Test
    void storesAnExpiredAnonymousPortraitWithItsSource() {
        when(commons.portraits("Q41502")).thenReturn(List.of(portrait(false)));
        byte[] jpeg = {(byte) 0xff, (byte) 0xd8};
        when(commons.download(IMAGE)).thenReturn(jpeg);
        portraits.fetch("Q41502");
        verify(store).portrait("Q41502", "Q41502.jpg", PAGE, jpeg);
    }

    @Test
    void theCategoryCannotOverrideTheCopyrightFlag() {
        when(commons.portraits("Q41502")).thenReturn(List.of(portrait(true)));
        portraits.fetch("Q41502");
        verify(store).noPortrait("Q41502");
    }

    private CommonsFile portrait(boolean copyrighted) {
        return new CommonsFile(
                "Portrait",
                PAGE,
                IMAGE,
                "image/jpeg",
                400,
                600,
                "Unknown",
                "Public domain",
                copyrighted,
                List.of("PD-anon-expired"),
                "");
    }
}
