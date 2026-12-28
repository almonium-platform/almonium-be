package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.analyzer.analyzer.controller.open.DiscoverController;
import com.almonium.analyzer.analyzer.mapper.DiscoverLexiconMapper;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.book.service.StudioClient;
import com.almonium.learning.lexicon.controller.open.LexiconOpenController;
import com.almonium.learning.lexicon.door.DictionaryWire;
import com.almonium.learning.lexicon.door.RemoteDictionary;
import com.almonium.subscription.service.EffectiveAccessService;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

/** Run by scripts/lexicon-tour/run.py with its own freshly published dictionary. */
class DiscoverTourTest {
    @Test
    @EnabledIfEnvironmentVariable(named = "TOUR_PORT", matches = "[0-9]+")
    void exportDiscoverResponses() throws Exception {
        var dir = Path.of("target/lexicon-tour");
        var json = new ObjectMapper();
        var dictionary = new RemoteDictionary(
                new RestTemplate(),
                new DictionaryWire(json),
                Clock.systemUTC(),
                "http://127.0.0.1:" + System.getenv("TOUR_PORT") + "/v1",
                System.getenv("TOUR_SECRET"));
        // The resolver consumes these codes. The standalone sheet only displays the context text.
        assertThat(dictionary.lookup("fr", "au-dessus de").orElseThrow().lexemes())
                .flatExtracting(lexeme -> lexeme.pronunciations())
                .anyMatch(sound ->
                        "Cons".equals(sound.before()) && "devant un son consonantique".equals(sound.context()));
        assertThat(dictionary.lookup("es", "las").orElseThrow().lexemes())
                .flatExtracting(lexeme -> lexeme.pronunciations())
                .anyMatch(sound -> Boolean.TRUE.equals(sound.weak()) && "/las/".equals(sound.phonemic()));

        var frequency = mock(FrequencyService.class);
        var languages = mock(DiscoverMemberLanguages.class);
        when(languages.current()).thenReturn(DiscoverMemberLanguages.MemberLanguages.GUEST);
        var lookup = new DiscoverLookupService(
                frequency,
                dictionary,
                new DiscoverLexiconMapper(),
                mock(DiscoverLookupRecorder.class),
                languages,
                mock(DiscoverEntryWait.class));
        var mvc = MockMvcBuilders.standaloneSetup(
                        new DiscoverController(
                                frequency,
                                lookup,
                                mock(StudioClient.class),
                                mock(CurrentMember.class),
                                mock(EffectiveAccessService.class),
                                mock(com.almonium.learning.book.service.BookExampleService.class),
                                mock(ContextTrial.class)),
                        new LexiconOpenController(dictionary))
                .build();
        var rows = json.readTree(Files.readString(dir.resolve("rows.json")));
        var results = json.createArrayNode();
        for (var row : rows) {
            String word = row.get("word").asString();
            String language = row.get("language").asString().toUpperCase(Locale.ROOT);
            var response = mvc.perform(get(
                                    "/public/discover/lookup/{lang}/{translation}",
                                    language,
                                    language.equals("EN") ? "UK" : "EN")
                            .param("entry", word)
                            .param("requestEntry", "false"))
                    .andExpect(status().isOk())
                    .andReturn()
                    .getResponse();
            var sheet = json.readTree(response.getContentAsByteArray());
            assertThat(sheet.get("language").asString()).as(word).isEqualTo(language);
            if ("de".equals(word)) {
                assertThat(sheet.get("senses").size()).isZero();
                assertThat(sheet.get("miss").isNull()).isFalse();
            } else {
                assertThat(sheet.path("provider").asString()).as(word).isEqualTo("lexicon");
                var expected =
                        switch (word) {
                            case "years" -> "year";
                            case "all right" -> "alright";
                            default -> word;
                        };
                assertThat(sheet.path("senses").path(0).path("headword").asString())
                        .as(word)
                        .isEqualTo(expected);
            }
            var recognition = mvc.perform(get("/public/lexicon/{lang}/recognized", language.toLowerCase(Locale.ROOT))
                            .param("text", word))
                    .andExpect(status().isOk())
                    .andReturn()
                    .getResponse();
            var recognized = json.readTree(recognition.getContentAsByteArray()).asBoolean();
            assertThat(recognized).as(word).isEqualTo(!"de".equals(word));
            var result = results.addObject();
            result.put("recognized", recognized);
            result.set("sheet", sheet);
        }
        assertThat(results.size()).isEqualTo(rows.size());
        Files.write(dir.resolve("sheets.json"), json.writeValueAsBytes(results));
    }
}
