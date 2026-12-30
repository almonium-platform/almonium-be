package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.model.entity.Book;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.EntityNotFoundException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.HtmlUtils;
import tools.jackson.databind.JsonNode;

@Slf4j
@Service
@RequiredArgsConstructor
public class PublishedBookContentService {
    private static final Pattern UUID_PATTERN =
            Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");

    private final RestTemplate restTemplate;
    private final StudioClient processorClient;

    @Value("${app.books.published-url:${app.books.studio-url}}")
    private String studioUrl;

    private volatile Map<String, Set<String>> companions = Map.of();
    private volatile Instant refreshAt = Instant.MIN;
    private final AtomicBoolean refreshing = new AtomicBoolean();
    private final ExecutorService refreshes = Executors.newSingleThreadExecutor(
            Thread.ofPlatform().daemon().name("aligned-editions").factory());

    /**
     * One small public index for the whole shelf. Never fetch book text to test a pair.
     *
     * <p>Answers with the index it holds and never waits for Studio: a reading that is due is asked for on another
     * thread. Asked inside the request, a Studio that took twenty seconds to answer held every reader's page for
     * fifteen (25 December 2026).
     */
    public Map<String, Set<String>> alignedEditions() {
        if (!Instant.now().isBefore(refreshAt) && refreshing.compareAndSet(false, true)) {
            refreshes.execute(() -> {
                try {
                    refreshAlignedEditions();
                } finally {
                    refreshing.set(false);
                }
            });
        }
        return companions;
    }

    /** The first reading starts with the application, so the first reader finds the pairs. */
    @EventListener(ApplicationReadyEvent.class)
    void readAtStart() {
        alignedEditions();
    }

    void refreshAlignedEditions() {
        try {
            var response = restTemplate
                    .exchange(
                            studioUrl + "/public/editions/aligned-editions/",
                            HttpMethod.GET,
                            null,
                            new ParameterizedTypeReference<Map<String, Set<String>>>() {})
                    .getBody();
            if (response == null) throw new RestClientException("Missing alignment index");
            companions = response;
            refreshAt = Instant.now().plusSeconds(60);
        } catch (RestClientException unavailable) {
            log.warn("Could not refresh Studio edition pairs: {}", unavailable.getMessage());
            refreshAt = Instant.now().plusSeconds(10);
        }
    }

    @PreDestroy
    void stop() {
        refreshes.shutdownNow();
    }

    public List<BookChapter> chaptersFor(Book book) {
        return chaptersOf(() -> restTemplate.getForObject(
                studioUrl + "/public/editions/{slug}/chapters/", BookChapter[].class, book.getEditionSlug()));
    }

    /** The chapters of a reader's own upload, in the shape a library book's have. */
    public List<BookChapter> privateChaptersFor(UUID importId, UUID ownerId) {
        return chaptersOf(() -> processorClient.privateImport(importId, ownerId, "chapters/", BookChapter[].class));
    }

    private static List<BookChapter> chaptersOf(Supplier<BookChapter[]> studio) {
        BookChapter[] chapters;
        try {
            chapters = studio.get();
        } catch (HttpClientErrorException.NotFound unavailable) {
            throw new EntityNotFoundException("The chapters of this book are unavailable");
        }
        if (chapters == null) throw new IllegalStateException("Studio returned no chapters");
        return List.of(chapters);
    }

    /** Every published edition's chapter sequences by edition slug, in one processor call. */
    public Map<String, List<Integer>> chapterSequences() {
        return fetchChapterSequences(studioUrl + "/public/editions/chapter-sequences/");
    }

    public List<Integer> chapterSequencesFor(String editionSlug) {
        return fetchChapterSequences(studioUrl + "/public/editions/chapter-sequences/?edition={slug}", editionSlug)
                .getOrDefault(editionSlug, List.of());
    }

