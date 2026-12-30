package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.model.entity.Book;
import jakarta.persistence.EntityNotFoundException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class PublishedBookContentServiceTest {
    @Test
    void cachesPublishedPairsAndKeepsTheLastSuccessfulReadingDuringAnOutage() {
        var index = Map.of("es", Set.of("en"), "en", Set.of("es"));
        when(restTemplate.exchange(
                        "https://books.example/api/v1/public/editions/aligned-editions/",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<Map<String, Set<String>>>() {}))
                .thenThrow(new RestClientException("Unavailable"))
                .thenReturn(ResponseEntity.ok(index))
                .thenThrow(new RestClientException("Unavailable"))
                .thenReturn(ResponseEntity.ok(Map.of()));
        ReflectionTestUtils.setField(service, "refreshAt", Instant.MAX);
        service.refreshAlignedEditions();
        assertThat(service.alignedEditions()).isEmpty();
        service.refreshAlignedEditions();
        assertThat(service.alignedEditions()).isEqualTo(index);
        service.refreshAlignedEditions();
        assertThat(service.alignedEditions()).isEqualTo(index);
        service.refreshAlignedEditions();
        assertThat(service.alignedEditions()).isEmpty();
    }

    @Test
    void answersWithTheIndexItHoldsWhileStudioIsStillBeingAsked() throws InterruptedException {
        var asked = new CountDownLatch(1);
        var release = new CountDownLatch(1);
        when(restTemplate.exchange(
                        "https://books.example/api/v1/public/editions/aligned-editions/",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<Map<String, Set<String>>>() {}))
                .thenAnswer(call -> {
                    asked.countDown();
                    release.await();
                    return ResponseEntity.ok(Map.of("es", Set.of("en")));
                });

        assertThat(service.alignedEditions()).isEmpty();
        assertThat(asked.await(5, TimeUnit.SECONDS)).isTrue();
        assertThat(service.alignedEditions()).isEmpty();
        release.countDown();

        Awaitility.await()
                .atMost(Duration.ofSeconds(5))
                .untilAsserted(() -> assertThat(service.alignedEditions()).containsEntry("es", Set.of("en")));
        verify(restTemplate, times(1))
                .exchange(anyString(), eq(HttpMethod.GET), any(), any(ParameterizedTypeReference.class));
    }

    @Test
    void readsTypedChapterVocabularyWithoutInventingMissingEntries() {
        var response = new ChapterVocabulary(
                UUID.randomUUID(),
                11,
                "en",
                "ready",
                "book-useful-words-in-chapter",
                List.of(new ChapterVocabulary.Word(
                        "lantern", "lanterns", "Two lanterns burned.", "c11.p1", 4, 12, "uncommon", null)),
                new ChapterVocabulary.Provenance("hash", "lexical-v3", "en_core_web_sm", "3.8.0"));
        Book book = new Book();
        book.setEditionSlug("original");
        when(restTemplate.getForObject(
                        "https://books.example/api/v1/public/editions/{slug}/chapters/{sequence}/vocabulary/",
                        ChapterVocabulary.class,
                        "original",
                        11))
                .thenReturn(response);
        assertThat(service.vocabularyFor(book, 11)).isEqualTo(response);
    }

    @Test
    void missingOrUnpublishedVocabularyIsNotAnEmptySuccessfulDictionary() {
        when(restTemplate.getForObject(anyString(), eq(ChapterVocabulary.class), any(Object[].class)))
                .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not found", null, null, null));
        assertThatThrownBy(() -> service.vocabularyFor(new Book(), 11)).isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void rejectsVocabularyFromAnotherChapter() {
        when(restTemplate.getForObject(anyString(), eq(ChapterVocabulary.class), any(Object[].class)))
                .thenReturn(new ChapterVocabulary(
                        UUID.randomUUID(), 12, "en", "ready", "book-useful-words-in-chapter", List.of(), null));
        assertThatThrownBy(() -> service.vocabularyFor(new Book(), 11)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void invalidCompanionSpansOrDuplicateIndexesDisableHighlightsOnBothSides() {
        for (String mapping : List.of(
                "{\"primary\":[0],\"secondary\":[9],\"certain\":true}",
                "{\"primary\":[0,0],\"secondary\":[0],\"certain\":true}")) {
            JsonNode payload = objectMapper.readTree("""
                    {"primary_language":"en","secondary_language":"en","blocks":[{
                    "chapter":1,"sequence":1,"block_type":"paragraph",
                    "primary_text":"Rain.","secondary_text":"Light.",
                    "primary_sentences":[{"start":0,"end":5}],
                    "secondary_sentences":[{"start":0,"end":6}],
                    "sentence_alignment":[%s]}]}
                    """.formatted(mapping));
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                    .thenReturn(payload);
            String html = new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8);
            assertThat(html).contains("Rain.", "Light.").doesNotContain("data-alignment");
        }
    }

    @Test
    void invalidOppositeOffsetsDoNotLeaveAnOrphanClickableSentence() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"en","blocks":[{
                "chapter":1,"sequence":1,"block_type":"paragraph",
                "primary_text":"Rain.","secondary_text":"Light.",
                "primary_sentences":[{"start":0,"end":5}],
                "secondary_sentences":[{"start":0,"end":999}],
                "sentence_alignment":[{"primary":[0],"secondary":[0],"certain":true}]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        assertThat(new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8))
                .contains("Rain.", "Light.")
                .doesNotContain("data-alignment");
    }

    @Test
    void readsTypedChaptersWithoutInferringAnEditorialLevel() {
        var chapter =
                new BookChapter(UUID.randomUUID(), 10, "IV", "complete", "B2", List.of("A difficult choice."), null);
        when(restTemplate.getForObject(anyString(), eq(BookChapter[].class), any(Object[].class)))
                .thenReturn(new BookChapter[] {chapter});
        Book book = new Book();
        book.setEditionSlug("adapted");
        assertThat(service.chaptersFor(book)).containsExactly(chapter);
    }

    @Test
    void readsWhichPartOfAChapterCutBySizeARowIs() {
        String row = """
                {"id":"01989f47-4c2a-7a10-9e5b-751983624a25","sequence":2,"title":"","analysisStatus":"complete",
                 "cefrEstimate":null,"descriptions":[]%s}
                """;
        assertThat(objectMapper
                        .readValue(row.formatted(",\"part\":{\"first\":1,\"number\":2,\"count\":6}"), BookChapter.class)
                        .part())
                .isEqualTo(new BookChapter.Part(1, 2, 6));
        assertThat(objectMapper.readValue(row.formatted(""), BookChapter.class).part())
                .isNull();
    }

    @Mock
    RestTemplate restTemplate;

    @Mock
    StudioClient processorClient;

    PublishedBookContentService service;
    ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        service = new PublishedBookContentService(restTemplate, processorClient);
        ReflectionTestUtils.setField(service, "studioUrl", "https://books.example/api/v1");
        objectMapper = new ObjectMapper();
    }

    @Test
    void aPageStudioHoldsBackIsKeptAndALetOutOneIsRendered() throws Exception {
        // Studio answers 304 with no body while a level's rewritten paragraphs are unchecked
        when(restTemplate.getForObject(
                        eq("https://books.example/api/v1/public/editions/{slug}/blocks/?kept=1"),
                        eq(JsonNode[].class),
                        any(Object[].class)))
                .thenReturn(null);
        when(restTemplate.getForObject(
                        eq("https://books.example/api/v1/public/editions/{slug}/parallel/{otherSlug}/?kept=1"),
                        eq(JsonNode.class),
                        any(Object[].class)))
                .thenReturn(null);
        assertThat(service.newerTextFor("island-en-b2")).isEmpty();
        assertThat(service.newerParallelTextFor("island-en", "island-en-b2")).isEmpty();

        when(restTemplate.getForObject(
                        eq("https://books.example/api/v1/public/editions/{slug}/blocks/?kept=1"),
                        eq(JsonNode[].class),
                        any(Object[].class)))
                .thenReturn(objectMapper.readValue("""
                        [{"chapter":1,"chapter_title":"One","block_type":"paragraph","text":"Read and let out."}]
                        """, JsonNode[].class));
        assertThat(service.newerTextFor("island-en-b2"))
                .hasValueSatisfying(html ->
                        assertThat(new String(html, StandardCharsets.UTF_8)).contains("Read and let out."));
    }

    @Test
    void rendersEscapedBlocksFromProcessorStorage() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"chapter_title":"One & <Two>","block_type":"heading","text":"One & <Two>"},
                 {"chapter":1,"chapter_title":"One & <Two>","block_type":"paragraph","text":"Stored text."}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        Book book = new Book();
        book.setEditionSlug("stored-book-en");

        String html = new String(service.textFor(book.getEditionSlug()), StandardCharsets.UTF_8);

        assertThat(html)
                .isEqualTo(
                        "<section class=\"chapter\"><h2 class=\"chapter-title\" id=\"chapter-1\">One &amp; &lt;Two&gt;</h2>"
                                + "<p>Stored text.</p></section>");
    }

    @Test
    void keepsOnlyValidParagraphGroupsInBothPresentations() {
        String group = "01989f47-4c2a-7a10-9e5b-751983624a25";
        JsonNode block = objectMapper.readTree("""
                {"chapter":1,"chapter_title":"I","block_type":"paragraph","align_group":"%s",
                 "text":"Hello","primary_text":"Hello","secondary_text":"Salut"}
                """.formatted(group));
        JsonNode invalid = objectMapper.readTree("""
                {"chapter":1,"block_type":"blockquote","align_group":"bad' onclick='attack","text":"End"}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(new JsonNode[] {block, invalid});
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"fr","blocks":[%s]}
                """.formatted(block)));
        String tag = "<p data-group=\"" + group + "\">";
        assertThat(new String(service.textFor("book-en"), StandardCharsets.UTF_8))
                .contains(tag + "Hello</p><blockquote>End</blockquote>")
                .doesNotContain("onclick");
        assertThat(new String(service.parallelTextFor("book-en", "book-fr"), StandardCharsets.UTF_8))
                .contains(tag + "<span");
    }

    @Test
    void drawsASceneBreakOnlyBetweenTwoPassagesOfText() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"Morning."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"image","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"Evening."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"heading","text":"Part two"},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"blockquote","text":"A letter."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":2,"chapter_title":"II","block_type":"paragraph","text":"Next day."}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);

        String html = new String(service.textFor("stored-book-en"), StandardCharsets.UTF_8);

        assertThat(html)
                .isEqualTo("<section class=\"chapter\"><h2 class=\"chapter-title\" id=\"chapter-1\">I</h2>"
                        + "<p>Morning.</p><hr><p>Evening.</p><h3>Part two</h3><blockquote>A letter.</blockquote></section>"
                        + "<section class=\"chapter\"><h2 class=\"chapter-title\" id=\"chapter-2\">II</h2>"
                        + "<p>Next day.</p></section>");
    }

    @Test
    void drawsADottedLineWhereStudioMarksOne() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"Axel, est-ce toi?"},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":"","mark":"dots"},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"Oui! oui!"},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"Later."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","text":"","mark":"dots"}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);

        String html = new String(service.textFor("stored-book-fr"), StandardCharsets.UTF_8);

        assertThat(html)
                .contains("<p>Axel, est-ce toi?</p><hr class=\"dots\"><p>Oui! oui!</p><hr><p>Later.</p></section>");
    }

    @Test
    void drawsADottedLineBetweenTwoPairedPassages() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"fr","secondary_language":"en","blocks":[
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","primary_text":"Axel!","secondary_text":"Axel!"},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","primary_text":"","secondary_text":"","mark":"dots"},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","primary_text":"Oui!","secondary_text":"Yes!"}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);

        String html = new String(service.parallelTextFor("book-fr", "book-en"), StandardCharsets.UTF_8);

        assertThat(html).containsOnlyOnce("<hr class=\"dots\">").doesNotContain("<hr>");
    }

    @Test
    void drawsASceneBreakBetweenTwoPairedPassagesAndNotAtAChaptersEnd() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"de","secondary_language":"fr","blocks":[
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","primary_text":"Morgen.","secondary_text":"Matin."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","primary_text":"","secondary_text":""},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","primary_text":"Abend.","secondary_text":"Soir."},
                 {"chapter":1,"chapter_title":"I","block_type":"separator","primary_text":"","secondary_text":""}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);

        String html = new String(service.parallelTextFor("book-de", "book-fr"), StandardCharsets.UTF_8);

        assertThat(html)
                .containsOnlyOnce("<hr>")
                .contains("Matin.</span></span></p><hr><p>")
                .endsWith("</p></section>");
    }

    @Test
    void marksAChapterThatComesBeforeTheStory() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":0,"chapter_title":"Preface","front":true,"block_type":"paragraph","text":"To the reader."},
                 {"chapter":1,"chapter_title":"I","block_type":"paragraph","text":"It began."}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        Book book = new Book();
        book.setEditionSlug("stored-book-en");

        String html = new String(service.textFor(book.getEditionSlug()), StandardCharsets.UTF_8);

        assertThat(html)
                .contains(
                        "<section class=\"chapter\" data-front=\"true\"><h2 class=\"chapter-title\" id=\"chapter-0\">")
                .contains("<section class=\"chapter\"><h2 class=\"chapter-title\" id=\"chapter-1\">");
    }

    @Test
    void readsTheVocabularyOfAChapterNumberedZero() {
        var response = new ChapterVocabulary(
                UUID.randomUUID(), 0, "en", "ready", "book-useful-words-in-chapter", List.of(), null);
        when(restTemplate.getForObject(anyString(), eq(ChapterVocabulary.class), any(Object[].class)))
                .thenReturn(response);
        Book book = new Book();
        book.setEditionSlug("numbered-from-zero");
        assertThat(service.vocabularyFor(book, 0)).isEqualTo(response);
    }

    @Test
    void wrapsOnlyMappedOccurrencesUsingUnicodeCodePointOffsets() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"block_type":"paragraph","text":"🙂 bow & bow","sense_spans":[
                {"start":8,"end":11,"senseId":"12345678-1234-1234-1234-123456789abc"}]}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        assertThat(new String(service.textFor("edition"), StandardCharsets.UTF_8))
                .contains("🙂 bow &amp; <span data-sense-id=\"12345678-1234-1234-1234-123456789abc\">bow</span>");
    }

    @Test
    void numbersThePiecesOfAnExpressionOtherWordsComeBetween() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"block_type":"paragraph","text":"She turned the job down.","sense_spans":[
                {"start":4,"end":10,"senseId":"12345678-1234-1234-1234-123456789abc","unit":1},
                {"start":11,"end":14,"senseId":"22345678-1234-1234-1234-123456789abc"},
                {"start":19,"end":23,"senseId":"12345678-1234-1234-1234-123456789abc","unit":1}]}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        assertThat(new String(service.textFor("edition"), StandardCharsets.UTF_8))
                .contains(
                        "She <span data-sense-id=\"12345678-1234-1234-1234-123456789abc\" data-sense-unit=\"1\">turned</span> "
                                + "<span data-sense-id=\"22345678-1234-1234-1234-123456789abc\">the</span> job "
                                + "<span data-sense-id=\"12345678-1234-1234-1234-123456789abc\" data-sense-unit=\"1\">down</span>.");
    }

    @Test
    void rendersCharacterMentionsAtUnicodeOffsetsAndKeepsGlossesIndependent() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":11,"block_type":"paragraph","text":"🙂 Viktor and Henry.",
                  "character_cast":[{"name":"Viktor & <friend>","mentioned":true}],
                  "character_mentions":[
                    {"start":2,"end":8,"name":"Viktor","reminder":"His <friend> & companion."},
                    {"start":13,"end":18,"name":"Henry","reminder":"Overlaps the gloss."},
                    {"start":19,"end":400,"name":"Invalid","reminder":"Outside the text."}],
                  "sense_spans":[{"start":2,"end":8,"senseId":"12345678-1234-1234-1234-123456789abc"}],
                  "notes":[{"start":13,"end":18,"quote":"Henry","body":"A name."}]}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        String html = new String(service.textFor("edition"), StandardCharsets.UTF_8);
        assertThat(html)
                .contains(
                        "data-character-cast=\"[{&quot;name&quot;:&quot;Viktor &amp; &lt;friend&gt;&quot;",
                        "🙂 <span class=\"almonium-character\" role=\"button\" tabindex=\"0\"",
                        "data-character-name=\"Viktor\"",
                        "data-character-reminder=\"His &lt;friend&gt; &amp; companion.\"",
                        "<span data-sense-id=\"12345678-1234-1234-1234-123456789abc\">Viktor</span></span>",
                        "data-gloss-note=\"A name.\">Henry</span>")
                .doesNotContain("Overlaps the gloss", "Outside the text");
    }

    @Test
    void carriesTheCompanionCastInsideTheAlignedSentence() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"uk","blocks":[{
                "chapter":12,"sequence":1,"block_type":"paragraph",
                "character_cast":[{"name":"Віктор"}],
                "primary_text":"Victor went.","secondary_text":"Віктор ішов.",
                "primary_sentences":[{"start":0,"end":12}],"secondary_sentences":[{"start":0,"end":12}],
                "sentence_alignment":[{"primary":[0],"secondary":[0],"certain":true}],
                "secondary_character_mentions":[{"start":0,"end":6,"name":"Віктор","reminder":"Друг Генрі."}]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        assertThat(new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8))
                .contains(
                        "data-character-cast=\"[{&quot;name&quot;:&quot;Віктор&quot;}]\"",
                        "data-alignment=\"12-1-0\"><span class=\"almonium-character\"",
                        "data-character-name=\"Віктор\"",
                        "data-character-reminder=\"Друг Генрі.\">Віктор</span>");
    }

    @Test
    void rendersOnlyValidEscapedGlossAnchors() throws Exception {
        JsonNode[] blocks = objectMapper.readValue("""
                [{"chapter":1,"chapter_title":"One","block_type":"paragraph","text":"An eyry stood here.",
                  "notes":[{"start":3,"end":7,"quote":"eyry","body":"An eagle's <nest> & home."},
                           {"start":8,"end":13,"quote":"wrong","body":"Never render."}]}]
                """, JsonNode[].class);
        when(restTemplate.getForObject(anyString(), eq(JsonNode[].class), any(Object[].class)))
                .thenReturn(blocks);
        String html = new String(service.textFor("edition"), StandardCharsets.UTF_8);
        assertThat(html)
                .contains("class=\"almonium-gloss\"", "data-gloss-note=\"An eagle&#39;s &lt;nest&gt; &amp; home.\"")
                .contains(">eyry</span>")
                .doesNotContain("Never render.", "<nest>", "title=");
    }

    @Test
    void keepsGlossesInsideTheirOwnParallelSentence() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"uk","blocks":[{
                "chapter":1,"sequence":1,"block_type":"paragraph",
                "primary_text":"An eyry stood.","secondary_text":"Було гніздо.",
                "primary_sentences":[{"start":0,"end":14}],
                "secondary_sentences":[{"start":0,"end":12}],
                "sentence_alignment":[{"primary":[0],"secondary":[0],"certain":true}],
                "primary_notes":[{"start":3,"end":7,"quote":"eyry","body":"An eagle's nest."}],
                "secondary_notes":[]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        String html = new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8);
        assertThat(html).contains("almonium-gloss", "An eagle&#39;s nest.", "data-alignment=\"1-1-0\"");
        assertThat(html.split("class=\"almonium-gloss\"", -1)).hasSize(2);
    }

    @Test
    void preservesSameLanguageSidesManyToOneSentencesAndUnicodeOffsets() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"en","blocks":[{
                "chapter":11,"chapter_title":"V","sequence":2,"block_type":"paragraph",
                "primary_text":"😀 Rain. Light.","secondary_text":"Rain and light.",
                "primary_sentences":[{"start":0,"end":7},{"start":8,"end":14}],
                "secondary_sentences":[{"start":0,"end":15}],
                "sentence_alignment":[{"primary":[0,1],"secondary":[0],"certain":true}]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        Book primary = new Book();
        primary.setEditionSlug("adapted");
        Book secondary = new Book();
        secondary.setEditionSlug("original");
        String html = new String(
                service.parallelTextFor(primary.getEditionSlug(), secondary.getEditionSlug()), StandardCharsets.UTF_8);
        assertThat(html).contains("data-side=\"primary\"", "data-side=\"secondary\"", "😀 Rain.", "Light.");
        assertThat(html.split("data-alignment=\"11-2-0\"", -1)).hasSize(4);
    }

    @Test
    void uncertainSentencePairsRemainInteractive() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"fr","secondary_language":"uk","blocks":[{
                "chapter":1,"sequence":1,"block_type":"paragraph",
                "primary_text":"Il part.","secondary_text":"Він іде.",
                "primary_sentences":[{"start":0,"end":8}],
                "secondary_sentences":[{"start":0,"end":8}],
                "sentence_alignment":[{"primary":[0],"secondary":[0],"certain":false}]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        String html = new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8);
        assertThat(html.split("data-alignment=\"1-1-0\"", -1)).hasSize(3);
    }

    @Test
    void invalidSentenceSpansFallBackToParagraphText() {
        JsonNode payload = objectMapper.readTree("""
                {"primary_language":"en","secondary_language":"uk","blocks":[{
                "chapter":1,"sequence":1,"block_type":"paragraph",
                "primary_text":"<script>","secondary_text":"Other.",
                "primary_sentences":[{"start":0,"end":999}],
                "secondary_sentences":[{"start":0,"end":6}],
                "sentence_alignment":[{"primary":[0],"secondary":[0],"certain":false}]}]}
                """);
        when(restTemplate.getForObject(anyString(), eq(JsonNode.class), any(Object[].class)))
                .thenReturn(payload);
        String html = new String(service.parallelTextFor("edition", "companion"), StandardCharsets.UTF_8);
        assertThat(html).contains("&lt;script&gt;", "Other.").doesNotContain("data-alignment", "<script>");
    }
}
