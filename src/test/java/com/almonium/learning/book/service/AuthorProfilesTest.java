package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.book.repository.AuthorStore.Profile;
import com.almonium.learning.book.service.LibraryDirectory.Author;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class AuthorProfilesTest {
    @ParameterizedTest
    @ValueSource(
            strings = {
                "Henryk Sienkiewicz (1846–1916) was a Polish novelist.",
                "Henryk Sienkiewicz (1846-1916) was a Polish novelist.",
                "Henryk Sienkiewicz was born in 1846 and died in 1916."
            })
    void showsTheLifeDatesOnce(String biography) {
        assertThat(description("1846–1916", biography)).isEqualTo(biography);
    }

    @Test
    void preservesTheCatalogueDatesWhenTheIntroductionOmitsThem() {
        String biography = "He won the Nobel Prize in 1905.";
        assertThat(description("1846–1916", biography)).isEqualTo("1846–1916 · " + biography);
        assertThat(description("", biography)).isEqualTo(biography);
    }

    private String description(String dates, String biography) {
        var author = new Author("q41502", "Henryk Sienkiewicz", "Q41502", Set.of(), dates, "", null, null, List.of());
        return AuthorProfiles.enrich(author, new Profile("Q41502", biography, "Guide", null, null))
                .description();
    }
}
