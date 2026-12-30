package com.almonium.analyzer.analyzer.mapper;

import com.almonium.analyzer.analyzer.dto.DiscoverExampleResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverHomophoneResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverLexemeResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverPronunciationResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverSenseResponse;
import com.almonium.analyzer.analyzer.dto.IpaSegmentResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ClipView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.ExampleView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.FormView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.GlossView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.HomophoneView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.LexemeView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.PronunciationView;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.SenseView;
import com.almonium.learning.lexicon.pronunciation.WrittenSyllable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.springframework.stereotype.Component;

/**
 * Flattens a lexicon entry onto the Discover sheet, which has one list of senses and one of pronunciations; each
 * sense names the word it belongs to, and the words come beside them with what holds for the whole word. Senses are numbered across lexemes in order; pronunciations are the headword-level ones that
 * have a transcription or written reading, by variety then rank, each carrying its best clip (a verified one before an unverified one, which is the order the
 * lexicon already lists them in). A word with several lexemes (clear as adjective, verb and adverb) records the same
 * pronunciation on each, so one variety saying the same reading is shown once, with the best clip any lexeme has, and
 * with the numbers of every sense said that way: live gives /laɪv/ the adjective's senses and /lɪv/ the verb's, bow
 * gives /boʊ/ only the weapon's, while niche's two readings both carry all of its senses. Each carries its
 * transcription cut where it parts from the others ({@link TranscriptionDiff}), computed per response: from every
 * other variety's while the readings do not follow the meaning (design 5a), and otherwise only from its own variety's
 * readings for other senses (design 7a): the card then sets readings in columns by meaning, and the tint marks what
 * tells the columns apart, never two alternatives taken by the same senses.
 */
@Component
public class DiscoverLexiconMapper {
    public static final String PROVIDER = "lexicon";

    private static final Comparator<GlossView> EXACT_FIRST =
            Comparator.comparing((GlossView gloss) -> !Boolean.TRUE.equals(gloss.exact()));
    private static final Comparator<PronunciationView> VARIETY_THEN_RANK =
            Comparator.comparing(PronunciationView::variety).thenComparingInt(PronunciationView::rank);

    public List<DiscoverSenseResponse> toSenses(LexiconEntryResponse entry, String translationLanguage) {
        List<DiscoverSenseResponse> senses = new ArrayList<>();
        int lexemeIndex = 0;
        for (LexemeView lexeme : entry.lexemes()) {
            lexemeIndex++;
            String transcription = headwordPronunciations(lexeme)
                    .map(PronunciationView::phonemic)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
            for (SenseView sense : lexeme.senses()) {
                var glosses = glosses(sense, translationLanguage);
                senses.add(new DiscoverSenseResponse(
                        senses.size() + 1,
                        sense.key(),
                        lexeme.headword(),
                        lexeme.pos(),
                        transcription,
                        glosses.stream()
                                .map(DiscoverSenseResponse.Gloss::text)
                                .distinct()
                                .toList(),
                        sense.definition(),
                        sense.cefr(),
                        examples(sense, translationLanguage),
                        lexemeIndex,
                        orEmpty(sense.labels()),
                        orEmpty(sense.regions()),
                        orEmpty(sense.grammar()),
                        orEmpty(sense.frames()),
                        orEmpty(sense.collocations()),
                        orEmpty(sense.antonyms()).stream()
                                .map(antonym -> String.valueOf(antonym.get("lemma")))
                                .toList(),
                        orEmpty(sense.antonyms()).stream()
                                .map(antonym -> Objects.toString(antonym.get("pos"), ""))
                                .toList(),
                        sense.standardAlternative(),
                        orEmpty(sense.spellings()),
                        orEmpty(sense.patterns()),
                        orEmpty(sense.cues()).stream()
                                .map(c -> new DiscoverSenseResponse.Cue(c.kind(), c.text(), c.difficulty()))
                                .toList(),
                        glosses,
                        sense.noWord() == null ? null : sense.noWord().get(translationLanguage)));
            }
        }
        return senses;
    }

