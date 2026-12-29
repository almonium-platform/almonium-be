package com.almonium.learning.lexicon.pages;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import com.almonium.learning.lexicon.pages.DictionaryIndex.Language;
import com.almonium.learning.lexicon.pronunciation.WrittenSyllable;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.time.Year;
import java.time.ZoneOffset;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

/** Render public HTML independently of the signed-in Discover experience. */
@Component
public class DictionaryPages {
    public static final int PAGE_SIZE = 120;
    private static final int EARLY_BELOW = 1_000;
    /** A shared link names a meaning by the start of its key: short enough to read, and it outlives a reordering. */
    private static final int SHARED_KEY = 8;

    private final SpringTemplateEngine engine = new SpringTemplateEngine();
    private final DictionaryPreview preview;
    private final String site;
    private final String clips;
    private final String analyticsKey;
    private final String extension;

    public DictionaryPages(
            AppProperties app, @Value("${app.lexicon.public-url}") String lexiconUrl, DictionaryPreview preview) {
        this.preview = preview;
        site = app.getWebDomain();
        analyticsKey = app.getAnalyticsKey();
        extension = app.getChromeStoreUrl();
        clips = lexiconUrl.replaceAll("/+$", "") + "/public/lexicon/clips/";
        var templates = new ClassLoaderTemplateResolver();
        templates.setCharacterEncoding("UTF-8");
        engine.setTemplateResolver(templates);
    }

    public record Link(String label, String path) {}

    public record Form(String text, String features) {}

    public record Directory(String code, String name, String nativeName, String coverage) {}

    public record Reading(
            String variety,
            String tag,
            String ipa,
            String reading,
            String note,
            String clip,
            List<WrittenSyllable> syllables) {}

    /** Only share text across accents of one reading. Alternatives and contextual readings keep their own lines. */
    public record Pronunciations(List<Reading> accents, List<WrittenSyllable> syllables, String ipa) {
        static Pronunciations of(List<Reading> accents) {
            if (accents.size() < 2
                    || accents.stream().map(Reading::variety).distinct().count() != accents.size()
                    || accents.stream().anyMatch(r -> r.note() != null || r.reading() != null)) {
                return new Pronunciations(accents, null, null);
            }
            var first = accents.getFirst();
            boolean sameGuide = accents.stream().allMatch(r -> Objects.equals(r.syllables(), first.syllables()));
            boolean sameSound = sameGuide && accents.stream().allMatch(r -> Objects.equals(r.ipa(), first.ipa()));
            return new Pronunciations(accents, sameGuide ? first.syllables() : null, sameSound ? first.ipa() : null);
        }
    }

    public record Definition(
            String lemma,
            String part,
            String grammar,
            Pronunciations sounds,
            List<SenseView> senses,
            List<Form> forms) {}

    /** The meaning a link points at, with the word it belongs to; {@code named} is false when the link names none. */
    private record Shared(LexemeView lexeme, SenseView sense, boolean named) {
        static Shared of(LexiconEntryResponse entry, String key) {
            if (key != null && key.length() >= SHARED_KEY) {
                for (var lexeme : entry.lexemes())
                    for (var sense : lexeme.senses())
                        if (sense.key() != null && sense.key().toString().startsWith(key.toLowerCase(Locale.ROOT)))
                            return new Shared(lexeme, sense, true);
            }
            var first = entry.lexemes().getFirst();
            return new Shared(first, first.senses().getFirst(), false);
        }

        String key() {
            return sense.key().toString().substring(0, SHARED_KEY);
        }

        String kind(String language) {
            return DictionaryLabels.partOfSpeech(lexeme.pos()) + " · " + language;
        }
    }

    /** The picture for a link to this word, or to one meaning of it. */
    public byte[] preview(LexiconEntryResponse entry, String senseKey) {
        var shared = Shared.of(entry, senseKey);
        var examples = shared.sense().examples();
        return preview.render(
                entry.text(),
                shared.kind(language(entry.language())),
                shared.sense().cefr(),
                shared.sense().definition(),
                examples == null || examples.isEmpty()
                        ? null
                        : examples.getFirst().text());
    }

    private Context page(String title, String description, String path) {
        Context context = new Context(Locale.ENGLISH);
        context.setVariable("title", title + " | Almonium");
        context.setVariable("description", description);
        context.setVariable("year", Year.now(ZoneOffset.UTC).getValue());
        context.setVariable("canonical", path == null ? null : site + path);
        return context;
    }

    private static String language(String code) {
        return Locale.forLanguageTag(code).getDisplayLanguage(Locale.ENGLISH);
    }

    public String directory(Map<String, Language> languages) {
        var context = page(
                "Dictionary",
                "Browse Almonium dictionaries by language for definitions, examples, pronunciation and word forms.",
                "/dictionary");
        context.setVariable(
                "directories",
                languages.values().stream()
                        .sorted(Comparator.comparingInt(
                                        (Language lang) -> lang.words().size())
                                .reversed()
                                .thenComparing(Language::code))
                        .map(this::directoryCard)
                        .toList());
        return render(context);
    }

    private Directory directoryCard(Language language) {
        var locale = Locale.forLanguageTag(language.code());
        int count = language.words().size();
        String coverage = count == 1
                ? "1 entry"
                : NumberFormat.getIntegerInstance(Locale.ENGLISH).format(count) + " entries";
        if (count < EARLY_BELOW) coverage += " · Early coverage";
        return new Directory(language.code(), language(language.code()), locale.getDisplayLanguage(locale), coverage);
    }

