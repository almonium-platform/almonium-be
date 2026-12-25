package com.almonium.learning.lexicon.pages;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.door.Dictionary.LanguageRevision;
import com.almonium.learning.lexicon.door.Dictionary.PublishedWord;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;
import org.springframework.web.util.UriUtils;

/** One immutable snapshot for browsing and crawling. Build replacements off the request path. */
@Service
@RequiredArgsConstructor
public class DictionaryIndex {
    static final int BATCH = 10_000;
    private static final Comparator<String> ORDER =
            String.CASE_INSENSITIVE_ORDER.thenComparing(Comparator.naturalOrder());
    private static final String HEADER = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";
    private static final String NS = " xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n";

    private final Dictionary dictionary;
    private final AppProperties app;
    private volatile Map<String, Language> snapshot;

    public record Language(
            String code, String revision, List<String> words, Map<String, Integer> initials, List<String> sitemaps) {
        public boolean contains(String word) {
            return Collections.binarySearch(words, word, ORDER) >= 0;
        }
    }

    public boolean ready() {
        return snapshot != null;
    }

    public Map<String, Language> languages() {
        var current = snapshot;
        return current == null ? Map.of() : current;
    }

    public synchronized void refresh() {
        var current = languages();
        Map<String, Language> next = new TreeMap<>();
        for (LanguageRevision revision : dictionary.sitemapRevisions()) {
            String code = revision.language();
            if (!code.matches("[a-z]{2,3}")) continue;
            Language previous = current.get(code);
            Language language =
                    previous != null && previous.revision().equals(revision.revision()) ? previous : build(revision);
            if (!language.words().isEmpty()) next.put(code, language);
        }
        snapshot = Collections.unmodifiableMap(next);
    }

    private Language build(LanguageRevision revision) {
        String code = revision.language();
        List<String> words = new ArrayList<>();
        List<String> maps = new ArrayList<>();
        String after = "";
        while (true) {
            var batch = dictionary.sitemapWords(code, after, BATCH);
            if (batch.isEmpty()) break;
            StringBuilder xml = new StringBuilder(HEADER).append("<urlset").append(NS);
            int previous = words.size();
            for (PublishedWord word : batch) {
                if (!addressable(word.headword())) continue;
                words.add(word.headword());
                xml.append("<url><loc>")
                        .append(url(path(code, word.headword())))
                        .append("</loc><lastmod>")
                        .append(word.modified())
                        .append("</lastmod></url>\n");
            }
            if (words.size() > previous) maps.add(xml.append("</urlset>\n").toString());
            if (batch.size() < BATCH) break;
            String last = batch.getLast().headword();
            if (after.equals(last)) throw new IllegalStateException("Dictionary cursor did not advance");
            after = last;
        }
        words.sort(ORDER);
        Map<String, Integer> initials = new LinkedHashMap<>();
        for (int i = 0; i < words.size(); i++) {
            int letter = Character.toUpperCase(words.get(i).codePointAt(0));
            if (Character.isLetter(letter)) initials.putIfAbsent(Character.toString(letter), i);
        }
        return new Language(
                code,
                revision.revision(),
                List.copyOf(words),
                Collections.unmodifiableMap(initials),
                List.copyOf(maps));
    }

    /** A single URL segment that the browser, reverse proxy and Spring firewall all accept. */
    public static boolean addressable(String word) {
        return !word.isBlank()
                && word.length() <= 200
                && !word.equals(".")
                && !word.equals("..")
                && word.chars().noneMatch(c -> Character.isISOControl(c) || "/\\;%".indexOf(c) >= 0);
    }

    public static String path(String language, String word) {
        return "/dictionary/" + language + "/" + UriUtils.encode(word, StandardCharsets.UTF_8);
    }

    /** The one index to submit: the books sitemap's files ({@code bookFiles} of them), then the dictionary's. */
    public String sitemapIndex(int bookFiles) {
        StringBuilder xml = new StringBuilder(HEADER).append("<sitemapindex").append(NS);
        appendMap(xml, "/sitemap-books.xml");
        for (int file = 2; file <= bookFiles; file++) {
            appendMap(xml, "/sitemap-books-" + file + ".xml");
        }
        var languages = languages();
        if (!languages.isEmpty()) appendMap(xml, "/sitemap-dictionary.xml");
        languages.forEach((code, language) -> {
            for (int part = 1; part <= language.sitemaps().size(); part++) {
                appendMap(xml, "/sitemap-dictionary-" + code + "-" + part + ".xml");
            }
        });
        return xml.append("</sitemapindex>\n").toString();
    }

    private void appendMap(StringBuilder xml, String path) {
        xml.append("<sitemap><loc>").append(url(path)).append("</loc></sitemap>\n");
    }

    private String url(String path) {
        return HtmlUtils.htmlEscape(app.getWebDomain() + path);
    }

    public String directorySitemap() {
        StringBuilder xml = new StringBuilder(HEADER).append("<urlset").append(NS);
        xml.append("<url><loc>").append(url("/dictionary")).append("</loc></url>\n");
        languages()
                .keySet()
                .forEach(code -> xml.append("<url><loc>")
                        .append(url("/dictionary/" + code))
                        .append("</loc></url>\n"));
        return xml.append("</urlset>\n").toString();
    }

    public Optional<String> sitemap(String code, int part) {
        var language = languages().get(code);
        if (language == null || part < 1 || part > language.sitemaps().size()) return Optional.empty();
        return Optional.of(language.sitemaps().get(part - 1));
    }
}
