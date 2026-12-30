package com.almonium.learning.lexicon.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Edition;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Example;
import com.almonium.learning.book.dto.response.BookExamplesResponse.Sense;
import com.almonium.learning.book.service.BookExampleService;
import com.almonium.learning.lexicon.controller.open.DictionaryPageController;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.Dictionary.LanguageRevision;
import com.almonium.learning.lexicon.door.Dictionary.PublishedWord;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class DictionaryPagesTest {
    private final BookExampleService examples = mock(BookExampleService.class);
    private final Dictionary dictionary = mock(Dictionary.class);
    private final AppProperties app = new AppProperties();
    private final DictionaryIndex index = new DictionaryIndex(dictionary, app);
    private DictionaryPageController pages;
    private static final Instant TIME = Instant.parse("2026-12-01T12:13:14Z");

    @BeforeEach
    void setup() {
        app.setWebDomain("https://almonium.com");
        pages = new DictionaryPageController(
                dictionary,
                index,
                new DictionaryPages(app, "https://lexicon.almonium.com/v1", new DictionaryPreview()),
                examples);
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
        assertThat(index.sitemapIndex(undated(1)))
                .contains("/sitemap-books.xml", "/sitemap-dictionary.xml", "/sitemap-dictionary-fr-1.xml");
        // a shelf cut into three files: the first keeps its address, the others are numbered from 2
        assertThat(index.sitemapIndex(undated(3)))
                .contains("/sitemap-books.xml", "/sitemap-books-2.xml", "/sitemap-books-3.xml")
                .doesNotContain("/sitemap-books-1.xml", "/sitemap-books-4.xml");
        assertThat(index.sitemapIndex(undated(1))).doesNotContain("/sitemap-books-");
        // each file is listed with the newest date in it; a file with no dated page is listed without one
        assertThat(index.sitemapIndex(List.of(Optional.empty(), Optional.of(TIME.plusMillis(700)))))
                .contains(
                        "/sitemap-books.xml</loc></sitemap>",
                        "/sitemap-books-2.xml</loc><lastmod>" + TIME + "</lastmod></sitemap>",
                        "/sitemap-dictionary.xml</loc></sitemap>",
                        "/sitemap-dictionary-fr-1.xml</loc><lastmod>" + TIME + "</lastmod></sitemap>");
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
        assertThat(index.sitemapIndex(undated(1)))
                .contains("-fr-1.xml</loc><lastmod>" + TIME.plusSeconds(1) + "</lastmod>");
        when(dictionary.sitemapRevisions()).thenReturn(List.of(en));
        index.refresh();
        assertThat(index.sitemapIndex(undated(1))).doesNotContain("dictionary-fr");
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
        assertThat(index.sitemapIndex(undated(1))).contains("sitemap-dictionary-uk-1.xml");
        index.refresh();
        assertThat(pages.directory().getBody())
                .contains("1,000 entries</small>")
                .doesNotContain("999 entries");
        index.refresh();
        assertThat(pages.directory().getBody()).doesNotContain("Ukrainian");
        assertThat(index.sitemapIndex(undated(1))).doesNotContain("sitemap-dictionary-uk");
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
        assertThat(index.sitemapIndex(undated(1)))
                .contains("dictionary-en-2.xml")
                .doesNotContain("dictionary-en-3.xml");
        assertThat(index.sitemap("en", 2).orElseThrow())
                .contains("you%20%26%20I")
                .doesNotContain("/..");
        assertThat(pages.browse("en", 1, null).getBody()).contains("/dictionary/en?page=84#word-10000");
        assertThat(pages.browse("en", 84, null).getBody()).contains("id=\"word-10000\"");
        assertThat(index.sitemap("en", 0)).isEmpty();
        assertThat(index.sitemap("en", 3)).isEmpty();
    }

    @Test
    void placesEscapedLiteraryPassagesOnlyUnderTheirCurrentSenseAndLinksIntoTheReader() {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"bank","lexemes":[{"homographNo":1,"lemma":"bank","pos":"NOUN","forms":[],
             "pronunciations":[],"senses":[
             {"position":1,"key":"12345678-1234-4321-8765-123456789abc","definition":"money"},
             {"position":2,"key":"12345678-1234-4321-8765-123456789def","definition":"riverside"}],
             "relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", "bank")).thenReturn(Optional.of(entry));
        var novel = new Edition("river-en-original", "A <River>", "A. Writer", CEFR.C1, "original");
        var adapted = new Edition("book-en-b1", "Another book", "Not the adapter", CEFR.B1, "adaptation");
        var translation = new Edition("tale-en", "Tale", "Not the translator", CEFR.B2, "human_translation");
        when(examples.examplesForDictionary("en", "bank"))
                .thenReturn(List.of(
                        new Sense("obsolete", List.of(new Example("Stale quotation", 0, 5, 2, novel))),
                        new Sense(
                                "12345678-1234-4321-8765-123456789def",
                                List.of(
                                        new Example("𝒜 banks & <trees>.", 2, 7, 0, novel),
                                        new Example("The bank.", 4, 8, 12, adapted),
                                        new Example("Banks!", 0, 5, 3, translation)))));
        var html = pages.entry("en", "bank", null, null).getBody();
        assertThat(html)
                .containsOnlyOnce("From books")
                .containsSubsequence(
                        "money",
                        "riverside",
                        "From books",
                        "𝒜 </span><mark>banks</mark><span> &amp; &lt;trees&gt;.",
                        "A &lt;River&gt;",
                        "A. Writer",
                        "/books/river-en-original/0?passage=%F0%9D%92%9C%20banks%20%26%20%3Ctrees%3E.",
                        "Two more passages",
                        "<mark>bank</mark>",
                        "B1 adaptation",
                        "/books/book-en-b1/12?passage=The%20bank.",
                        "Translation",
                        "/books/tale-en/3?passage=Banks%21")
                .doesNotContain("Stale quotation", "Not the adapter", "Not the translator");
        verify(examples).examplesForDictionary("en", "bank");
    }

    @Test
    void namesTheBrowserExtensionOnlyOnceItHasAStorePage() {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"bank","lexemes":[{"homographNo":1,"lemma":"bank","pos":"NOUN","forms":[],
             "pronunciations":[],"senses":[{"position":1,"definition":"money"}],"relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", "bank")).thenReturn(Optional.of(entry));
        assertThat(pages.entry("en", "bank", null, null).getBody()).doesNotContain("to Chrome", "chrome-extension://");
        app.setChromeStoreUrl("https://chromewebstore.google.com/detail/almonium/abc");
        setup();
        assertThat(pages.entry("en", "bank", null, null).getBody())
                .contains(
                        "href=\"https://chromewebstore.google.com/detail/almonium/abc\"",
                        "add Almonium to Chrome",
                        "chrome-extension://",
                        "/icons/icon48.png",
                        "window.addEventListener('focus', checkExtension)");
    }

    @Test
    void opensAtASharedMeaningAndGivesMessengersItsPicture() throws Exception {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"pay & go","lexemes":[{"homographNo":1,"lemma":"pay & go","pos":"NOUN","forms":[],
             "pronunciations":[],"senses":[
             {"position":1,"key":"12345678-1234-4321-8765-123456789abc","definition":"the first meaning"},
             {"position":2,"key":"abcdef12-1234-4321-8765-123456789def","definition":"the shared meaning","cefr":"B2",
              "examples":[{"text":"An example."}]}],
             "relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", "pay & go")).thenReturn(Optional.of(entry));
        String page = "https://almonium.com/dictionary/en/pay%20%26%20go";
        var shared = pages.entry("en", "pay & go", "abcdef12", null).getBody();
        assertThat(shared)
                .contains(
                        "rel=\"canonical\" href=\"" + page + "\"",
                        "property=\"og:url\" content=\"" + page + "?sense=abcdef12\"",
                        "property=\"og:image\" content=\"" + page + "/preview.png?sense=abcdef12\"",
                        "pay &amp; go, noun · English | Almonium",
                        "pay &amp; go — the shared meaning",
                        "summary_large_image")
                .containsOnlyOnce("<li class=\"shared\"")
                .containsOnlyOnce("class=\"whose\"")
                .containsSubsequence("the first meaning", "<li class=\"shared\"", "the shared meaning");
        // no meaning named, one that is gone, or too little of a key: the word's own page
        for (String key : new String[] {null, "", "a", "99999999", "<b>"}) {
            assertThat(pages.entry("en", "pay & go", key, null).getBody())
                    .contains("og:url\" content=\"" + page + "\"", "/preview.png\"", "pay &amp; go — the first meaning")
                    .doesNotContain("class=\"shared\"", "/preview.png?sense=");
        }
        // the page offers the same two links Discover does, and a word's link says it was shared
        assertThat(shared)
                .contains(
                        "data-kind=\"word\" data-link=\"" + page + "?via=share\"",
                        "data-kind=\"sense\" data-link=\"" + page + "?sense=12345678\"",
                        "data-kind=\"sense\" data-link=\"" + page + "?sense=abcdef12\"",
                        "data-language=\"en\"")
                .doesNotContain("data-analytics", "location.href", "$referrer");
        assertThat(pages.entry("en", "pay & go", null, "share").getBody())
                .contains("og:url\" content=\"" + page + "?via=share\"", "rel=\"canonical\" href=\"" + page + "\"");
        assertThat(pages.entry("en", "pay & go", "abcdef12", "share").getBody())
                .contains("og:url\" content=\"" + page + "?sense=abcdef12\"");
        var first = pages.preview("en", "pay & go", null).getBody();
        var second = pages.preview("en", "pay & go", "abcdef12").getBody();
        var picture = javax.imageio.ImageIO.read(new java.io.ByteArrayInputStream(second));
        assertThat(picture.getWidth()).isEqualTo(1200);
        assertThat(picture.getHeight()).isEqualTo(630);
        assertThat(second).isNotEqualTo(first);
        assertThat(pages.preview("en", "gone", null).getStatusCode().value()).isEqualTo(404);
    }

    @Test
    void passageQueryUsesTheReadersLimitInCodePoints() {
        String text = "𝒜".repeat(300) + "extra";
        var book = new Edition("river", "River", null, CEFR.C1, "original");
        var passage = DictionaryPassage.from(new Example(text, 0, 1, 7, book));
        assertThat(passage.word()).isEqualTo("𝒜");
        assertThat(passage.link()).isEqualTo("/books/river/7?passage=" + "%F0%9D%92%9C".repeat(300));
    }

    @Test
    void sharesOnlyMatchingGuidesAndIpaWithoutDroppingAudio() {
        var happy = twoAccents("happy", "/ˈhæ.pi/", "/ˈhæ.pi/");
        assertThat(happy)
                .containsOnlyOnce("class=\"syllables\"")
                .containsOnlyOnce("/ˈhæ.pi/")
                .contains("British", "American");
        assertThat(happy.split("<audio ").length).isEqualTo(3);
        var banana = twoAccents("banana", "/bə.ˈnɑː.nə/", "/bə.ˈnæ.nə/");
        assertThat(banana).containsOnlyOnce("class=\"syllables\"").contains("/bə.ˈnɑː.nə/", "/bə.ˈnæ.nə/");
        var photography = twoAccents("photography", "/fə.ˈtɒɡ.ɹə.fi/", "/fə.ˈtɑː.ɡɹə.fi/");
        assertThat(photography).contains(">tog</span>", ">to</span>").doesNotContain("class=\"shared-sound\"");
    }

    private String twoAccents(String word, String uk, String us) {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"%1$s","lexemes":[{"homographNo":1,"lemma":"%1$s","pos":"NOUN","forms":[],
             "pronunciations":[{"rank":1,"variety":"en-GB","phonemic":"%2$s","clips":[{"durationMs":800,"id":"12345678-1234-4321-8765-123456789abc"}]},
             {"rank":1,"variety":"en-US","phonemic":"%3$s","clips":[{"durationMs":800,"id":"22345678-1234-4321-8765-123456789abc"}]}],
             "senses":[{"position":1,"definition":"a definition","examples":[]}],"relations":[],"homophones":[]}]}
            """.formatted(word, uk, us), LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", word)).thenReturn(Optional.of(entry));
        return pages.entry("en", word, null, null).getBody();
    }

    @Test
    void keepsTheHeadwordAndShowsStressWithTheReading() {
        var entry = new JsonMapper().readValue("""
            {"language":"en","text":"banana","lexemes":[{"homographNo":1,"lemma":"banana","pos":"NOUN","forms":[],
             "pronunciations":[{"rank":1,"variety":"en-GB","phonemic":"/bə.ˈnɑː.nə/","clips":[]}],
             "senses":[{"position":1,"definition":"a fruit","examples":[]}],"relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("en", "banana")).thenReturn(Optional.of(entry));
        assertThat(pages.entry("en", "banana", null, null).getBody())
                .contains(
                        ">banana</h1>",
                        ">ba</span>·<span class=\"primary\">na</span>·<span>na</span>",
                        "/bə.ˈnɑː.nə/",
                        "data-voice=\"en-GB\"",
                        "data-word=\"banana\"")
                .doesNotContain("<audio ");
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
        assertThat(pages.entry("en", "no", null, null).getBody())
                .doesNotContain("From books", "?passage=")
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
        assertThat(pages.entry("en", "noes", null, null).getStatusCode().value())
                .isEqualTo(404);
        verify(dictionary).publishedEntry("en", "no");
        verify(dictionary).publishedEntry("en", "noes");
        verifyNoMoreInteractions(dictionary);
        verify(examples, never()).examplesForDictionary("en", "noes");
    }

    @Test
    void saysAnEntrysKeysInWords() {
        var entry = new JsonMapper().readValue("""
            {"language":"uk","text":"рука","lexemes":[{"homographNo":1,"lemma":"рука","pos":"NOUN",
             "grammar":{"declension":"1","countability":"Count","gender":"Fem"},
             "forms":[{"form":"руці","features":{"Number":"Sing","Case":"Dat,Loc"}}],
             "pronunciations":[{"rank":1,"variety":"uk-UA","phonemic":"/ruˈka/","clips":[]}],
             "senses":[{"position":1,"definition":"кінцівка"}],"relations":[],"homophones":[]}]}
            """, LexiconEntryResponse.class);
        when(dictionary.publishedEntry("uk", "рука")).thenReturn(Optional.of(entry));
        var page = Jsoup.parse(pages.entry("uk", "рука", null, null).getBody());
        assertThat(page.select(".sound").attr("data-voice")).isEqualTo("uk-UA");
        assertThat(page.text())
                .contains("noun", "feminine · countable", "dative / locative singular", "/ruˈka/")
                .doesNotContain("uk-UA", "Ukraine", "Dat,Loc", "· 1");

        assertThat(DictionaryLabels.variety("en-GB")).isEqualTo("British");
        assertThat(DictionaryLabels.variety("de-AT")).isEqualTo("Austria");
        assertThat(DictionaryLabels.form(Map.of("Tense", "Past", "VerbForm", "Fin,Part"), "en"))
                .isEqualTo("past and past participle");
        assertThat(DictionaryLabels.form(Map.of("Case", "Loc", "Number", "Plur"), "ru"))
                .isEqualTo("prepositional plural");
        assertThat(DictionaryLabels.grammar(Map.of("number", "Plur", "often", List.of("number"))))
                .isEqualTo("often plural");
        assertThat(DictionaryLabels.grammar(Map.of("declension", "strong"))).isEmpty();
    }

    private static List<Optional<Instant>> undated(int bookFiles) {
        return java.util.Collections.nCopies(bookFiles, Optional.empty());
    }
}