    /**
     * The words behind the senses, numbered as {@link #toSenses} names them, with what holds for the whole word. A
     * form or a relation that belongs to some senses only names them by the sheet's numbers.
     */
    public List<DiscoverLexemeResponse> toLexemes(LexiconEntryResponse entry) {
        List<DiscoverLexemeResponse> lexemes = new ArrayList<>();
        int senseCount = 0;
        for (LexemeView lexeme : entry.lexemes()) {
            int first = senseCount + 1;
            senseCount += lexeme.senses().size();
            Map<UUID, Integer> numbers = new LinkedHashMap<>();
            for (SenseView sense : lexeme.senses()) {
                numbers.put(sense.key(), first + numbers.size());
            }
            int last = senseCount;
            lexemes.add(new DiscoverLexemeResponse(
                    lexemes.size() + 1,
                    lexeme.id(),
                    lexeme.lemma(),
                    lexeme.pos(),
                    lexeme.kind(),
                    orEmpty(lexeme.grammar()),
                    orEmpty(lexeme.spellings()),
                    lexeme.forms().stream()
                            .map(form -> new DiscoverLexemeResponse.Form(
                                    form.form(),
                                    orEmpty(form.features()),
                                    orEmpty(form.varieties()),
                                    orEmpty(form.senseKeys()).stream()
                                            .map(numbers::get)
                                            .filter(Objects::nonNull)
                                            .toList(),
                                    lexeme.pronunciations().stream()
                                            .filter(p -> form.id() != null
                                                    && form.id().equals(p.formId())
                                                    && p.phonemic() != null)
                                            .collect(java.util.stream.Collectors.toMap(
                                                    PronunciationView::variety, PronunciationView::phonemic)),
                                    form.reading(),
                                    form.notation(),
                                    form.note(),
                                    form.frequency()))
                            .toList(),
                    lexeme.relations().stream()
                            .map(relation -> new DiscoverLexemeResponse.Relation(
                                    relation.type(),
                                    relation.lemma(),
                                    relation.pos(),
                                    relation.lexemeId(),
                                    relation.evidence(),
                                    orEmpty(relation.senses()).stream()
                                            .map(position -> first + position - 1)
                                            .filter(number -> number <= last)
                                            .toList(),
                                    relation.features()))
                            .toList(),
                    orEmpty(lexeme.components()),
                    lexeme.separable(),
                    orEmpty(lexeme.parts()).stream()
                            .map(part -> new DiscoverLexemeResponse.Part(part.text(), part.gloss(), part.role()))
                            .toList()));
        }
        return lexemes;
    }

    private static <T> List<T> orEmpty(List<T> list) {
        return list == null ? List.of() : list;
    }

    private static Map<String, Object> orEmpty(Map<String, Object> map) {
        return map == null ? Map.of() : map;
    }

    /**
     * The words said like the sheet's word, one row a spelling, gathering the varieties and the senses (numbered as
     * {@link #toSenses} numbers them) of every lexeme that sounds like it.
     */
    public List<DiscoverHomophoneResponse> toHomophones(LexiconEntryResponse entry) {
        Map<String, Set<String>> varieties = new LinkedHashMap<>();
        Map<String, Set<Integer>> senses = new LinkedHashMap<>();
        int senseCount = 0;
        for (LexemeView lexeme : entry.lexemes()) {
            int first = senseCount + 1;
            senseCount += lexeme.senses().size();
            for (HomophoneView homophone : lexeme.homophones()) {
                varieties
                        .computeIfAbsent(homophone.lemma(), word -> new TreeSet<>())
                        .addAll(homophone.varieties());
                Set<Integer> numbers = senses.computeIfAbsent(homophone.lemma(), word -> new TreeSet<>());
                IntStream.rangeClosed(first, senseCount).forEach(numbers::add);
            }
        }
        return varieties.entrySet().stream()
                .map(word -> new DiscoverHomophoneResponse(
                        word.getKey(), List.copyOf(word.getValue()), List.copyOf(senses.get(word.getKey()))))
                .toList();
    }

    public record FormMatch(UUID sense, List<DiscoverPronunciationResponse> readings) {}

