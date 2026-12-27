package com.almonium.learning.cover.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.learning.cover.controller.internal.CoverChoiceController;
import com.almonium.learning.cover.controller.open.CoverOpenController;
import com.almonium.learning.cover.controller.open.SharedCoverController;
import com.almonium.learning.cover.cron.CoverTask;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class SharedCoversTest {
    @ParameterizedTest
    @ValueSource(strings = {"local", "staging"})
    void onlyRedirectsToPublicArtworkAndKeepsTheVersion(String profile) throws Exception {
        try (var context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().setActiveProfiles(profile);
            context.register(
                    SharedCoverController.class,
                    CoverOpenController.class,
                    OperationsCoverController.class,
                    CoverChoiceController.class,
                    CoverTask.class);
            context.refresh();
            assertThat(context.getBeansOfType(OperationsCoverController.class)).isEmpty();
            assertThat(context.getBeansOfType(CoverChoiceController.class)).isEmpty();
            assertThat(context.getBeansOfType(CoverOpenController.class)).isEmpty();
            assertThat(context.getBeansOfType(CoverTask.class)).isEmpty();
            var mvc = MockMvcBuilders.standaloneSetup(context.getBean(SharedCoverController.class))
                    .build();
            String index = "https://api.almonium.com/v1/public/covers";
            mvc.perform(get("/public/covers"))
                    .andExpect(status().isTemporaryRedirect())
                    .andExpect(redirectedUrl(index));
            mvc.perform(get("/public/covers/the-shadow-line/image")
                            .param("v", "abc")
                            .param("extra", "ignore"))
                    .andExpect(status().isTemporaryRedirect())
                    .andExpect(redirectedUrl(index + "/the-shadow-line/image?v=abc"));
            mvc.perform(get("/public/covers/der-prozess/image")).andExpect(redirectedUrl(index + "/der-prozess/image"));
        }
    }
}
