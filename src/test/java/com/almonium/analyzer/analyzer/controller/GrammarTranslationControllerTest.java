package com.almonium.analyzer.analyzer.controller;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.analyzer.analyzer.controller.open.GrammarTranslationController;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages;
import com.almonium.analyzer.analyzer.service.DiscoverMemberLanguages.MemberLanguages;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.service.StudioClient;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class GrammarTranslationControllerTest {
    @Mock
    StudioClient studio;

    @Mock
    DiscoverMemberLanguages languages;

    private static final String REF = "a".repeat(64);
    private static final String BODY = "{\"ref\":\"" + REF + "\"}";

    @Test
    void publicReadsSavedNotesOnly() throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(new GrammarTranslationController(studio, languages))
                .build();
        when(studio.grammar(REF, Language.UK, false))
                .thenReturn(ResponseEntity.ok().build());
        mvc.perform(post("/public/discover/grammar/UK")
                        .contentType("application/json")
                        .content(BODY))
                .andExpect(status().isOk());
        verifyNoInteractions(languages);
    }

    @Test
    void translatesOnlySavedReferencesForFluentLanguages() throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(new GrammarTranslationController(studio, languages))
                .build();
        when(languages.current()).thenReturn(new MemberLanguages(true, List.of(Language.EN), Set.of(Language.UK)));
        mvc.perform(post("/discover/grammar/UK").contentType("application/json").content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/discover/grammar/ES").contentType("application/json").content(BODY))
                .andExpect(status().isForbidden());
        verifyNoInteractions(studio);
        when(studio.grammar(REF, Language.UK, true))
                .thenReturn(ResponseEntity.accepted().build());
        mvc.perform(post("/discover/grammar/UK").contentType("application/json").content(BODY))
                .andExpect(status().isAccepted());
    }
}