    /**
     * What the reader's word is as a form: how the form is said, and the sense it can only be. A form carries a
     * transcription for each variety, or only its spelling with the stress marked (the Italian àbitano under abitare),
     * which is then given as its reading.
     *
     * <p>A spelling shared with a headword or another inflection needs independent evidence to disambiguate it. Where
     * the word also names a lexeme (couvent the convent, beside ils couvent of couver), the forms of the other lexemes
     * are still given their sound, but not marked as the one the passage holds and with no sense chosen: the passage
     * has not said which word it is. Two lexemes that say the spelling differently (capitàno of capitanare, càpitano
     * of capitare) are both given, unmarked, each with its senses; two sounds within one lexeme and variety give none.
     * Once the passage has said the sense ({@code confirmed}), only that sense's lexeme is read.
     */
    public FormMatch matchForm(LexiconEntryResponse entry, String surface, UUID confirmed) {
        return matchForm(entry, surface, confirmed, null);
    }

    public FormMatch matchForm(LexiconEntryResponse entry, String surface, UUID confirmed, String verbForm) {
        var possible = new TreeSet<UUID>();
        var said = new LinkedHashMap<String, List<DiscoverPronunciationResponse>>();
        boolean named = false;
        int offset = 0;
        for (var word : entry.lexemes()) {
            Map<UUID, Integer> numbers = new LinkedHashMap<>();
            for (var sense : word.senses()) numbers.put(sense.key(), ++offset);
            if (confirmed != null && !numbers.containsKey(confirmed)) continue;
            boolean sameSpelling = names(word, surface);
            boolean past = confirmed != null
                    && "en".equals(entry.language())
                    && "VERB".equals(word.pos())
                    && ("past".equals(verbForm) || "participle".equals(verbForm));
            if (sameSpelling && !past) {
                named = true;
                continue;
            }
            var sounds = new LinkedHashMap<String, DiscoverPronunciationResponse>();
            var ambiguous = new TreeSet<String>();
            for (var form : word.forms()) {
                if (!form.form().equalsIgnoreCase(surface)) continue;
                if (sameSpelling) {
                    if (form.features() == null
                            || !"Past".equals(form.features().get("Tense"))) continue;
                    var shape = form.features().get("VerbForm");
                    if (shape instanceof String shapes
                            && !List.of(shapes.split(",")).contains("participle".equals(verbForm) ? "Part" : "Fin"))
                        continue;
                }
                var keys = orEmpty(form.senseKeys());
                if (confirmed != null && !keys.isEmpty() && !keys.contains(confirmed)) continue;
                var applicable = numbers.keySet().stream()
                        .filter(key -> keys.isEmpty() || keys.contains(key))
                        .toList();
                if (applicable.isEmpty()) continue;
                possible.addAll(applicable);
                var indexes = applicable.stream().map(numbers::get).toList();
                for (var reading : readingsOf(entry.language(), word, form, indexes)) {
                    var previous = sounds.get(reading.variety());
                    if (previous != null && !sameSound(previous, reading)) ambiguous.add(reading.variety());
                    else sounds.merge(reading.variety(), reading, DiscoverLexiconMapper::merged);
                }
            }
            sounds.keySet().removeAll(ambiguous);
            sounds.forEach((variety, reading) -> {
                var others = said.computeIfAbsent(variety, key -> new ArrayList<>());
                for (int at = 0; at < others.size(); at++) {
                    if (!sameSound(others.get(at), reading)) continue;
                    others.set(at, merged(others.get(at), reading));
                    return;
                }
                others.add(reading);
            });
        }
        boolean known = !named;
        var readings = said.values().stream()
                .flatMap(sounds ->
                        sounds.stream().map(sound -> known && sounds.size() == 1 ? sound : sound.notMarked()))
                .toList();
        return new FormMatch(known && possible.size() == 1 ? possible.first() : null, readings);
    }

