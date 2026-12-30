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
import org.springframework.web.server.ResponseStatusException;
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
    void readerAndExtensionRequireSignInAndShareOnlyTheMembersOwnSelections() throws Exception {
        String reader = "/reader/translate/EN/UK";
        String extension = "/extension/translate/EN/UK";
        for (String path : List.of(reader, extension)) {
            mvc.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                    .andExpect(status().isUnauthorized());
        }
        var user = mock(User.class);
        when(member.find()).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(MEMBER);
        when(model.translateText(any(TranslateTextRequest.class))).thenReturn(RESPONSE);
        for (String path : List.of(reader, extension)) {
            mvc.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.lines[1]").value("Банк був зачинений."));
        }
        verify(model).translateText(any(TranslateTextRequest.class));
        mvc.perform(post("/public" + PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INPUT))
                .andExpect(jsonPath("$.lines").isEmpty());
        when(user.getId()).thenReturn(UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf"));
        mvc.perform(post(extension).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                .andExpect(status().isOk());
        var usage = store.googleUsageBetween(Instant.EPOCH, Instant.now().plusSeconds(1));
        assertThat(usage)
                .extracting(PassageTranslationRepository.GoogleUsage::product)
                .containsExactly("extension", "reader");
        assertThat(usage).allSatisfy(row -> {
            assertThat(row.requests()).isOne();
            assertThat(row.inputCharacters()).isEqualTo("I sat on the river bank.The bank was closed.".length());
            assertThat(row.outputCharacters()).isEqualTo("Я сидів на березі річки.Банк був зачинений.".length());
        });
    }

    @Test
    void twentyFreshRequestsPerMinuteAcrossProductsButCachedLinesAreFree() {
        when(model.translateText(any(TranslateTextRequest.class))).thenReturn(RESPONSE);
        for (int i = 0; i < 20; i++) {
            service.translate(Language.EN, Language.UK, List.of("A", "B" + i), MEMBER, "reader");
        }
        assertThat(service.translate(Language.EN, Language.UK, List.of("A", "B0"), MEMBER, "extension")
                        .lines())
                .hasSize(2);
        assertThatThrownBy(() -> service.translate(Language.EN, Language.UK, List.of("A", "new"), MEMBER))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        error -> assertThat(error.getStatusCode().value()).isEqualTo(429));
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
        assertThat(store.reserve(
                        "previous",
                        UUID.randomUUID(),
                        MEMBER,
                        PassageTranslationService.DAILY_CHARACTERS - 2,
                        "discover"))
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
        assertThat(store.reserve("same", owner, MEMBER, 4, "discover")).isTrue();
        assertThat(store.reserve("same", UUID.randomUUID(), MEMBER, 4, "discover"))
                .isFalse();
        store.release(owner);
        assertThat(store.reserve("same", UUID.randomUUID(), MEMBER, 4, "discover"))
                .isTrue();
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
