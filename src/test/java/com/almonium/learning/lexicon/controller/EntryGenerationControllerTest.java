package com.almonium.learning.lexicon.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.WantedState;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.model.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class EntryGenerationControllerTest {
    private final EffectiveAccessService access = mock(EffectiveAccessService.class);
    private final Dictionary dictionary = mock(Dictionary.class);
    private final User member = mock(User.class);
    private final EntryGenerationController controller = new EntryGenerationController(access, dictionary);
    private final EntryGenerationController.EntryRequest request =
            new EntryGenerationController.EntryRequest(" look   upon ");

    @Test
    void freeMemberCannotEnqueue() {
        assertThatThrownBy(() -> controller.request(member, Language.EN, request))
                .isInstanceOfSatisfying(
                        ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN));
        verifyNoInteractions(dictionary);
    }

    @Test
    void effectivePremiumEntitlementCanRequestTheCanonicalInput() {
        when(access.isPremium(member)).thenReturn(true);
        var queued = new Wanted("look upon", WantedState.QUEUED);
        when(dictionary.requestEntry("en", "look upon")).thenReturn(queued);
        assertThat(controller.request(member, Language.EN, request)).isEqualTo(queued);
    }
}
