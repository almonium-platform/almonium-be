package com.almonium.learning.lexicon.pages;

import com.almonium.config.properties.AppProperties;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import com.almonium.learning.lexicon.pages.DictionaryIndex.Language;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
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
    private final SpringTemplateEngine engine = new SpringTemplateEngine();
    private final String site;
    private final String clips;

    public DictionaryPages(AppProperties app, @Value("${app.lexicon.public-url}") String lexiconUrl) {
        site = app.getWebDomain();
        clips = lexiconUrl.replaceAll("/+$", "") + "/public/lexicon/clips/";
        var templates = new ClassLoaderTemplateResolver();
        templates.setCharacterEncoding("UTF-8");
        engine.setTemplateResolver(templates);
    }

    public record Link(String label, String path) {}

    public record Form(String text, String features) {}

    public record Directory(String code, String name, String nativeName, String coverage) {}

    public record Reading(String variety, String ipa, String reading, String note, String clip) {}

    public record Definition(
            String lemma,
            String part,
            String grammar,
            List<Reading> readings,
            List<SenseView> senses,
            List<Form> forms) {}

    private Context page(String title, String description, String path) {
        Context context = new Context(Locale.ENGLISH);
        context.setVariable("title", title + " | Almonium");
        context.setVariable("description", description);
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

    public String entry(LexiconEntryResponse entry, Language directory, List<BookExamplesResponse.Sense> examples) {
        String code = entry.language();
        String word = entry.text();
        String name = language(code);
        var context = page(
                word + " · " + name + " meaning and examples",
                word + " — " + entry.lexemes().getFirst().senses().getFirst().definition(),
                DictionaryIndex.path(code, word));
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
                "definitions", entry.lexemes().stream().map(this::definition).toList());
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

    private Definition definition(LexemeView lexeme) {
        var readings = lexeme.pronunciations().stream()
                .filter(p -> p.formId() == null)
                .map(this::reading)
                .toList();
        var forms = lexeme.forms().stream()
                .map(form -> new Form(form.form(), features(form.features())))
                .distinct()
                .toList();
        return new Definition(
                lexeme.lemma(),
                partOfSpeech(lexeme.pos()),
                features(lexeme.grammar()),
                readings,
                lexeme.senses(),
                forms);
    }

    private Reading reading(PronunciationView p) {
        String clip = p.clips().isEmpty() ? null : clips + p.clips().getFirst().id();
        return new Reading(p.variety(), p.phonemic(), p.reading(), p.context() != null ? p.context() : p.note(), clip);
    }

    private static String partOfSpeech(String code) {
        return switch (code) {
            case "NOUN" -> "noun";
            case "PROPN" -> "proper noun";
            case "VERB" -> "verb";
            case "ADJ" -> "adjective";
            case "ADV" -> "adverb";
            case "ADP" -> "preposition";
            case "AUX" -> "auxiliary verb";
            case "DET" -> "determiner";
            case "INTJ" -> "interjection";
            case "NUM" -> "numeral";
            case "PART" -> "particle";
            case "PRON" -> "pronoun";
            case "CONJ", "CCONJ", "SCONJ" -> "conjunction";
            default -> code.toLowerCase(Locale.ROOT);
        };
    }

    private static String features(Map<String, Object> features) {
        if (features == null) return "";
        return String.join(
                " · ",
                features.entrySet().stream()
                        .filter(feature -> !feature.getKey().equals("plural_class"))
                        .map(Map.Entry::getValue)
                        .filter(String.class::isInstance)
                        .map(value -> switch (value.toString()) {
                            case "Neut" -> "neuter";
                            case "Masc" -> "masculine";
                            case "Fem" -> "feminine";
                            case "Count" -> "countable";
                            case "Mass" -> "uncountable";
                            case "Sing" -> "singular";
                            case "Plur" -> "plural";
                            case "Nom" -> "nominative";
                            case "Gen" -> "genitive";
                            case "Acc" -> "accusative";
                            case "Dat" -> "dative";
                            case "Pres" -> "present";
                            case "Past" -> "past";
                            case "Part" -> "participle";
                            case "Inf" -> "infinitive";
                            default -> value.toString().replace('_', ' ');
                        })
                        .toList());
    }

    private String render(Context context) {
        return engine.process("dictionary/page.html", context);
    }
}
