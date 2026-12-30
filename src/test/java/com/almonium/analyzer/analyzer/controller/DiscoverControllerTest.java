package com.almonium.analyzer.analyzer.controller;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.analyzer.analyzer.controller.open.DiscoverController;
import com.almonium.analyzer.analyzer.dto.DiscoverExampleResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverFrequencyResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverLookupResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverPronunciationResponse;
import com.almonium.analyzer.analyzer.dto.DiscoverSenseResponse;
import com.almonium.analyzer.analyzer.dto.IpaSegmentResponse;
import com.almonium.analyzer.analyzer.service.DiscoverLookupService;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.service.CurrentMember;
import com.almonium.learning.book.dto.response.BookExamplesResponse;
import com.almonium.learning.book.service.BookExampleService;
import com.almonium.learning.book.service.StudioClient;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import com.almonium.learning.lexicon.dto.response.LexiconSuggestion;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.LexiconMissKind;
import com.almonium.learning.lexicon.model.enums.WantedState;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class DiscoverControllerTest {
    @Mock
    DiscoverLookupService lookupService;

    @Mock
    StudioClient studio;

    @Mock
    CurrentMember member;

    @Mock
    com.almonium.subscription.service.EffectiveAccessService access;

    @Mock
    BookExampleService bookExamples;

    @Mock
    com.almonium.analyzer.analyzer.service.ContextTrial trial;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(
                        new DiscoverController(lookupService, studio, member, access, bookExamples, trial))
                .build();
    }

    @Test
    void readsOnlyTranslationsOfKnownSensesWithoutAnalysis() throws Exception {
        var key = UUID.randomUUID();
        when(lookupService.translations(Language.EN, Language.UK, List.of(key)))
                .thenReturn(Map.of(key, List.of("берег")));
        mvc.perform(post("/public/discover/translations/EN/UK")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[\"" + key + "\"]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$['" + key + "'][0]").value("берег"));
        verifyNoInteractions(member, access, studio, trial);
    }

    @Test
    void rejectsNullAndOversizedBatchesBeforeDictionaryLookup() throws Exception {
        var key = "\"" + UUID.randomUUID() + "\"";
        for (String body : List.of("[null]", "[" + (key + ",").repeat(2000) + key + "]")) {
            mvc.perform(post("/public/discover/translations/EN/UK")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(body))
                    .andExpect(status().isBadRequest());
        }
        verifyNoInteractions(lookupService);
    }

    @Test
    void anyoneReadsBookExamplesGroupedBySense() throws Exception {
        var edition = new BookExamplesResponse.Edition(
                "dubliners-en-original-b1",
                "Dubliners",
                "James Joyce",
                com.almonium.analyzer.analyzer.model.enums.CEFR.B1,
                "adaptation");
        var example = new BookExamplesResponse.Example(
                "We lay on the bank for some time without speaking.", 15, 19, 3, edition);
        when(bookExamples.examplesFor(Language.EN, "bank"))
                .thenReturn(new BookExamplesResponse(
                        "bank",
                        Language.EN,
                        List.of(new BookExamplesResponse.Sense(
                                "0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f", List.of(example)))));

        mvc.perform(get("/public/discover/examples/EN").param("entry", "bank"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.entry").value("bank"))
                .andExpect(jsonPath("$.language").value("EN"))
                .andExpect(jsonPath("$.senses[0].senseKey").value("0b7c1f0e-5a4b-4c7d-8e9f-0a1b2c3d4e5f"))
                .andExpect(jsonPath("$.senses[0].examples[0].text")
                        .value("We lay on the bank for some time without speaking."))
                .andExpect(jsonPath("$.senses[0].examples[0].wordStart").value(15))
                .andExpect(jsonPath("$.senses[0].examples[0].wordEnd").value(19))
                .andExpect(jsonPath("$.senses[0].examples[0].chapterSequence").value(3))
                .andExpect(jsonPath("$.senses[0].examples[0].book.editionSlug").value("dubliners-en-original-b1"))
                .andExpect(jsonPath("$.senses[0].examples[0].book.title").value("Dubliners"))
                .andExpect(jsonPath("$.senses[0].examples[0].book.author").value("James Joyce"))
                .andExpect(jsonPath("$.senses[0].examples[0].book.cefrLevel").value("B1"))
                .andExpect(jsonPath("$.senses[0].examples[0].book.editionType").value("adaptation"));
        verifyNoInteractions(member, access, studio);
    }

    @Test
    void rejectsOversizedPassageBeforeDispatch() throws Exception {
        mvc.perform(post("/public/discover/resolve/FI")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"" + "a".repeat(2001) + "\"}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(studio);
    }

    @Test
    void cacheMissOpensTheOrdinarySheetWithoutStartingAJob() throws Exception {
        var miss = new tools.jackson.databind.ObjectMapper().readTree("{\"status\":\"unresolved\"}");
        when(studio.peekWord(Language.EN, "They turned it down.", "down", null))
                .thenReturn(org.springframework.http.ResponseEntity.ok(miss));
        mvc.perform(get("/public/discover/lookup/EN/UK")
                        .param("entry", "down")
                        .param("context", "They turned it down."))
                .andExpect(status().isOk());
        org.mockito.Mockito.verify(lookupService)
                .lookup("down", "They turned it down.", Language.EN, Language.UK, false);
        org.mockito.Mockito.verify(studio, org.mockito.Mockito.never())
                .resolvePassage(Language.EN, "They turned it down.", "down", null);
    }

    @Test
    void slowCacheStillOpensTheDictionaryWithoutSpending() throws Exception {
        when(studio.peekWord(Language.EN, "bank and bank", "bank", 9))
                .thenThrow(new com.almonium.analyzer.client.exception.ApiIntegrationException(
                        "timeout", new java.net.SocketTimeoutException()));
        mvc.perform(get("/public/discover/lookup/EN/UK")
                        .param("entry", "bank")
                        .param("context", "bank and bank")
                        .param("wordStart", "9"))
                .andExpect(status().isOk());
        org.mockito.Mockito.verify(lookupService).lookup("bank", "bank and bank", Language.EN, Language.UK, false);
        verifyNoInteractions(trial);
    }

    @Test
    void anyoneCanReadAnExistingPassage() throws Exception {
        var body = new tools.jackson.databind.ObjectMapper().readTree("{\"status\":\"completed\",\"sentences\":[]}");
        when(studio.cachedPassage(Language.EN, "Read it.", null, null))
                .thenReturn(org.springframework.http.ResponseEntity.ok(body));
        mvc.perform(post("/public/discover/resolve/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Read it.\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("completed"));
        verifyNoInteractions(member, access);
    }

    @Test
    void onlyMembersCanCheckOrUseTheWordTrial() throws Exception {
        var user = com.almonium.user.core.model.entity.User.builder()
                .id(java.util.UUID.randomUUID())
                .build();
        var request = post("/discover/resolve/EN")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"text\":\"Read it.\",\"entry\":\"Read\"}");
        mvc.perform(get("/discover/context-allowance")).andExpect(status().isUnauthorized());
        mvc.perform(request).andExpect(status().isUnauthorized());
        verifyNoInteractions(trial);
        when(member.find()).thenReturn(java.util.Optional.of(user));
        when(trial.remaining(user.getId())).thenReturn(2);
        mvc.perform(get("/discover/context-allowance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.remaining").value(2))
                .andExpect(jsonPath("$.premium").value(false));
        when(trial.resolve(user.getId(), Language.EN, "Read it.", "Read", null))
                .thenReturn(org.springframework.http.ResponseEntity.accepted().build());
        mvc.perform(request).andExpect(status().isAccepted());
        verifyNoInteractions(studio);
    }

    @Test
    void onlyPremiumCanStartAPassage() throws Exception {
        var user = org.mockito.Mockito.mock(com.almonium.user.core.model.entity.User.class);
        var request = post("/discover/resolve/EN")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"text\":\"Read it.\"}");
        mvc.perform(request).andExpect(status().isUnauthorized());
        when(member.find()).thenReturn(java.util.Optional.of(user));
        mvc.perform(request).andExpect(status().isForbidden());
        verifyNoInteractions(studio);
        when(access.isPremium(user)).thenReturn(true);
        when(studio.resolvePassage(Language.EN, "Read it.", null, null))
                .thenReturn(org.springframework.http.ResponseEntity.accepted().build());
        mvc.perform(request).andExpect(status().isAccepted());
    }

    @Test
    void forwardsTheSelectedComponentForBothPremiumAndCacheReads() throws Exception {
        var user = org.mockito.Mockito.mock(com.almonium.user.core.model.entity.User.class);
        when(member.find()).thenReturn(java.util.Optional.of(user));
        when(access.isPremium(user)).thenReturn(true);
        var input = """
                {"text":"They turned it down.","entry":"down"}
                """;
        when(studio.resolvePassage(Language.EN, "They turned it down.", "down", null))
                .thenReturn(org.springframework.http.ResponseEntity.accepted().build());
        when(studio.cachedPassage(Language.EN, "They turned it down.", "down", null))
                .thenReturn(org.springframework.http.ResponseEntity.ok().build());
        mvc.perform(post("/discover/resolve/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(input))
                .andExpect(status().isAccepted());
        mvc.perform(post("/public/discover/resolve/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(input))
                .andExpect(status().isOk());
        org.mockito.Mockito.verify(studio).cachedPassage(Language.EN, "They turned it down.", "down", null);
    }

    @Test
    void selectsTheTappedBankInACachedPassage() throws Exception {
        var first = java.util.UUID.randomUUID();
        var second = java.util.UUID.randomUUID();
        var body = new tools.jackson.databind.ObjectMapper().readTree("""
                {"status":"completed","sentences":[{"text":"🙂 bank and bank.","start":4,"units":[
                {"headword":"bank","parts":[[2,6]],"senseId":"%s"},
                {"headword":"bank","parts":[[11,15]],"senseId":"%s"}]}]}
                """.formatted(first, second));
        String context = "  Hi. 🙂 bank and bank.";
        for (int position : new int[] {6, 15}) {
            when(studio.peekWord(Language.EN, context.strip(), "bank", position))
                    .thenReturn(org.springframework.http.ResponseEntity.ok(body));
            mvc.perform(get("/public/discover/lookup/EN/UK")
                            .param("entry", "bank")
                            .param("context", context)
                            .param("wordStart", Integer.toString(position + 2)))
                    .andExpect(status().isOk());
            org.mockito.Mockito.verify(lookupService)
                    .lookup("bank", context, Language.EN, Language.UK, false, position == 6 ? first : second, null);
        }
    }

    @Test
    void clipsAroundSelectedOccurrenceAndRejectsMismatchedOffsets() throws Exception {
        String text = "bank " + "🙂".repeat(2100) + " bank";
        when(studio.cachedPassage(Language.EN, "🙂".repeat(1995) + " bank", "bank", 1996))
                .thenReturn(org.springframework.http.ResponseEntity.ok().build());
        mvc.perform(post("/public/discover/resolve/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                {"text":"%s","entry":"bank","wordStart":2106}
                """.formatted(text)))
                .andExpect(status().isOk());
        mvc.perform(post("/public/discover/resolve/EN")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                {"text":"bank and bank","entry":"bank","wordStart":1}
                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void opensThePhrasalVerbWhenTheReaderTapsItsParticle() throws Exception {
        var id = java.util.UUID.randomUUID();
        var body = new tools.jackson.databind.ObjectMapper().readTree("""
                {"status":"completed","sentences":[{"text":"They turned it down.","units":[
                {"headword":"turn down","parts":[[5,11],[15,19]],"senseId":"%s","grammar":{"verbForm":"past","label":"Past simple","explanation":"Turned is a past form."}}]}]}
                """.formatted(id));
        when(studio.peekWord(Language.EN, "They turned it down.", "down", null))
                .thenReturn(org.springframework.http.ResponseEntity.ok(body));
        var sense = new DiscoverSenseResponse(1, id, "turn down", "VERB", null, List.of(), "refuse", null, List.of());
        when(lookupService.lookup("down", "They turned it down.", Language.EN, Language.UK, false, id, "past"))
                .thenReturn(new DiscoverLookupResponse(
                        "turn down",
                        "They turned it down.",
                        Language.EN,
                        Language.UK,
                        "lexicon",
                        null,
                        List.of(sense),
                        List.of(),
                        List.of()));
        mvc.perform(get("/public/discover/lookup/EN/UK")
                        .param("entry", "down")
                        .param("context", "They turned it down."))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resolutionStatus").value("matched"))
                .andExpect(jsonPath("$.contextGrammar.label").value("Past simple"))
                .andExpect(jsonPath("$.contextParts[0][0]").value(5))
                .andExpect(jsonPath("$.contextParts[1][1]").value(19));
    }

    @Test
    void rendersTheLexiconSheetWithPronunciationsDefinitionsAndExamples() throws Exception {
        when(studio.peekWord(Language.EN, "A nice bloke.", "bloke", null))
                .thenReturn(org.springframework.http.ResponseEntity.ok(new tools.jackson.databind.ObjectMapper()
                        .readTree("{\"status\":\"completed\",\"sentences\":[]}")));
        when(lookupService.lookupSurface("bloke", "bloke", "A nice bloke.", Language.EN, Language.UK, false))
                .thenReturn(new DiscoverLookupResponse(
                        "bloke",
                        "A nice bloke.",
                        Language.EN,
                        Language.UK,
                        "lexicon",
                        new DiscoverFrequencyResponse(40, "Less common", "wordfreq · Zipf 3.6"),
                        List.of(new DiscoverSenseResponse(
                                1,
                                null,
                                "bloke",
                                "NOUN",
                                "/ˈbləʊk/",
                                List.of("мужик"),
                                "a man, especially an ordinary one",
                                "B2",
                                List.of(new DiscoverExampleResponse("He seems like a nice bloke.", null)))),
                        List.of(
                                new DiscoverPronunciationResponse(
                                        "en-GB",
                                        "/ˈbləʊk/",
                                        null,
                                        "/public/lexicon/clips/c1",
                                        "verified",
                                        List.of(
                                                new IpaSegmentResponse("/ˈbl", false),
                                                new IpaSegmentResponse("əʊ", true),
                                                new IpaSegmentResponse("k/", false)),
                                        List.of(1)),
                                new DiscoverPronunciationResponse(
                                        "en-US", "/ˈbloʊk/", null, null, null, null, List.of(1))),
                        List.of()));

        mvc.perform(get("/public/discover/lookup/EN/UK").param("entry", "bloke").param("context", "A nice bloke."))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.entry").value("bloke"))
                .andExpect(jsonPath("$.sourceContext").value("A nice bloke."))
                .andExpect(jsonPath("$.language").value("EN"))
                .andExpect(jsonPath("$.translationLanguage").value("UK"))
                .andExpect(jsonPath("$.provider").value("lexicon"))
                .andExpect(jsonPath("$.frequency.score").value(40))
                .andExpect(jsonPath("$.senses.length()").value(1))
                .andExpect(jsonPath("$.senses[0].index").value(1))
                .andExpect(jsonPath("$.senses[0].headword").value("bloke"))
                .andExpect(jsonPath("$.senses[0].partOfSpeech").value("NOUN"))
                .andExpect(jsonPath("$.senses[0].transcription").value("/ˈbləʊk/"))
                .andExpect(jsonPath("$.senses[0].translations[0]").value("мужик"))
                .andExpect(jsonPath("$.senses[0].definition").value("a man, especially an ordinary one"))
                .andExpect(jsonPath("$.senses[0].cefr").value("B2"))
                .andExpect(jsonPath("$.senses[0].examples[0].text").value("He seems like a nice bloke."))
                .andExpect(jsonPath("$.senses[0].examples[0].translation").doesNotExist())
                .andExpect(jsonPath("$.pronunciations.length()").value(2))
                .andExpect(jsonPath("$.pronunciations[0].variety").value("en-GB"))
                .andExpect(jsonPath("$.pronunciations[0].ipa").value("/ˈbləʊk/"))
                .andExpect(jsonPath("$.pronunciations[0].clipUrl").value("/public/lexicon/clips/c1"))
                .andExpect(jsonPath("$.pronunciations[0].clipStatus").value("verified"))
                .andExpect(jsonPath("$.pronunciations[0].segments[1].text").value("əʊ"))
                .andExpect(jsonPath("$.pronunciations[0].segments[1].differs").value(true))
                .andExpect(jsonPath("$.pronunciations[0].senses[0]").value(1))
                .andExpect(jsonPath("$.pronunciations[1].variety").value("en-US"))
                .andExpect(jsonPath("$.pronunciations[1].clipUrl").doesNotExist())
                .andExpect(jsonPath("$.pronunciations[1].clipStatus").doesNotExist());
    }

    @Test
    void keepsTheProviderShapeWithTheNewFieldsEmpty() throws Exception {
        when(lookupService.lookup("Ausgabe", null, Language.DE, Language.EN))
                .thenReturn(new DiscoverLookupResponse(
                        "Ausgabe",
                        null,
                        Language.DE,
                        Language.EN,
                        "dictionary",
                        null,
                        List.of(new DiscoverSenseResponse(
                                1, null, "die Ausgabe", "noun", "aʊsɡaːbə", List.of("edition"), null, null, List.of())),
                        List.of(),
                        List.of()));

        mvc.perform(get("/public/discover/lookup/DE/EN").param("entry", "Ausgabe"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.provider").value("dictionary"))
                .andExpect(jsonPath("$.frequency").doesNotExist())
                .andExpect(jsonPath("$.senses[0].translations[0]").value("edition"))
                .andExpect(jsonPath("$.senses[0].definition").doesNotExist())
                .andExpect(jsonPath("$.senses[0].examples.length()").value(0))
                .andExpect(jsonPath("$.pronunciations.length()").value(0))
                .andExpect(jsonPath("$.requestedLanguage").doesNotExist())
                .andExpect(jsonPath("$.availableLanguages.length()").value(0))
                .andExpect(jsonPath("$.scriptMismatch").value(false));
    }

    @Test
    void exposesRedirectedLanguageAndAlternativesWhenCrossLanguageFallbackMatches() throws Exception {
        when(lookupService.lookup("word", null, Language.FR, Language.EN))
                .thenReturn(new DiscoverLookupResponse(
                        "word",
                        null,
                        Language.EN,
                        Language.UK,
                        "lexicon",
                        null,
                        List.of(new DiscoverSenseResponse(
                                1,
                                null,
                                "word",
                                "NOUN",
                                "/wɜːd/",
                                List.of("слово"),
                                "a unit of language",
                                "A1",
                                List.of())),
                        List.of(),
                        List.of(),
                        List.of(),
                        Language.FR,
                        List.of(Language.DE),
                        false,
                        null,
                        null));

        mvc.perform(get("/public/discover/lookup/FR/EN").param("entry", "word"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.language").value("EN"))
                .andExpect(jsonPath("$.translationLanguage").value("UK"))
                .andExpect(jsonPath("$.requestedLanguage").value("FR"))
                .andExpect(jsonPath("$.availableLanguages[0]").value("DE"))
                .andExpect(jsonPath("$.scriptMismatch").value(false))
                .andExpect(jsonPath("$.miss").doesNotExist());
    }

    @Test
    void saysWhatAWordWithNoEntryIsAndOffersTheEntriesSpelledNearlyLikeIt() throws Exception {
        when(lookupService.lookup("recieve", null, Language.EN, Language.UK))
                .thenReturn(new DiscoverLookupResponse(
                        "recieve",
                        null,
                        Language.EN,
                        Language.UK,
                        null,
                        null,
                        List.of(),
                        List.of(),
                        List.of(),
                        List.of(),
                        null,
                        List.of(),
                        false,
                        new LexiconMiss(
                                LexiconMissKind.SHORTENED_OR_MISSPELLED,
                                null,
                                List.of(new LexiconSuggestion("receive", "VERB", null, null, 4.85))),
                        null));

        mvc.perform(get("/public/discover/lookup/EN/UK").param("entry", "recieve"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.senses.length()").value(0))
                .andExpect(jsonPath("$.miss.kind").value("SHORTENED_OR_MISSPELLED"))
                .andExpect(jsonPath("$.miss.word").doesNotExist())
                .andExpect(jsonPath("$.miss.suggestions[0].headword").value("receive"))
                .andExpect(jsonPath("$.miss.suggestions[0].pos").value("VERB"));
    }

    @Test
    void saysHowTheRequestForAnEntryStands() throws Exception {
        when(lookupService.wanted("flâneries", Language.FR, 0)).thenReturn(new Wanted("flânerie", WantedState.WRITING));
        when(lookupService.wanted("flâneries", Language.FR, 20))
                .thenReturn(new Wanted("flâneries", WantedState.WRITTEN));

        mvc.perform(get("/public/discover/wanted/FR").param("entry", "flâneries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.word").value("flânerie"))
                .andExpect(jsonPath("$.state").value("WRITING"));
        mvc.perform(get("/public/discover/wanted/FR")
                        .param("entry", "flâneries")
                        .param("wait", "20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.state").value("WRITTEN"));
    }
}
