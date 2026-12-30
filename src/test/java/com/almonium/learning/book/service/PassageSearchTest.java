package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.learning.book.dto.response.BookText;
import jakarta.persistence.EntityNotFoundException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class PassageSearchTest {
    private final BookText page = BookText.of("""
            <section class="chapter"><h2 id="chapter-0">Opening</h2><p>Before dawn.</p></section>
            <section class="chapter"><h2 id="chapter-11">Part V</h2><p>Sea &amp; <i>sky</i>.</p><p>At last.</p></section>
            """.getBytes(StandardCharsets.UTF_8));

    @Test
    void readsThePrintedHeadingAndTextAcrossMarkup() {
        assertThat(PassageSearch.chapterTitle(page, 11, "Sea & sky. At last.")).isEqualTo("Part V");
        assertThat(PassageSearch.chapterTitle(page, 0, "Before dawn.")).isEqualTo("Opening");
    }

    @Test
    void cannotQuoteAnotherChapterOrSupplyWordsTheAuthorNeverWrote() {
        for (var text : new String[] {"Before dawn.", "A made-up sentence.", "Part V"}) {
            assertThatThrownBy(() -> PassageSearch.chapterTitle(page, 11, text))
                    .isInstanceOf(EntityNotFoundException.class);
        }
    }
}
