package com.almonium.learning.lexicon.door;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

import com.almonium.infra.stats.repository.LanguagePulseStore;
import com.almonium.learning.book.controller.internal.BooksSignature;
import com.almonium.learning.lexicon.controller.internal.DictionaryAskController;
import com.almonium.learning.lexicon.controller.internal.LexiconPublicationController;
import com.almonium.learning.lexicon.controller.internal.PronunciationClipController;
import com.almonium.learning.lexicon.controller.internal.SpellingIndexController;
import com.almonium.learning.lexicon.controller.open.LexiconClipController;
import com.almonium.learning.lexicon.controller.open.RemoteClipController;
import com.almonium.learning.lexicon.repository.EntryReportStore;
import com.almonium.learning.lexicon.repository.SenseComparisonStore;
import com.almonium.learning.lexicon.service.AudioClipService;
import com.almonium.learning.lexicon.service.EntrySchema;
import com.almonium.learning.lexicon.service.LexiconLookupService;
import com.almonium.learning.lexicon.service.LexiconPublicationService;
import com.almonium.learning.lexicon.service.SenseVersions;
import com.almonium.learning.lexicon.service.SpellingIndexService;
import com.almonium.learning.play.repository.HigherLowerWordStore;
import com.almonium.learning.play.repository.SpellTheSoundStore;
import java.time.Clock;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

/**
 * What a backend has of the dictionary by where it is told the dictionary is: one that holds it answers from its
 * tables, takes publications and answers other backends; one that asks another has no way in for a publication.
 */
class DictionarySourceTest {
    private final ApplicationContextRunner backend = new ApplicationContextRunner()
            .withBean(LexiconLookupService.class, () -> mock(LexiconLookupService.class))
            .withBean(HigherLowerWordStore.class, () -> mock(HigherLowerWordStore.class))
            .withBean(SpellTheSoundStore.class, () -> mock(SpellTheSoundStore.class))
            .withBean(LanguagePulseStore.class, () -> mock(LanguagePulseStore.class))
            .withBean(EntryReportStore.class, () -> mock(EntryReportStore.class))
            .withBean(SenseComparisonStore.class, () -> mock(SenseComparisonStore.class))
            .withBean(SenseVersions.class, () -> mock(SenseVersions.class))
            .withBean(LexiconPublicationService.class, () -> mock(LexiconPublicationService.class))
            .withBean(AudioClipService.class, () -> mock(AudioClipService.class))
            .withBean(SpellingIndexService.class, () -> mock(SpellingIndexService.class))
            .withBean(EntrySchema.class, EntrySchema::new)
            .withBean(BooksSignature.class, () -> new BooksSignature("test-publisher-secret"))
            .withBean(ObjectMapper.class, ObjectMapper::new)
            .withBean(RestTemplate.class, RestTemplate::new)
            .withBean(Clock.class, Clock::systemUTC)
            .withUserConfiguration(
                    LocalDictionary.class,
                    RemoteDictionary.class,
                    DictionaryWire.class,
                    DictionaryAnswers.class,
                    DictionaryAskController.class,
                    LexiconPublicationController.class,
                    PronunciationClipController.class,
                    SpellingIndexController.class,
                    LexiconClipController.class,
                    RemoteClipController.class);

    @Test
    void aBackendToldNothingHoldsTheDictionaryTakesPublicationsAndAnswersOthers() {
        backend.run(context -> {
            assertThat(context).hasNotFailed();
            assertThat(context.getBean(Dictionary.class)).isInstanceOf(LocalDictionary.class);
            assertThat(context)
                    .hasSingleBean(DictionaryAskController.class)
                    .hasSingleBean(LexiconPublicationController.class)
                    .hasSingleBean(PronunciationClipController.class)
                    .hasSingleBean(SpellingIndexController.class)
                    .hasSingleBean(LexiconClipController.class)
                    .doesNotHaveBean(RemoteClipController.class);
        });
    }

    @Test
    void aBackendThatAsksAnotherTakesNoPublicationAndSendsClipsToTheOther() {
        backend.withPropertyValues("app.lexicon.source=remote", "app.lexicon.remote-url=https://api.example.test/v1/")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context.getBean(Dictionary.class)).isInstanceOf(RemoteDictionary.class);
                    assertThat(context)
                            .doesNotHaveBean(DictionaryAskController.class)
                            .doesNotHaveBean(LexiconPublicationController.class)
                            .doesNotHaveBean(PronunciationClipController.class)
                            .doesNotHaveBean(SpellingIndexController.class)
                            .doesNotHaveBean(LexiconClipController.class);
                    UUID clip = UUID.fromString("6f900ca0-89af-50ea-a5ad-043ca90b0b0a");
                    var sent = context.getBean(RemoteClipController.class).clip(clip);
                    assertThat(sent.getStatusCode()).isEqualTo(HttpStatus.FOUND);
                    assertThat(sent.getHeaders().getLocation())
                            .hasToString("https://api.example.test/v1/public/lexicon/clips/" + clip);
                });
    }

    @Test
    void aBackendToldToAskWithoutBeingToldWhomDoesNotStart() {
        backend.withPropertyValues("app.lexicon.source=remote", "app.lexicon.remote-url=")
                .run(context -> assertThat(context).hasFailed());
    }
}
