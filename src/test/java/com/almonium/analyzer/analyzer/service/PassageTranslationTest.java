package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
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
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.config.PostgresContainer;
import com.almonium.learning.almo.client.OpenAiChatClient;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.model.entity.User;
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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
@Import(PassageTranslationRepository.class)
class PassageTranslationTest {
    private static final String PATH = "/discover/translate/EN/UK";
    private static final String INPUT = "[\"I sat on the river bank.\",\"The bank was closed.\"]";
    private static final OpenAiChatClient.Completion RESPONSE = new OpenAiChatClient.Completion(
            "{\"lines\":[\"Я сидів на березі річки.\",\"Банк був зачинений.\"]}", "test", 120, 45);

    @Autowired
    PassageTranslationRepository store;

    OpenAiChatClient model = mock();
    CurrentMember member = mock();
    EffectiveAccessService access = mock();
    PassageTranslationService service;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = new PassageTranslationService(store, model, new ObjectMapper());
        mvc = MockMvcBuilders.standaloneSetup(new PassageTranslationController(service, member, access))
                .build();
    }

    @Test
    void readsPubliclyAndOnlyBuysOnceAsPremium() throws Exception {
        mvc.perform(post("/public" + PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INPUT))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lines").isEmpty());
        mvc.perform(post(PATH).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                .andExpect(status().isUnauthorized());
        User user = mock();
        when(member.find()).thenReturn(Optional.of(user));
        mvc.perform(post(PATH).contentType(MediaType.APPLICATION_JSON).content(INPUT))
                .andExpect(status().isForbidden());
        verifyNoInteractions(model);
        when(access.isPremium(user)).thenReturn(true);
        when(model.complete(any(), any(), anyInt())).thenReturn(RESPONSE);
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
        verify(model).complete(contains("Ukrainian"), eq(List.of(new OpenAiChatClient.Turn("user", INPUT))), anyInt());
        assertThat(store.spendBetween(Instant.EPOCH, Instant.now().plusSeconds(1)))
                .containsExactly(new PassageTranslationRepository.Spend("test", 1, 120, 45));
    }

    @Test
    void badAnswersCanBeRetriedAndNeverDisplaceALine() {
        List<String> sentences = List.of("I sat on the river bank.", "The bank was closed.");
        when(model.complete(any(), any(), anyInt()))
                .thenReturn(new OpenAiChatClient.Completion("{\"lines\":[\"один\"]}", "test", 5, 3), RESPONSE);
        assertThatThrownBy(() -> service.translate(Language.EN, Language.UK, sentences, true))
                .isInstanceOf(ApiIntegrationException.class);
        assertThat(service.translate(Language.EN, Language.UK, sentences, false).lines())
                .isEmpty();
        assertThat(service.translate(Language.EN, Language.UK, sentences, true).lines())
                .hasSize(2);
    }

    @Test
    void reservationExcludesDuplicateBuyers() {
        UUID owner = UUID.randomUUID();
        assertThat(store.reserve("same", owner)).isTrue();
        assertThat(store.reserve("same", UUID.randomUUID())).isFalse();
        store.release(owner);
        assertThat(store.reserve("same", UUID.randomUUID())).isTrue();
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
