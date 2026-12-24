package com.almonium.learning.lexicon.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.AppProperties;
import com.almonium.learning.lexicon.controller.open.DictionaryPageController;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.Dictionary.LanguageRevision;
import com.almonium.learning.lexicon.door.Dictionary.PublishedWord;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class DictionaryPagesTest {
    private final Dictionary dictionary = mock(Dictionary.class);
    private final AppProperties app = new AppProperties();
    private final DictionaryIndex index = new DictionaryIndex(dictionary, app);
    private DictionaryPageController pages;
    private static final Instant TIME = Instant.parse("2026-12-01T12:13:14Z");

    @BeforeEach
    void setup() {
        app.setWebDomain("https://almonium.com");
        pages = new DictionaryPageController(
                dictionary, index, new DictionaryPages(app, "https://lexicon.almonium.com/v1"));
    }

    @Test
    void publishesEditsAndWithdrawsWithAnAtomicSnapshot() {
        assertThat(pages.directory().getStatusCode().value()).isEqualTo(503);
        var en = new LanguageRevision("en", "1");
        var fr = new LanguageRevision("fr", "1");
        when(dictionary.sitemapRevisions()).thenReturn(List.of(en, fr));
        when(dictionary.sitemapWords("en", "", DictionaryIndex.BATCH))
                .thenReturn(List.of(new PublishedWord("no", TIME)));
        when(dictionary.sitemapWords("fr", "", DictionaryIndex.BATCH))
                .thenReturn(List.of(new PublishedWord("café noir", TIME)));
        index.refresh();
        assertThat(index.sitemapIndex())
                .contains("/sitemap-books.xml", "/sitemap-dictionary.xml", "/sitemap-dictionary-fr-1.xml");
        assertThat(index.directorySitemap()).contains("/dictionary/fr</loc>");
        assertThat(index.sitemap("fr", 1).orElseThrow())
                .contains("/dictionary/fr/caf%C3%A9%20noir", "<lastmod>" + TIME + "</lastmod>");
        assertThat(pages.directory().getBody()).contains("French", "English");
        assertThat(pages.browse("fr", 1, null).getBody())
                .contains("café noir", "/dictionary/fr/caf%C3%A9%20noir", "/dictionary/fr#word-0", "id=\"word-0\"");
        assertThat(pages.browse("fr", 1, "Café noir").getHeaders().getLocation())
                .hasToString("/dictionary/fr/caf%C3%A9%20noir");
        assertThat(pages.browse("fr", 2, null).getStatusCode().value()).isEqualTo(404);
        when(dictionary.sitemapRevisions()).thenReturn(List.of(en, new LanguageRevision("fr", "2")));
        when(dictionary.sitemapWords("fr", "", DictionaryIndex.BATCH))
                .thenThrow(new ApiIntegrationException("offline"))
                .thenReturn(List.of(new PublishedWord("café noir", TIME.plusSeconds(1))));
        assertThatThrownBy(index::refresh).isInstanceOf(ApiIntegrationException.class);
        assertThat(index.sitemap("fr", 1).orElseThrow()).contains(TIME.toString());
        index.refresh();
        assertThat(index.sitemap("fr", 1).orElseThrow())
                .contains(TIME.plusSeconds(1).toString());
        when(dictionary.sitemapRevisions()).thenReturn(List.of(en));
        index.refresh();
        assertThat(index.sitemapIndex()).doesNotContain("dictionary-fr");
        assertThat(index.sitemap("fr", 1)).isEmpty();
        verify(dictionary).sitemapWords("en", "", DictionaryIndex.BATCH);
    }

    @Test
    void directoryTracksNewLanguagesAndMarksSmallDictionariesWithoutHidingPublishedEntries() {
        var en = new LanguageRevision("en", "1");
        var uk = new LanguageRevision("uk", "1");
        when(dictionary.sitemapRevisions())
                .thenReturn(List.of(en), List.of(en, uk), List.of(en, new LanguageRevision("uk", "2")), List.of(en));
        when(dictionary.sitemapWords("en", "", DictionaryIndex.BATCH))
                .thenReturn(List.of(new PublishedWord("hello", TIME)));
        var words = IntStream.rangeClosed(1, 1000)
                .mapToObj(n -> new PublishedWord("слово" + n, TIME))
                .toList();
        when(dictionary.sitemapWords("uk", "", DictionaryIndex.BATCH)).thenReturn(words.subList(0, 999), words);

        index.refresh();
        assertThat(pages.directory().getBody()).doesNotContain("Ukrainian");
        index.refresh();
        assertThat(pages.directory().getBody())
                .containsSubsequence(
                        "Ukrainian",
                        "українська",
                        "999 entries · Early coverage",
                        "English",
                        "1 entry · Early coverage");
        assertThat(index.directorySitemap()).contains("/dictionary/uk</loc>");
        assertThat(index.sitemapIndex()).contains("sitemap-dictionary-uk-1.xml");
        index.refresh();
        assertThat(pages.directory().getBody())
                .contains("1,000 entries</small>")
                .doesNotContain("999 entries");
        index.refresh();
        assertThat(pages.directory().getBody()).doesNotContain("Ukrainian");
        assertThat(index.sitemapIndex()).doesNotContain("sitemap-dictionary-uk");
    }

    @Test
    void splitsByCursorAndKeepsHeadwordPathsSafe() {
        var batch = IntStream.rangeClosed(1, DictionaryIndex.BATCH)
                .mapToObj(n -> new PublishedWord("word" + n, TIME))
                .toList();
        when(dictionary.sitemapRevisions()).thenReturn(List.of(new LanguageRevision("en", "1")));
        when(dictionary.sitemapWords("en", "", DictionaryIndex.BATCH)).thenReturn(batch);
        when(dictionary.sitemapWords("en", "word" + DictionaryIndex.BATCH, DictionaryIndex.BATCH))
                .thenReturn(List.of(new PublishedWord("you & I", TIME), new PublishedWord("..", TIME)));
        index.refresh();
        assertThat(index.sitemapIndex()).contains("dictionary-en-2.xml").doesNotContain("dictionary-en-3.xml");
        assertThat(index.sitemap("en", 2).orElseThrow())
                .contains("you%20%26%20I")
                .doesNotContain("/..");
        assertThat(pages.browse("en", 1, null).getBody()).contains("/dictionary/en?page=84#word-10000");
        assertThat(pages.browse("en", 84, null).getBody()).contains("id=\"word-10000\"");
        assertThat(index.sitemap("en", 0)).isEmpty();
        assertThat(index.sitemap("en", 3)).isEmpty();
    }

    @Test
    void rendersEscapedHtmlWithoutJavascriptOrLookupSideEffects() {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"no","lexemes":[{"homographNo":1,"lemma":"no","pos":"INTJ","forms":[{"form":"noes"}],
             "pronunciations":[{"rank":1,"variety":"en-GB","phonemic":"/nəʊ/","clips":[{"durationMs":900,"id":"12345678-1234-4321-8765-123456789abc"}]}],
             "senses":[{"position":1,"definition":"A <negative> answer","examples":[{"text":"No, thanks!"}],"collocations":["say no"]}],
             "relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", "no")).thenReturn(Optional.of(entry));
        assertThat(pages.entry("en", "no").getBody())
                .contains(
                        "https://almonium.com/dictionary/en/no",
                        ">no</h1>",
                        "A &lt;negative&gt; answer",
                        "No, thanks!",
                        "say no",
                        "noes",
                        "/nəʊ/",
                        "https://lexicon.almonium.com/v1/public/lexicon/clips/12345678-1234-4321-8765-123456789abc",
                        "/discover/en?text=no");
        assertThat(pages.entry("en", "noes").getStatusCode().value()).isEqualTo(404);
        verify(dictionary).publishedEntry("en", "no");
        verify(dictionary).publishedEntry("en", "noes");
        verifyNoMoreInteractions(dictionary);
    }
}
