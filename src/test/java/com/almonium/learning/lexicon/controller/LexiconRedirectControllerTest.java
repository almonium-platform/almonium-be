package com.almonium.learning.lexicon.controller;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.lexicon.controller.open.LexiconRedirectController;
import java.net.URI;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class LexiconRedirectControllerTest {
    final LexiconRedirectController controller = new LexiconRedirectController("https://lexicon.example.test/v1/");

    @Test
    void aClipIsFetchedFromTheDictionaryService() {
        UUID clip = UUID.fromString("0b7c1b6e-9d8d-4c2a-8a55-5e2f3c1d9a10");

        ResponseEntity<Void> answer = controller.clip(clip);

        assertThat(answer.getStatusCode()).isEqualTo(HttpStatus.FOUND);
        assertThat(answer.getHeaders().getLocation())
                .isEqualTo(URI.create("https://lexicon.example.test/v1/public/lexicon/clips/" + clip));
    }

    @Test
    void theSchemaOfAnEntryIsFetchedFromTheDictionaryServiceToo() {
        assertThat(controller.schema().getHeaders().getLocation())
                .isEqualTo(URI.create("https://lexicon.example.test/v1/public/lexicon/schema"));
    }
}