    public String browse(Language language, int number) {
        String code = language.code();
        String name = language(code);
        List<String> words = language.words();
        int start = (number - 1) * PAGE_SIZE;
        var slice = words.subList(start, Math.min(start + PAGE_SIZE, words.size()));
        String range = slice.getFirst() + " – " + slice.getLast();
        var context = page(
                name + " dictionary · " + range,
                "Browse " + name + " words from " + range + " with definitions and examples.",
                browsePath(code, number));
        context.setVariable("code", code);
        context.setVariable("language", name);
        context.setVariable("range", range);
        context.setVariable("start", start);
        context.setVariable(
                "initials",
                language.initials().entrySet().stream()
                        .map(initial -> {
                            int offset = initial.getValue();
                            return new Link(
                                    initial.getKey(), browsePath(code, offset / PAGE_SIZE + 1) + "#word-" + offset);
                        })
                        .toList());
        context.setVariable(
                "words",
                slice.stream()
                        .map(word -> new Link(word, DictionaryIndex.path(code, word)))
                        .toList());
        context.setVariable("previous", number == 1 ? null : browsePath(code, number - 1));
        context.setVariable("next", start + PAGE_SIZE < words.size() ? browsePath(code, number + 1) : null);
        context.setVariable("number", number);
        context.setVariable("total", Math.ceilDiv(words.size(), PAGE_SIZE));
        return render(context);
    }

    private static String browsePath(String code, int page) {
        return "/dictionary/" + code + (page == 1 ? "" : "?page=" + page);
    }

    public String entry(
            LexiconEntryResponse entry,
            Language directory,
            List<BookExamplesResponse.Sense> examples,
            String senseKey,
            boolean viaShare) {
        String code = entry.language();
        String word = entry.text();
        String name = language(code);
        String path = DictionaryIndex.path(code, word);
        var shared = Shared.of(entry, senseKey);
        var context = page(
                shared.named() ? word + ", " + shared.kind(name) : word + " · " + name + " meaning and examples",
                word + " — " + shared.sense().definition(),
                path);
        // Search engines keep the one page of the word. A messenger reads og:url as the link itself, so it keeps the
        // meaning, or the mark that says a word's link was shared.
        String meaning = shared.named() ? "?sense=" + shared.key() : "";
        context.setVariable("shareUrl", site + path + (viaShare && meaning.isEmpty() ? "?via=share" : meaning));
        context.setVariable("analytics", analyticsKey);
        context.setVariable("extension", extension);
        context.setVariable("picture", site + path + "/preview.png" + meaning);
        context.setVariable("sharedSense", shared.named() ? shared.sense() : null);
        context.setVariable("code", code);
        context.setVariable("language", name);
        context.setVariable("word", word);
        context.setVariable(
                "passages",
                examples.stream()
                        .collect(Collectors.toMap(
                                BookExamplesResponse.Sense::senseKey,
                                sense -> sense.examples().stream()
                                        .map(DictionaryPassage::from)
                                        .toList())));
        context.setVariable(
                "discover", "/discover/" + code + "?text=" + URLEncoder.encode(word, StandardCharsets.UTF_8));
        context.setVariable(
                "definitions",
                entry.lexemes().stream().map(lexeme -> definition(lexeme, code)).toList());
        var related = entry.lexemes().stream()
                .flatMap(lexeme -> Stream.concat(
                        lexeme.relations().stream().map(r -> r.lemma()),
                        lexeme.homophones().stream().map(h -> h.lemma())))
                .filter(lemma -> directory != null && lemma != null && !word.equals(lemma) && directory.contains(lemma))
                .distinct()
                .limit(12)
                .map(lemma -> new Link(lemma, DictionaryIndex.path(code, lemma)))
                .toList();
        context.setVariable("related", related);
        return render(context);
    }

    public String missing() {
        return render(page("Entry unavailable", "Browse the published dictionary.", null));
    }

    private Definition definition(LexemeView lexeme, String language) {
        var readings = lexeme.pronunciations().stream()
                .filter(p -> p.formId() == null)
                .map(p -> reading(language, lexeme.lemma(), p))
                .toList();
        var forms = lexeme.forms().stream()
                .map(form -> new Form(form.form(), DictionaryLabels.form(form.features(), language)))
                .distinct()
                .toList();
        return new Definition(
                lexeme.lemma(),
                DictionaryLabels.partOfSpeech(lexeme.pos()),
                DictionaryLabels.grammar(lexeme.grammar()),
                Pronunciations.of(readings),
                lexeme.senses(),
                forms);
    }

    private Reading reading(String language, String lemma, PronunciationView p) {
        String clip = p.clips().isEmpty() ? null : clips + p.clips().getFirst().id();
        return new Reading(
                DictionaryLabels.variety(p.variety()),
                p.variety() == null || p.variety().isBlank() ? language : p.variety(),
                p.phonemic(),
                p.reading(),
                p.context() != null ? p.context() : p.note(),
                clip,
                WrittenSyllable.of(language, p.spelling() != null ? p.spelling() : lemma, p.phonemic()));
    }

    private String render(Context context) {
        return engine.process("dictionary/page.html", context);
    }
}
