package com.almonium.card.deck.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.deck.dto.response.SharedCardView;
import com.almonium.card.deck.dto.response.SharedWordDto;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse;
import com.almonium.learning.lexicon.dto.response.LexiconEntryResponse.GlossView;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CardQuizServiceTest {
    private final Dictionary dictionary = mock(Dictionary.class);
    private final SharedLinkService shares = mock(SharedLinkService.class);
    private final CardQuizService quizzes = new CardQuizService(shares, dictionary);
    private final UUID publicId = UUID.randomUUID();

    private void card(List<String> translations, List<Dictionary.DeckSense> pool) {
        var word = new SharedWordDto(UUID.randomUUID(), "mer", null, null, translations, List.of(), null);
        when(shares.viewCard(publicId)).thenReturn(new SharedCardView(Language.FR, word, null));
        var sense = mock(LexiconEntryResponse.SenseView.class);
        when(sense.definition()).thenReturn("Une vaste étendue d’eau salée");
        when(sense.glosses())
                .thenReturn(Map.of(
                        "en",
                        List.of(new GlossView("sea", true, null, null), new GlossView("ocean", true, null, null))));
        var lexeme = mock(LexiconEntryResponse.LexemeView.class);
        when(lexeme.pos()).thenReturn("NOUN");
        when(lexeme.senses()).thenReturn(List.of(sense));
        when(dictionary.lookup("fr", "mer"))
                .thenReturn(Optional.of(new LexiconEntryResponse("fr", "mer", List.of(lexeme))));
        when(dictionary.deck(eq("fr"), anyString(), eq(Map.of("pos", List.of("NOUN"))), eq(0), eq(50)))
                .thenReturn(new Dictionary.DeckPage(pool.size(), pool));
    }

    private static Dictionary.DeckSense option(String word, String gloss) {
        return new Dictionary.DeckSense(UUID.randomUUID(), word, "NOUN", "A1", "", null, gloss);
    }

    @Test
    void sameRoundHasFourStableChoicesWithoutDuplicatesOrOtherMeaningsOfTheWord() {
        card(
                List.of("sea"),
                List.of(
                        option("mer", "water"),
                        option("océan", "Ocean"),
                        option("sable", "sand"),
                        option("plage", "beach"),
                        option("grève", "Beach"),
                        option("vague", "wave, ripple")));
        var question = quizzes.question(publicId, 72).orElseThrow();
        assertThat(question.reverse()).isFalse();
        assertThat(question.prompt()).isEqualTo("mer");
        assertThat(question.choices())
                .extracting(String::toLowerCase)
                .containsExactlyInAnyOrder("sea", "beach", "sand", "wave");
        assertThat(quizzes.question(publicId, 72)).contains(question);
        verify(dictionary, times(2)).deck("fr", "en", Map.of("pos", List.of("NOUN")), 0, 50);
    }

    @Test
    void untaggedTranslationOrDictionaryDefinitionCanAskForTheOriginalWord() {
        var pool = List.of(option("sable", null), option("plage", null), option("vague", null));
        card(List.of("море"), pool);
        var question = quizzes.question(publicId, 12).orElseThrow();
        assertThat(question.reverse()).isTrue();
        assertThat(question.prompt()).isEqualTo("море");
        assertThat(question.choices()).containsExactlyInAnyOrder("mer", "vague", "sable", "plage");
        card(List.of(), pool);
        assertThat(quizzes.question(publicId, 42).orElseThrow().prompt()).isEqualTo("Une vaste étendue d’eau salée");
    }

    @Test
    void samplesBeyondTheMostCommonWordsWithinTheMatchedLevel() {
        var pool = List.of(option("sable", null), option("plage", null), option("vague", null));
        card(List.of(), pool);
        var lexeme = dictionary.lookup("fr", "mer").orElseThrow().lexemes().getFirst();
        when(lexeme.kind()).thenReturn("word");
        when(lexeme.senses().getFirst().cefr()).thenReturn("B1");
        var rules = Map.of("pos", List.of("NOUN"), "level", List.of("B1"), "kind", List.of("word"));
        when(dictionary.deck("fr", "fr", rules, 0, 50))
                .thenReturn(new Dictionary.DeckPage(500, java.util.Collections.nCopies(50, option("jour", null))));
        when(dictionary.deck(eq("fr"), eq("fr"), eq(rules), intThat(i -> i >= 50 && i <= 450), eq(50)))
                .thenReturn(new Dictionary.DeckPage(500, pool));

        assertThat(quizzes.question(publicId, 12).orElseThrow().choices())
                .containsExactlyInAnyOrder("mer", "vague", "sable", "plage");
    }

    @Test
    void tooFewDistinctWordsDoesNotInventAnAnswer() {
        card(List.of("sea"), List.of(option("mer", "sea"), option("plage", "beach")));
        assertThat(quizzes.question(publicId, 1)).isEmpty();
    }
}