    private Map<String, List<Integer>> fetchChapterSequences(String url, Object... variables) {
        Map<String, List<Integer>> sequences = restTemplate
                .exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<Map<String, List<Integer>>>() {},
                        variables)
                .getBody();
        if (sequences == null) throw new RestClientException("Studio returned no chapter sequences");
        return sequences;
    }

    public ChapterVocabulary vocabularyFor(Book book, int chapterSequence) {
        return vocabularyOf(
                chapterSequence,
                () -> restTemplate.getForObject(
                        studioUrl + "/public/editions/{slug}/chapters/{sequence}/vocabulary/",
                        ChapterVocabulary.class,
                        book.getEditionSlug(),
                        chapterSequence));
    }

    /** The words of one chapter of a reader's own upload, in the shape a library book's have. */
    public ChapterVocabulary privateVocabularyFor(UUID importId, UUID ownerId, int chapterSequence) {
        return vocabularyOf(
                chapterSequence,
                () -> processorClient.privateImport(
                        importId, ownerId, "chapters/" + chapterSequence + "/vocabulary/", ChapterVocabulary.class));
    }

    private static ChapterVocabulary vocabularyOf(int chapterSequence, Supplier<ChapterVocabulary> studio) {
        if (chapterSequence < 0) throw new EntityNotFoundException("Chapter not found");
        ChapterVocabulary response;
        try {
            response = studio.get();
        } catch (HttpClientErrorException.NotFound unavailable) {
            throw new EntityNotFoundException("The words of this chapter are unavailable");
        }
        if (response == null || response.chapterSequence() != chapterSequence || response.words() == null) {
            throw new IllegalStateException("Invalid chapter vocabulary response");
        }
        return response;
    }

    public byte[] textFor(String editionSlug) {
        JsonNode[] blocks =
                restTemplate.getForObject(studioUrl + "/public/editions/{slug}/blocks/", JsonNode[].class, editionSlug);
        if (blocks == null) {
            throw new IllegalStateException("Published edition has no content");
        }
        return renderBlocks(blocks);
    }

    /**
     * The page as Studio has it now, for a caller that already holds one; empty when the one it holds is to be kept.
     *
     * <p>Studio answers 304 to {@code kept=1} while the text of a published level is held back: paragraphs were
     * rewritten and its meaning check has not read them, or found something serious in them. The page we hold is then
     * the last one that was let out. A caller with no page asks {@link #textFor}, which is always given the text.
     */
    public Optional<byte[]> newerTextFor(String editionSlug) {
        JsonNode[] blocks = restTemplate.getForObject(
                studioUrl + "/public/editions/{slug}/blocks/?kept=1", JsonNode[].class, editionSlug);
        return Optional.ofNullable(blocks).map(this::renderBlocks);
    }

    public byte[] privateTextFor(UUID importId, UUID ownerId) {
        JsonNode[] blocks = processorClient.privateImport(importId, ownerId, "blocks/", JsonNode[].class);
        if (blocks == null) {
            throw new IllegalStateException("Private edition has no content");
        }
        return renderBlocks(blocks);
    }

    private byte[] renderBlocks(JsonNode[] blocks) {
        StringBuilder html = new StringBuilder();
        SceneBreak sceneBreak = new SceneBreak();
        int chapter = -1;
        for (JsonNode block : blocks) {
            int currentChapter = block.path("chapter").asInt(0);
            String chapterTitle = block.path("chapter_title").asString();
            if (currentChapter != chapter) {
                if (chapter >= 0) html.append("</section>");
                chapter = currentChapter;
                sceneBreak.forget();
                appendSection(html, block);
                appendChapterHeading(
                        html,
                        chapter,
                        chapterTitle.isBlank()
                                        && "heading"
                                                .equals(block.path("block_type").asString())
                                ? block.path("text").asString()
                                : chapterTitle,
                        blockTextMatchesTitle(block, chapterTitle) ? block.path("sense_spans") : null);
            }
            String blockType = block.path("block_type").asString();
            String blockText = block.path("text").asString();
            if ("heading".equals(blockType)) sceneBreak.forget();
            if (!("heading".equals(blockType) && blockText.equals(chapterTitle))) {
                appendBlock(
                        html, sceneBreak, "separator".equals(blockType) ? markOf(block) : blockType, blockText, block);
            }
        }
        if (chapter >= 0) html.append("</section>");
        return html.toString().getBytes(StandardCharsets.UTF_8);
    }

    public byte[] parallelTextFor(String primarySlug, String secondarySlug) {
        JsonNode payload;
        try {
            payload = restTemplate.getForObject(
                    studioUrl + "/public/editions/{slug}/parallel/{otherSlug}/",
                    JsonNode.class,
                    primarySlug,
                    secondarySlug);
        } catch (HttpClientErrorException.NotFound unavailable) {
            throw new EntityNotFoundException("These editions do not have a published, compatible parallel text");
        }
        return renderParallel(payload);
    }

    /** {@link #newerTextFor} for a parallel page: kept when either of its editions is held back. */
    public Optional<byte[]> newerParallelTextFor(String primarySlug, String secondarySlug) {
        JsonNode payload;
        try {
            payload = restTemplate.getForObject(
                    studioUrl + "/public/editions/{slug}/parallel/{otherSlug}/?kept=1",
                    JsonNode.class,
                    primarySlug,
                    secondarySlug);
        } catch (HttpClientErrorException.NotFound unavailable) {
            throw new EntityNotFoundException("These editions do not have a published, compatible parallel text");
        }
        return Optional.ofNullable(payload).map(this::renderParallel);
    }

    private byte[] renderParallel(JsonNode payload) {
        if (payload == null || !payload.path("blocks").isArray()) {
            throw new IllegalStateException("Published editions have no aligned content");
        }

        StringBuilder html = new StringBuilder();
        SceneBreak sceneBreak = new SceneBreak();
        int chapter = -1;
        for (JsonNode block : payload.path("blocks")) {
            int currentChapter = block.path("chapter").asInt(0);
            String chapterTitle = block.path("chapter_title").asString();
            if (currentChapter != chapter) {
                if (chapter >= 0) html.append("</section>");
                chapter = currentChapter;
                sceneBreak.forget();
                appendSection(html, block);
                appendChapterHeading(
                        html,
                        chapter,
                        chapterTitle,
                        "heading".equals(block.path("block_type").asString())
                                        && chapterTitle.equals(
                                                block.path("primary_text").asString())
                                ? block.path("primary_sense_spans")
                                : null);
            }
            appendParallelBlock(
                    html,
                    sceneBreak,
                    "separator".equals(block.path("block_type").asString())
                            ? markOf(block)
                            : block.path("block_type").asString(),
                    payload.path("primary_language").asString(),
                    payload.path("secondary_language").asString(),
                    block.path("primary_text").asString(),
                    block.path("secondary_text").asString(),
                    chapterTitle,
                    block);
        }
        if (chapter >= 0) html.append("</section>");
        return html.toString().getBytes(StandardCharsets.UTF_8);
    }

    private void appendSection(StringBuilder html, JsonNode firstBlock) {
        html.append("<section class=\"chapter\"");
        // A preface or title page: a reader new to the book starts behind it.
        if (firstBlock.path("front").asBoolean(false)) html.append(" data-front=\"true\"");
        JsonNode cast = firstBlock.path("character_cast");
        if (cast.isArray() && !cast.isEmpty()) {
            html.append(" data-character-cast=\"")
                    .append(HtmlUtils.htmlEscape(cast.toString()))
                    .append("\"");
        }
        html.append(">");
    }

    private boolean blockTextMatchesTitle(JsonNode block, String title) {
        return "heading".equals(block.path("block_type").asString())
                && (title.isBlank() || title.equals(block.path("text").asString()));
    }

    private void appendChapterHeading(StringBuilder html, int chapter, String title, JsonNode spans) {
        String displayTitle = title.isBlank() ? "Chapter " + (chapter + 1) : title;
        html.append("<h2 class=\"chapter-title\" id=\"chapter-")
                .append(chapter)
                .append("\">")
                .append(textWithSenses(displayTitle, spans, 0, displayTitle.codePointCount(0, displayTitle.length())))
                .append("</h2>");
    }

    /** Studio carries this identifier across rewrites, including when sentence boundaries change. */
    private static String groupAttribute(JsonNode block) {
        String group = block.path("align_group").asString("");
        return UUID_PATTERN.matcher(group).matches() ? " data-group=\"" + group + "\"" : "";
    }

    private void appendBlock(StringBuilder html, SceneBreak sceneBreak, String type, String text, JsonNode block) {
        String rendered = textWithNotes(
                text,
                block.path("notes"),
                block.path("sense_spans"),
                block.path("character_mentions"),
                0,
                text.codePointCount(0, text.length()));
        if ("heading".equals(type)) html.append("<h3>").append(rendered).append("</h3>");
        else appendBody(html, sceneBreak, type, rendered, block);
    }

    private void appendBody(StringBuilder html, SceneBreak sceneBreak, String type, String rendered, JsonNode block) {
        if (SceneBreak.is(type)) {
            sceneBreak.seen(type);
            return;
        }
        if ("image".equals(type)) return;
        String tag = "blockquote".equals(type) ? "blockquote" : "p";
        sceneBreak
                .before(html)
                .append("<")
                .append(tag)
                .append(groupAttribute(block))
                .append(">")
                .append(rendered)
                .append("</")
                .append(tag)
                .append(">");
    }

    /** Studio's two marks: a scene break, and the dotted line an author sets for a silence ({@code mark: "dots"}). */
    private static String markOf(JsonNode block) {
        return "dots".equals(block.path("mark").asString()) ? SceneBreak.DOTS : SceneBreak.BREAK;
    }

    /**
     * A scene break is drawn only between two passages of text. Sources also put a rule at a chapter's end, under a
     * heading and beside a picture we do not show; there it separates nothing, and the reader would see a stray mark.
     */
    private static final class SceneBreak {
        static final String BREAK = "separator";
        static final String DOTS = "separator:dots";

        private boolean textBefore;
        private String waiting;

        static boolean is(String type) {
            return BREAK.equals(type) || DOTS.equals(type);
        }

        /** A chapter or a heading starts: whatever break stood before it is not drawn. */
        void forget() {
            textBefore = false;
            waiting = null;
        }

        void seen(String mark) {
            // Two marks in a row are one: the first stands.
            if (textBefore && waiting == null) waiting = mark;
        }

        /** Draws the waiting break, if any, in front of the passage about to be written. */
        StringBuilder before(StringBuilder html) {
            if (waiting != null) html.append(DOTS.equals(waiting) ? "<hr class=\"dots\">" : "<hr>");
            waiting = null;
            textBefore = true;
            return html;
        }
    }

    private String escapedText(String text) {
        return HtmlUtils.htmlEscape(text).replace("\n", "<br>");
    }

    private void appendParallelBlock(
            StringBuilder html,
            SceneBreak sceneBreak,
            String type,
            String primaryLanguage,
            String secondaryLanguage,
            String primaryText,
            String secondaryText,
            String chapterTitle,
            JsonNode block) {
        String segments = "<span class=\"seg-pair\"><span class=\"segment\" data-side=\"primary\" lang=\""
                + HtmlUtils.htmlEscape(primaryLanguage)
                + "\">"
                + sentenceText(block, "primary", primaryText, block.path("primary_notes"))
                + "</span><span class=\"segment\" data-side=\"secondary\" lang=\""
                + HtmlUtils.htmlEscape(secondaryLanguage)
                + "\">"
                + sentenceText(block, "secondary", secondaryText, block.path("secondary_notes"))
                + "</span></span>";
        if ("heading".equals(type)) {
            sceneBreak.forget();
            if (!primaryText.equals(chapterTitle)) {
                html.append("<h3>").append(segments).append("</h3>");
            }
        } else appendBody(html, sceneBreak, type, segments, block);
    }

    private String sentenceText(JsonNode block, String side, String text, JsonNode notes) {
        JsonNode spans = block.path(side + "_sense_spans");
        JsonNode characters = block.path(side + "_character_mentions");
        JsonNode sentences = block.path(side + "_sentences");
        JsonNode groups = block.path("sentence_alignment");
        if (!validSentenceMapping(block))
            return textWithNotes(text, notes, spans, characters, 0, text.codePointCount(0, text.length()));
        StringBuilder html = new StringBuilder();
        int cursor = 0;
        int length = text.codePointCount(0, text.length());
        for (int i = 0; i < sentences.size(); i++) {
            int start = sentences.get(i).path("start").asInt(-1);
            int end = sentences.get(i).path("end").asInt(-1);
            if (start < cursor || end <= start || end > length) return escapedText(text);
            html.append(escapedText(codePointSlice(text, cursor, start)));
            int matched = -1;
            for (int g = 0; g < groups.size(); g++) {
                JsonNode group = groups.get(g);
                if (group.path("primary").isEmpty() || group.path("secondary").isEmpty()) continue;
                for (JsonNode index : group.path(side)) {
                    if (index.asInt(-1) == i) matched = g;
                }
            }
            if (matched >= 0) {
                html.append("<span class=\"aligned-sentence\" role=\"button\" tabindex=\"0\" data-alignment=\"")
                        .append(block.path("chapter").asInt())
                        .append('-')
                        .append(block.path("sequence").asInt())
                        .append('-')
                        .append(matched)
                        .append("\">");
            }
            html.append(textWithNotes(text, notes, spans, characters, start, end));
            if (matched >= 0) html.append("</span>");
            cursor = end;
        }
        html.append(escapedText(codePointSlice(text, cursor, length)));
        return html.toString();
    }

    private String codePointSlice(String text, int start, int end) {
        return text.substring(text.offsetByCodePoints(0, start), text.offsetByCodePoints(0, end));
    }

    private String textWithSenses(String text, JsonNode spans, int start, int end) {
        if (spans == null || !spans.isArray() || spans.isEmpty()) return escapedText(codePointSlice(text, start, end));
        StringBuilder html = new StringBuilder();
        int cursor = start;
        for (JsonNode span : spans) {
            int from = span.path("start").asInt(-1);
            int to = span.path("end").asInt(-1);
            String key = span.path("senseId").asString("");
            if (from < cursor
                    || to <= from
                    || to > end
                    || !UUID_PATTERN.matcher(key).matches()) continue;
            // The pieces of one expression that other words come between share a number within the paragraph.
            int unit = span.path("unit").asInt(0);
            html.append(escapedText(codePointSlice(text, cursor, from)))
                    .append("<span data-sense-id=\"")
                    .append(HtmlUtils.htmlEscape(key));
            // A number is appended as a number: a string built from it reads as unescaped markup to SpotBugs.
            if (unit > 0) html.append("\" data-sense-unit=\"").append(unit);
            html.append("\">")
                    .append(escapedText(codePointSlice(text, from, to)))
                    .append("</span>");
            cursor = to;
        }
        return html.append(escapedText(codePointSlice(text, cursor, end))).toString();
    }

    private String textWithNotes(String text, JsonNode notes, JsonNode spans, JsonNode characters, int start, int end) {
        if (!notes.isArray() || notes.isEmpty()) return textWithCharacters(text, spans, characters, start, end);
        StringBuilder html = new StringBuilder();
        int cursor = start;
        for (JsonNode note : notes) {
            if (!note.path("start").isInt() || !note.path("end").isInt()) continue;
            int noteStart = note.path("start").asInt();
            int noteEnd = note.path("end").asInt();
            String quote = note.path("quote").asString();
            String body = note.path("body").asString();
            if (noteStart < cursor
                    || noteEnd > end
                    || noteStart >= noteEnd
                    || body.isBlank()
                    || body.length() > 500
                    || !codePointSlice(text, noteStart, noteEnd).equals(quote)) continue;
            html.append(textWithCharacters(text, spans, characters, cursor, noteStart));
            html.append("<span class=\"almonium-gloss\" role=\"button\" tabindex=\"0\" data-gloss-note=\"")
                    .append(HtmlUtils.htmlEscape(body))
                    .append("\">")
                    .append(textWithSenses(text, spans, noteStart, noteEnd))
                    .append("</span>");
            cursor = noteEnd;
        }
        html.append(textWithCharacters(text, spans, characters, cursor, end));
        return html.toString();
    }

    private String textWithCharacters(String text, JsonNode spans, JsonNode characters, int start, int end) {
        if (!characters.isArray() || characters.isEmpty()) return textWithSenses(text, spans, start, end);
        StringBuilder html = new StringBuilder();
        int cursor = start;
        for (JsonNode mention : characters) {
            if (!mention.path("start").isInt() || !mention.path("end").isInt()) continue;
            int from = mention.path("start").asInt();
            int to = mention.path("end").asInt();
            String name = mention.path("name").asString("");
            String body = mention.path("reminder").asString("");
            if (from < cursor
                    || to <= from
                    || to > end
                    || name.isBlank()
                    || name.length() > 120
                    || body.isBlank()
                    || body.length() > 800
                    || splitsSense(spans, from, to)) continue;
            html.append(textWithSenses(text, spans, cursor, from))
                    .append("<span class=\"almonium-character\" role=\"button\" tabindex=\"0\" data-character-name=\"")
                    .append(HtmlUtils.htmlEscape(name))
                    .append("\" data-character-reminder=\"")
                    .append(HtmlUtils.htmlEscape(body))
                    .append("\">")
                    .append(textWithSenses(text, spans, from, to))
                    .append("</span>");
            cursor = to;
        }
        return html.append(textWithSenses(text, spans, cursor, end)).toString();
    }

    private boolean splitsSense(JsonNode spans, int start, int end) {
        if (!spans.isArray()) return false;
        for (JsonNode span : spans) {
            int from = span.path("start").asInt(-1);
            int to = span.path("end").asInt(-1);
            if ((from < start && start < to) || (from < end && end < to)) return true;
        }
        return false;
    }

    /** Never render a clickable sentence whose opposite side cannot carry its counterpart. */
    private boolean validSentenceMapping(JsonNode block) {
        JsonNode groups = block.path("sentence_alignment");
        if (!groups.isArray() || groups.isEmpty()) return false;
        for (String side : List.of("primary", "secondary")) {
            JsonNode sentences = block.path(side + "_sentences");
            if (!sentences.isArray() || sentences.isEmpty()) return false;
            String text = block.path(side + "_text").asString();
            int length = text.codePointCount(0, text.length());
            int cursor = 0;
            for (JsonNode sentence : sentences) {
                if (!sentence.path("start").isInt() || !sentence.path("end").isInt()) return false;
                int start = sentence.path("start").asInt();
                int end = sentence.path("end").asInt();
                if (start < cursor || end <= start || end > length) return false;
                cursor = end;
            }
            boolean[] used = new boolean[sentences.size()];
            for (JsonNode group : groups) {
                if (!group.path("certain").isBoolean()
                        || !group.path("primary").isArray()
                        || !group.path("secondary").isArray()
                        || (group.path("primary").isEmpty()
                                && group.path("secondary").isEmpty())) return false;
                for (JsonNode index : group.path(side)) {
                    if (!index.isInt()) return false;
                    int value = index.asInt();
                    if (value < 0 || value >= used.length || used[value]) return false;
                    used[value] = true;
                }
            }
            for (boolean covered : used) if (!covered) return false;
        }
        return true;
    }
}
