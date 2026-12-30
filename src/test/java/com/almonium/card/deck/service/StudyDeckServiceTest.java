package com.almonium.card.deck.service;

import static com.almonium.analyzer.translator.model.enums.Language.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.card.deck.dto.StudyDecks.*;
import com.almonium.card.deck.repository.StudyDeckRepository;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.LearnerRepository;
import jakarta.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Sql("classpath:db/add-users.sql")
class StudyDeckServiceTest {
    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    LearnerRepository learners;

    @Autowired
    LearningItemRepository cards;

    private final Dictionary dictionary = mock(Dictionary.class);
    private final Draft food = new Draft(" Market ", Map.of("level", List.of("A1", "A2"), "topic", List.of("produce")));
    private final User john = User.builder()
            .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1"))
            .build();
    private final User jane = User.builder()
            .id(UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf"))
            .build();
    private StudyDeckService service;

    @BeforeEach
    void setup() throws IOException {
        var mapper = new ObjectMapper();
        service = new StudyDeckService(
                new LearnerFinder(learners), dictionary, new StudyDeckRepository(jdbc, mapper), cards, mapper);
        for (User user : List.of(john, jane)) {
            jdbc.update(
                    "insert into learner(id,user_id,language,self_reported_level,active,created_at) values (?,?, 'EN','A1',true,now()),(?,?,'FR','A1',false,now())",
                    UUID.randomUUID(),
                    user.getId(),
                    UUID.randomUUID(),
                    user.getId());
        }
    }

    @Test
    void rulesArePrivateAndFollowTheLearner() {
        var deck = service.create(john, EN, food);
        assertThat(service.library(john, EN).saved()).containsExactly(deck);
        assertThat(deck.title()).isEqualTo("Market");
        assertThat(service.library(jane, EN).saved()).isEmpty();
        assertThat(service.library(john, FR).saved()).isEmpty();
        assertThatThrownBy(() -> service.update(jane, EN, deck.id(), food)).isInstanceOf(EntityNotFoundException.class);
        assertThatThrownBy(() -> service.delete(jane, EN, deck.id())).isInstanceOf(EntityNotFoundException.class);
        assertThatThrownBy(() -> service.create(john, FR, food)).isInstanceOf(BadUserRequestActionException.class);
        var changed = service.update(john, EN, deck.id(), new Draft("School", Map.of("topic", List.of("school"))));
        assertThat(service.library(john, EN).saved()).containsExactly(changed);
        service.delete(john, EN, deck.id());
        assertThat(service.library(john, EN).saved()).isEmpty();
        verifyNoInteractions(dictionary);
    }

    @Test
    void countsOnlyValidFiltersForTheLearnersOwnLanguages() {
        var filters = new Filters(food.rules());
        assertThatThrownBy(() -> service.count(john, EN, new Filters(Map.of("level", List.of("A9")))))
                .isInstanceOf(BadUserRequestActionException.class);
        assertThatThrownBy(() -> service.count(john, DE, filters)).isInstanceOf(EntityNotFoundException.class);
        verifyNoInteractions(dictionary);
        var size = new Dictionary.DeckCount(7, 9);
        when(dictionary.deckCount("fr", food.rules())).thenReturn(size);
        assertThat(service.count(john, FR, filters)).isEqualTo(size);
        verify(dictionary).deckCount("fr", food.rules());
        verifyNoMoreInteractions(dictionary);
    }

    @Test
    void searchesOnlyKnownValuesAndReevaluatesOnOpen() {
        assertThatThrownBy(() -> service.create(john, EN, new Draft("Invalid", Map.of("topic", List.of("unknown")))))
                .isInstanceOf(BadUserRequestActionException.class);
        assertThatThrownBy(() -> service.search(john, EN, new Search(Map.of("sql", List.of("A1")), DE, 0)))
                .isInstanceOf(BadUserRequestActionException.class);
        verifyNoInteractions(dictionary);
        var sense = new Dictionary.DeckSense(UUID.randomUUID(), "apple", "NOUN", "A1", "fruit", null, "Apfel");
        when(dictionary.deck("en", "de", food.rules(), 0, 20))
                .thenReturn(new Dictionary.DeckPage(0, List.of()))
                .thenReturn(new Dictionary.DeckPage(1, List.of(sense)));
        var query = new Search(food.rules(), DE, 0);
        assertThat(service.search(john, EN, query).items()).isEmpty();
        assertThat(service.search(john, EN, query).items()).containsExactly(sense);
    }
}
