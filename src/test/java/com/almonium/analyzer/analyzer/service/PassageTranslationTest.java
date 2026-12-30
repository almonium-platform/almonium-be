package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.analyzer.analyzer.controller.open.PassageTranslationController;
import com.almonium.analyzer.analyzer.repository.PassageTranslationRepository;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.analyzer.translator.service.GooglePassageTranslator;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.config.PostgresContainer;
import com.almonium.user.core.model.entity.User;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.UnavailableException;
import com.google.cloud.translate.v3.LocationName;
import com.google.cloud.translate.v3.TranslateTextRequest;
import com.google.cloud.translate.v3.TranslateTextResponse;
import com.google.cloud.translate.v3.Translation;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.support.TransactionTemplate;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Import(PassageTranslationRepository.class)
@Sql("classpath:db/add-users.sql")
class PassageTranslationTest {
    private static final UUID MEMBER = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1");
    private static final String PATH = "/discover/translate/EN/UK";
    private static final String INPUT = "[\"I sat on the river bank.\",\"The bank was closed.\"]";
    private static final LocationName LOCATION = LocationName.of("test", "global");
    private static final TranslateTextResponse RESPONSE = TranslateTextResponse.newBuilder()
            .addTranslations(Translation.newBuilder().setTranslatedText("Я сидів на березі річки."))
            .addTranslations(Translation.newBuilder().setTranslatedText("Банк був зачинений."))
            .build();

    @Autowired
    TransactionTemplate transaction;

    @Autowired
    PassageTranslationRepository store;

    TranslationServiceClient model = mock();
    CurrentMember member = mock();
    PassageTranslationService service;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = new PassageTranslationService(
                store, new GooglePassageTranslator(model, LOCATION), new ObjectMapper(), transaction);
        mvc = MockMvcBuilders.standaloneSetup(new PassageTranslationController(service, member))
                .build();
    }

    @Test
    void readsPubliclyAndOnlyTranslatesOnceForASignedInMember() throws Exception {
        mvc.perform(post("/public" + PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INPUT))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lines").isEmpty());
        mvc.perform(post(PATH).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                .andExpect(status().isUnauthorized());
        User user = mock();
        when(member.find()).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(MEMBER);
        verifyNoInteractions(model);
        when(model.translateText(any(TranslateTextRequest.class))).thenReturn(RESPONSE);
        for (String path : List.of(PATH, "/public" + PATH, PATH)) {
            mvc.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.lines[0]").value("Я сидів на березі річки."))
                    .andExpect(jsonPath("$.lines[1]").value("Банк був зачинений."));
        }
        mvc.perform(post("/public/discover/translate/EN/FR")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INPUT))
                .andExpect(jsonPath("$.lines").isEmpty());
        verify(model)
                .translateText(TranslateTextRequest.newBuilder()
                        .setParent(LOCATION.toString())
                        .setModel(LOCATION + "/models/general/translation-llm")
                        .setSourceLanguageCode("en")
                        .setTargetLanguageCode("uk")
                        .setMimeType("text/plain")
                        .addContents("I sat on the river bank.")
                        .addContents("The bank was closed.")
                        .build());
        assertThat(store.charactersToday(MEMBER)).isEqualTo("I sat on the river bank.The bank was closed.".length());
        assertThat(store.spendBetween(Instant.EPOCH, Instant.now().plusSeconds(1)))
                .isEmpty();
    }

    @Test
    void onlyFallsBackToStandardTranslationForUnsupportedPairs() {
        when(model.translateText(any(TranslateTextRequest.class)))
                .thenThrow(mock(InvalidArgumentException.class))
                .thenReturn(RESPONSE);
        service.translate(Language.EN, Language.UK, List.of("A.", "B."), MEMBER);
        verify(model)
                .translateText(org.mockito.ArgumentMatchers.argThat(
                        (TranslateTextRequest request) -> request.getModel().endsWith("/models/general/nmt")));
    }

    @Test
    void failedCallDoesNotConsumeAllowanceOrRetry() {
        when(model.translateText(any(TranslateTextRequest.class))).thenThrow(mock(UnavailableException.class));
        assertThatThrownBy(() -> service.translate(Language.EN, Language.UK, List.of("Hello"), MEMBER))
                .isInstanceOf(ApiIntegrationException.class);
        assertThat(store.charactersToday(MEMBER)).isZero();
        verify(model).translateText(any(TranslateTextRequest.class));
    }

    @Test
    void cachedAnswersStillWorkAtTheDailyLimit() {
        when(model.translateText(any(TranslateTextRequest.class))).thenReturn(RESPONSE);
        var lines = List.of("A", "🙂");
        assertThat(store.reserve("previous", UUID.randomUUID(), MEMBER, PassageTranslationService.DAILY_CHARACTERS - 2))
                .isTrue();
        var answer = service.translate(Language.EN, Language.UK, lines, MEMBER);
        assertThat(service.translate(Language.EN, Language.UK, lines, MEMBER)).isEqualTo(answer);
        assertThatThrownBy(() -> service.translate(Language.EN, Language.FR, lines, MEMBER))
                .isInstanceOfSatisfying(
                        org.springframework.web.server.ResponseStatusException.class,
                        error -> assertThat(error.getStatusCode().value()).isEqualTo(429));
        verify(model).translateText(any(TranslateTextRequest.class));
    }

    @Test
    void badAnswersCanBeRetriedAndNeverDisplaceALine() {
        List<String> sentences = List.of("I sat on the river bank.", "The bank was closed.");
        when(model.translateText(any(TranslateTextRequest.class)))
                .thenReturn(TranslateTextResponse.getDefaultInstance(), RESPONSE);
        assertThatThrownBy(() -> service.translate(Language.EN, Language.UK, sentences, MEMBER))
                .isInstanceOf(ApiIntegrationException.class);
        assertThat(service.translate(Language.EN, Language.UK, sentences, null).lines())
                .isEmpty();
        assertThat(service.translate(Language.EN, Language.UK, sentences, MEMBER)
                        .lines())
                .hasSize(2);
    }

    @Test
    void reservationExcludesDuplicateBuyers() {
        UUID owner = UUID.randomUUID();
        assertThat(store.reserve("same", owner, MEMBER, 4)).isTrue();
        assertThat(store.reserve("same", UUID.randomUUID(), MEMBER, 4)).isFalse();
        store.release(owner);
        assertThat(store.reserve("same", UUID.randomUUID(), MEMBER, 4)).isTrue();
    }

    @Test
    void rejectsInvalidInputsBeforeCallingModel() throws Exception {
        for (String input : List.of("[]", "[null]", "[\"   \", \"ok\"]", "[\"" + "a".repeat(2000) + "\",\"b\"]")) {
            mvc.perform(post("/public" + PATH)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(input))
                    .andExpect(status().isBadRequest());
        }
        mvc.perform(post("/public/discover/translate/EN/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INPUT))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(model);
    }
}
