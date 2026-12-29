package com.almonium.learning.book.model.entity;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

class BookSampleTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void aFirstChapterSaysNothingOfACollection() {
        assertThat(mapper.readTree(mapper.writeValueAsString(new BookSample(1, 21, 2))))
                .isEqualTo(mapper.readTree("{\"chapters\":1,\"of\":21,\"next\":2}"));
    }

    @Test
    void aStoryOutOfACollectionSaysItIsOneAndIsReadBack() {
        String json = "{\"chapters\":1,\"of\":8,\"next\":3,\"oneStory\":true}";
        BookSample story = mapper.readValue(json, BookSample.class);

        assertThat(story.isOfACollection()).isTrue();
        assertThat(mapper.readTree(mapper.writeValueAsString(story))).isEqualTo(mapper.readTree(json));
        assertThat(mapper.readValue("{\"chapters\":1,\"of\":21,\"next\":2}", BookSample.class)
                        .isOfACollection())
                .isFalse();
    }
}