    /**
     * How a listed form is said: its transcription in each variety, or, where it has none, its stressed spelling in
     * the one variety the lexeme is transcribed in.
     */
    private List<DiscoverPronunciationResponse> readingsOf(
            String language, LexemeView word, FormView form, List<Integer> senses) {
        var transcribed = word.pronunciations().stream()
                .filter(sound -> form.id() != null && form.id().equals(sound.formId()) && sound.phonemic() != null)
                .map(sound ->
                        toPronunciation(language, form.form(), sound, senses).forForm(form.form()))
                .toList();
        if (!transcribed.isEmpty() || form.reading() == null) return transcribed;
        var varieties = headwordPronunciations(word)
                .map(PronunciationView::variety)
                .distinct()
                .toList();
        if (varieties.size() != 1) return List.of();
        return List.of(new DiscoverPronunciationResponse(
                varieties.getFirst(),
                null,
                null,
                null,
                null,
                null,
                senses,
                true,
                form.form(),
                new DiscoverPronunciationResponse.Details(form.reading(), form.notation(), null, null, null)));
    }

    private static boolean names(LexemeView lexeme, String surface) {
        return lexeme.lemma().equalsIgnoreCase(surface) || lexeme.headword().equalsIgnoreCase(surface);
    }

    /** Two readings of one variety that are written the same way: the same transcription and stressed spelling. */
    public static boolean sameSound(DiscoverPronunciationResponse first, DiscoverPronunciationResponse second) {
        return Objects.equals(first.ipa(), second.ipa())
                && Objects.equals(
                        first.details() == null ? null : first.details().reading(),
                        second.details() == null ? null : second.details().reading());
    }

    public List<DiscoverPronunciationResponse> toPronunciations(LexiconEntryResponse entry) {
        return toPronunciations(entry, Set.of());
    }

    /** {@code saidHere} are the readings the reader's passage calls for; each is marked as matching it. */
    public List<DiscoverPronunciationResponse> toPronunciations(LexiconEntryResponse entry, Set<UUID> saidHere) {
        return toPronunciations(entry, saidHere, null);
    }

    /**
     * How the reader's word is said. Where {@code surface} is the headword or lemma of some of the lexemes, only they
     * are read: the other lexemes are there because they list the word as a form (they for them, couver for couvent),
     * and the sound of their headword is not a way the reader's word is said. Their form's own sound comes from
     * {@link #matchForm}.
     */
    public List<DiscoverPronunciationResponse> toPronunciations(
            LexiconEntryResponse entry, Set<UUID> saidHere, String surface) {
        record Said(String lemma, PronunciationView pronunciation, List<Integer> senses) {}
        List<Said> said = new ArrayList<>();
        boolean named = surface != null && entry.lexemes().stream().anyMatch(lexeme -> names(lexeme, surface));
        int senseCount = 0;
        for (LexemeView lexeme : entry.lexemes()) {
            List<Integer> senses = IntStream.rangeClosed(
                            senseCount + 1, senseCount + lexeme.senses().size())
                    .boxed()
                    .toList();
            senseCount += senses.size();
            if (named && !names(lexeme, surface)) continue;
            headwordPronunciations(lexeme)
                    .forEach(pronunciation -> said.add(new Said(lexeme.lemma(), pronunciation, senses)));
        }
        record Reading(String variety, String ipa, String context, DiscoverPronunciationResponse.Details details) {}
        Map<Reading, DiscoverPronunciationResponse> byVarietyAndIpa = new LinkedHashMap<>();
        said.stream()
                .sorted(Comparator.comparing(Said::pronunciation, VARIETY_THEN_RANK))
                .map(each -> {
                    var reading = toPronunciation(entry.language(), each.lemma(), each.pronunciation(), each.senses());
                    return saidHere.contains(each.pronunciation().id()) ? reading.matchedInContext() : reading;
                })
                .forEach(pronunciation -> byVarietyAndIpa.merge(
                        new Reading(
                                pronunciation.variety(),
                                pronunciation.ipa(),
                                pronunciation.context(),
                                pronunciation.details()),
                        pronunciation,
                        DiscoverLexiconMapper::merged));
        List<DiscoverPronunciationResponse> pronunciations = List.copyOf(byVarietyAndIpa.values());
        List<List<IpaSegmentResponse>> segments = TranscriptionDiff.segments(
                pronunciations.stream().map(DiscoverPronunciationResponse::ipa).toList(),
                entry.language(),
                followsMeaning(pronunciations)
                        ? (first, second) -> apart(pronunciations.get(first), pronunciations.get(second))
                        : (first, second) -> true);
        List<DiscoverPronunciationResponse> cut = new ArrayList<>();
        for (int index = 0; index < pronunciations.size(); index++) {
            cut.add(pronunciations.get(index).withSegments(segments.get(index)));
        }
        return List.copyOf(cut);
    }

    /** Whether some reading is said for fewer than all the senses that have one, so the card groups them by meaning. */
    private static boolean followsMeaning(List<DiscoverPronunciationResponse> pronunciations) {
        long said = pronunciations.stream()
                .flatMap(pronunciation -> pronunciation.senses().stream())
                .distinct()
                .count();
        return pronunciations.stream()
                .anyMatch(pronunciation -> pronunciation.senses().size() < said);
    }

    /** Two readings of one variety said for different senses, so at least one column holds one and not the other. */
    private static boolean apart(DiscoverPronunciationResponse first, DiscoverPronunciationResponse second) {
        return first.variety().equals(second.variety()) && !first.senses().equals(second.senses());
    }

    /** One variety's IPA recorded by two lexemes: the better clip, said for both lexemes' senses. */
    private static DiscoverPronunciationResponse merged(
            DiscoverPronunciationResponse first, DiscoverPronunciationResponse second) {
        DiscoverPronunciationResponse clipped = betterClip(first, second);
        List<Integer> senses = Stream.concat(first.senses().stream(), second.senses().stream())
                .distinct()
                .sorted()
                .toList();
        var both = clipped.withSenses(senses);
        return first.matchesContext() || second.matchesContext() ? both.matchedInContext() : both;
    }

    private static DiscoverPronunciationResponse betterClip(
            DiscoverPronunciationResponse first, DiscoverPronunciationResponse second) {
        return clipRank(second) > clipRank(first) ? second : first;
    }

    private static int clipRank(DiscoverPronunciationResponse pronunciation) {
        if (pronunciation.clipUrl() == null) return 0;
        return "verified".equals(pronunciation.clipStatus()) ? 2 : 1;
    }

    private Stream<PronunciationView> headwordPronunciations(LexemeView lexeme) {
        return lexeme.pronunciations().stream()
                .filter(pronunciation -> pronunciation.formId() == null
                        && (pronunciation.phonemic() != null || pronunciation.reading() != null));
    }

    private DiscoverPronunciationResponse toPronunciation(
            String language, String word, PronunciationView pronunciation, List<Integer> senses) {
        ClipView best =
                pronunciation.clips().isEmpty() ? null : pronunciation.clips().getFirst();
        return new DiscoverPronunciationResponse(
                pronunciation.variety(),
                pronunciation.phonemic(),
                pronunciation.context(),
                best == null ? null : best.url(),
                best == null ? null : best.status(),
                null,
                senses,
                false,
                null,
                pronunciation.reading() == null
                                && pronunciation.note() == null
                                && pronunciation.spelling() == null
                                && pronunciation.accent() == null
                        ? null
                        : new DiscoverPronunciationResponse.Details(
                                pronunciation.reading(),
                                pronunciation.notation(),
                                pronunciation.accent(),
                                pronunciation.spelling(),
                                pronunciation.note()),
                null,
                WrittenSyllable.of(
                        language,
                        pronunciation.spelling() != null ? pronunciation.spelling() : word,
                        pronunciation.phonemic()));
    }

    private List<DiscoverSenseResponse.Gloss> glosses(SenseView sense, String translationLanguage) {
        return sense.glosses().getOrDefault(translationLanguage, List.of()).stream()
                .sorted(EXACT_FIRST)
                .filter(g -> g.text() != null && !g.text().isBlank())
                .map(g -> new DiscoverSenseResponse.Gloss(g.text(), g.exact(), g.collidesWith(), g.when()))
                .distinct()
                .toList();
    }

    private List<DiscoverExampleResponse> examples(SenseView sense, String translationLanguage) {
        return sense.examples().stream()
                .map(example -> toExample(example, translationLanguage))
                .toList();
    }

    private DiscoverExampleResponse toExample(ExampleView example, String translationLanguage) {
        return new DiscoverExampleResponse(
                example.text(),
                example.translation() == null ? null : example.translation().get(translationLanguage));
    }
}
