package com.almonium.auth.firebase;

import static com.almonium.auth.firebase.service.FirebaseSessionCookieService.COOKIE_NAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.almonium.auth.common.controller.open.CsrfController;
import com.almonium.auth.firebase.controller.FirebaseSessionController;
import com.almonium.auth.firebase.exception.FirebaseAuthenticationException;
import com.almonium.auth.firebase.filter.FirebaseSessionAuthenticationFilter;
import com.almonium.auth.firebase.gateway.FirebaseAuthGateway;
import com.almonium.auth.firebase.model.FirebaseAuthProvider;
import com.almonium.auth.firebase.model.FirebaseIdentity;
import com.almonium.auth.firebase.service.FirebaseSessionCookieService;
import com.almonium.auth.firebase.service.FirebaseSessionService;
import com.almonium.auth.firebase.service.FirebaseUserProvisioningService;
import com.almonium.config.WebMvcConfig;
import com.almonium.config.aspect.RecentLoginAspect;
import com.almonium.config.security.WebSecurityConfig;
import com.almonium.learning.almo.controller.AlmoChatController;
import com.almonium.learning.almo.dto.AlmoReplyDto;
import com.almonium.learning.almo.service.AlmoAllowanceService;
import com.almonium.learning.almo.service.AlmoChatService;
import com.almonium.learning.book.controller.BookController;
import com.almonium.learning.book.service.BookService;
import com.almonium.learning.daily.controller.DailyReadController;
import com.almonium.learning.daily.service.DailyReadService;
import com.almonium.learning.encounter.controller.EncounterController;
import com.almonium.learning.encounter.dto.Encounter;
import com.almonium.learning.encounter.service.EncounterService;
import com.almonium.learning.fluency.FluencyController;
import com.almonium.learning.fluency.FluencyService;
import com.almonium.learning.review.controller.OperationsReviewController;
import com.almonium.learning.review.controller.ReviewController;
import com.almonium.learning.review.service.EnglishReviewSeedService;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.user.core.factory.UserRegistrationService;
import com.almonium.user.core.model.entity.Profile;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.UserRepository;
import com.almonium.user.core.service.LastSeenRecorder;
import com.almonium.user.core.service.ProfileService;
import com.almonium.user.core.service.UserService;
import com.almonium.util.config.TestConfig;
import jakarta.servlet.http.Cookie;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.aop.AopAutoConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@WebMvcTest(
        controllers = {
            FirebaseSessionController.class,
            CsrfController.class,
            BookController.class,
            EncounterController.class,
            DailyReadController.class,
            AlmoChatController.class,
            FluencyController.class,
            ReviewController.class,
            OperationsReviewController.class
        })
@Import({
    WebSecurityConfig.class,
    WebMvcConfig.class,
    FirebaseSessionAuthenticationFilter.class,
    FirebaseSessionCookieService.class,
    FirebaseSessionService.class,
    FirebaseUserProvisioningService.class,
    RecentLoginAspect.class,
    TestConfig.class,
    AopAutoConfiguration.class
})
class FirebaseSecurityIntegrationTest {
    private static final String UID = "firebase-uid";
    private static final String EMAIL = "user@example.com";
    private static final String SESSION_COOKIE = "verified-session";
    private static final String ID_TOKEN = "verified-id-token";

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    FirebaseAuthGateway firebaseAuthGateway;

    @MockitoBean
    UserRepository userRepository;

    @MockitoBean
    UserRegistrationService userRegistrationService;

    @MockitoBean
    ProfileService profileService;

    @MockitoBean
    LastSeenRecorder lastSeenRecorder;

    @MockitoBean
    UserService userService;

    @MockitoBean
    BookService books;

    @MockitoBean
    EncounterService encounters;

    @MockitoBean
    ReviewService reviews;

    @Test
    void bookReviewUsesTheSignedInLearnerAndRequiresCsrfOnBrowserWrites() throws Exception {
        var book = UUID.randomUUID();
        var url = "/review/books/EN/" + book;
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        mockMvc.perform(get(url)).andExpect(status().isUnauthorized());
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(get("/review/books/EN").cookie(cookie)).andExpect(status().isOk());
        verify(reviews).books(eq(user), any());
        mockMvc.perform(get(url).header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isOk());
        verify(reviews).bookWords(eq(user), any(), eq(book));
        mockMvc.perform(post(url + "/sessions").cookie(cookie)).andExpect(status().isForbidden());
        mockMvc.perform(post(url + "/sessions").cookie(cookie).with(csrf())).andExpect(status().isOk());
        mockMvc.perform(post(url + "/sessions").header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isOk());
        verify(reviews, org.mockito.Mockito.times(2)).startBookSession(eq(user), any(), eq(book));
    }

    @MockitoBean
    DailyReadService dailyReads;

    @MockitoBean
    FluencyService trainer;

    @Test
    void fluencyRequiresMemberAuthenticationAndBoundsLearnerText() throws Exception {
        var url = "/fluency/EN/prompts?bridge=UK";
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        mockMvc.perform(post(url).with(csrf())).andExpect(status().isUnauthorized());
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(post(url).cookie(cookie)).andExpect(status().isForbidden());
        mockMvc.perform(post(url).cookie(cookie).with(csrf())).andExpect(status().isOk());
        verify(trainer).prompts(eq(user), any(), any());
        for (var text : List.of(" ", "x".repeat(401), "Hello")) {
            mockMvc.perform(post("/fluency/EN/feedback")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN)
                            .contentType("application/json")
                            .content("""
                    {"bridge":"UK","text":"%s"}
                    """.formatted(text)))
                    .andExpect(text.equals("Hello") ? status().isOk() : status().isBadRequest());
        }
        mockMvc.perform(post("/fluency/EN/feedback")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN)
                        .contentType("application/json")
                        .content("""
                        {"bridge":"UK","text":"Hello","focus":"%s"}
                        """.formatted("x".repeat(801))))
                .andExpect(status().isBadRequest());
        verify(trainer).feedback(eq(user), any(), any());
    }

    @MockitoBean
    AlmoChatService almo;

    @MockitoBean
    AlmoAllowanceService almoAllowances;

    @Test
    void almoPreviewsUseTheExistingMemberAndCsrfBoundary() throws Exception {
        String url = "/almo/chats/EN/replies?stream=true";
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(post(url).with(csrf())).andExpect(status().isUnauthorized());
        mockMvc.perform(post(url).cookie(cookie)).andExpect(status().isForbidden());
        when(almo.reply(
                        eq(user),
                        any(),
                        eq("sent"),
                        eq(com.almonium.analyzer.translator.model.enums.Language.UK),
                        any()))
                .thenAnswer(call -> {
                    java.util.function.Consumer<String> show = call.getArgument(4);
                    show.accept("How are you?");
                    return new AlmoReplyDto("final", false, null);
                });
        var response = mockMvc.perform(post(url)
                        .cookie(cookie)
                        .with(csrf())
                        .contentType("application/json")
                        .content("""
              {"userMessageId":"sent","bridge":"UK"}
              """))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse();
        assertThat(response.getContentType()).startsWith("application/x-ndjson");
        var lines = response.getContentAsString().lines().toList();
        assertThat(lines).hasSize(2);
        assertThat(lines.getFirst()).isEqualTo("{\"preview\":\"How are you?\"}");
        assertThat(lines.getLast()).contains("final", "replyMessageId");
    }

    @Test
    void fluencyReviewsBelongToTheSignedInLearnerAndForgettingRequiresCsrf() throws Exception {
        var url = "/fluency/EN/reviews";
        var id = UUID.randomUUID();
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        mockMvc.perform(get(url).param("bridge", "UK")).andExpect(status().isUnauthorized());
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(trainer.suggestions(eq(user), any(), any()))
                .thenReturn(List.of(new FluencyService.Review(id, "Verb", "Take another picture.", "take-a-photo")));
        mockMvc.perform(get(url).param("bridge", "UK").cookie(cookie))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id.toString()));
        mockMvc.perform(delete(url + "/" + id).cookie(cookie)).andExpect(status().isForbidden());
        mockMvc.perform(delete(url + "/" + id).cookie(cookie).with(csrf())).andExpect(status().isNoContent());
        verify(trainer).forget(eq(user), any(), eq(id));
    }

    @Test
    void streamsMemberFeedbackBehindCsrf() throws Exception {
        var url = "/fluency/EN/feedback/stream";
        stubSuccessfulBearerAuthentication(Instant.now());
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        mockMvc.perform(post(url).with(csrf())).andExpect(status().isUnauthorized());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(post(url).cookie(cookie)).andExpect(status().isForbidden());
        when(trainer.feedback(eq(user), any(), any(), any())).thenAnswer(call -> {
            java.util.function.Consumer<FluencyService.Feedback> preview = call.getArgument(3);
            preview.accept(new FluencyService.Feedback("Hello", null, List.of(), null, null, null, null));
            var tone = new FluencyService.Tone("Hi", "Short");
            FluencyService.Attempt attempt = call.getArgument(2);
            assertThat(attempt.focus()).isEqualTo("Greetings");
            var fix =
                    new FluencyService.Fix("Greeting", "Hallo", "Hello", "Spelling", "Привіт, мамо!", "greeting-hello");
            return new FluencyService.Feedback("Hello", "Good", List.of(fix), tone, tone, null, false);
        });
        var lines = mockMvc.perform(post(url)
                        .cookie(cookie)
                        .with(csrf())
                        .contentType("application/json")
                        .content("""
                {"bridge":"UK","text":"Hallo","source":"Привіт","focus":"Greetings"}
                """))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString(java.nio.charset.StandardCharsets.UTF_8)
                .lines()
                .toList();
        assertThat(lines).hasSize(2);
        assertThat(lines.getFirst()).contains("draft", "Hello");
        assertThat(lines.getLast()).contains("feedback", "Good", "practice", "Привіт, мамо!");
    }

    @Test
    void dailyReadNeedsACookieAndCsrfOrANativeToken() throws Exception {
        var url = "/daily-reads/EN";
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        mockMvc.perform(get(url)).andExpect(status().isUnauthorized());
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(post(url).cookie(cookie)).andExpect(status().isForbidden());
        mockMvc.perform(post(url).cookie(cookie).with(csrf()).param("offset", "900"))
                .andExpect(status().isBadRequest());
        mockMvc.perform(post(url).cookie(cookie).with(csrf())).andExpect(status().isOk());
        verify(dailyReads).create(user, com.almonium.analyzer.translator.model.enums.Language.EN, 0, true);
        mockMvc.perform(post(url).param("queue", "false").header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isOk());
        verify(dailyReads).create(user, com.almonium.analyzer.translator.model.enums.Language.EN, 0, false);
    }

    @Test
    void encounterHistoryIsPrivateAndAcceptsOnlyObservations() throws Exception {
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        var body = """
                {"language":"EN","entries":["fox"],"source":"DISCOVER","kind":"INSPECTED"}
                """;
        mockMvc.perform(get("/encounters/EN")).andExpect(status().isUnauthorized());
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        mockMvc.perform(post("/encounters")
                        .cookie(cookie)
                        .contentType("application/json")
                        .content(body))
                .andExpect(status().isForbidden());
        mockMvc.perform(post("/encounters")
                        .cookie(cookie)
                        .with(csrf())
                        .contentType("application/json")
                        .content(body.replace("INSPECTED", "REVIEWED")))
                .andExpect(status().isBadRequest());
        verify(encounters, never()).record(any(), any());
        mockMvc.perform(post("/encounters")
                        .cookie(cookie)
                        .with(csrf())
                        .contentType("application/json")
                        .content(body))
                .andExpect(status().isNoContent());
        verify(encounters).record(eq(user.getId()), any());
        when(encounters.history(user.getId(), com.almonium.analyzer.translator.model.enums.Language.EN, "fox", 0))
                .thenReturn(new Encounter.Page(List.of(), false));
        mockMvc.perform(get("/encounters/EN")
                        .param("entry", "fox")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.more").value(false));
    }

    @MockitoBean
    EnglishReviewSeedService seed;

    @Test
    void seedingNeedsAnAdminWithARecentLoginAndCsrfAndUsesTheSelectedAccount() throws Exception {
        var target = UUID.randomUUID();
        var path = "/ops/users/" + target + "/review/seed-english";
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        var admin = new FirebaseIdentity(UID, EMAIL, true, Instant.now(), "password", true);
        var stale = new FirebaseIdentity(UID, EMAIL, true, Instant.now().minusSeconds(600), "password", true);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        mockMvc.perform(post(path).cookie(cookie).with(csrf())).andExpect(status().isForbidden());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(admin);
        mockMvc.perform(post(path).cookie(cookie)).andExpect(status().isForbidden());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, true)).thenReturn(stale);
        mockMvc.perform(post(path).cookie(cookie).with(csrf())).andExpect(status().isForbidden());
        verify(seed, never()).seed(any(), any());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, true)).thenReturn(admin);
        when(seed.seed(target, user.getId())).thenReturn(new EnglishReviewSeedService.Result(64, 0, 160));
        mockMvc.perform(post(path).cookie(cookie).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.added").value(64))
                .andExpect(jsonPath("$.reviews").value(160));
    }

    private User user;

    @Test
    void personalShelfUsesTheSessionWithCsrfOrTheNativeBearerIdentity() throws Exception {
        var bookId = UUID.randomUUID();
        var cookie = new Cookie(COOKIE_NAME, SESSION_COOKIE);
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity(Instant.now()));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(books.openReader(user, bookId)).thenReturn(180);
        mockMvc.perform(post("/books/{id}/opened", bookId).cookie(cookie)).andExpect(status().isForbidden());
        mockMvc.perform(
                        post("/books/{id}/opened", bookId)
                                .cookie(cookie)
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string("180"));
        mockMvc.perform(post("/books/{id}/shelf", bookId)
                        .param("action", "REMOVE")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isNoContent());
        verify(books).changeShelf(user, bookId, BookService.ShelfAction.REMOVE);
    }

    @BeforeEach
    void setUp() {
        Profile profile = new Profile();
        user = User.builder()
                .id(UUID.randomUUID())
                .firebaseUid(UID)
                .email(EMAIL)
                .emailVerified(true)
                .profile(profile)
                .build();
    }

    @Test
    void csrfEndpointIssuesCookieAndProtectedSessionExchangeRequiresMatchingToken() throws Exception {
        stubSuccessfulSessionExchange();

        MvcResult csrfResult = mockMvc.perform(get("/public/csrf/token"))
                .andExpect(status().isOk())
                .andExpect(cookie().exists("XSRF-TOKEN"))
                .andReturn();

        Cookie csrfCookie = csrfResult.getResponse().getCookie("XSRF-TOKEN");
        assertThat(csrfCookie).isNotNull();

        mockMvc.perform(post("/auth/session").contentType("application/json").content("{\"idToken\":\"id-token\"}"))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/auth/session")
                        .cookie(csrfCookie)
                        .header("X-XSRF-TOKEN", csrfCookie.getValue())
                        .contentType("application/json")
                        .content("{\"idToken\":\"id-token\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void sessionExchangeWritesHardenedCookie() throws Exception {
        stubSuccessfulSessionExchange();

        mockMvc.perform(
                        post("/auth/session")
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf())
                                .contentType("application/json")
                                .content("{\"idToken\":\"id-token\"}"))
                .andExpect(status().isOk())
                .andExpect(header().string(
                                HttpHeaders.SET_COOKIE,
                                org.hamcrest.Matchers.allOf(
                                        org.hamcrest.Matchers.containsString(COOKIE_NAME + "=" + SESSION_COOKIE),
                                        org.hamcrest.Matchers.containsString("Path=/"),
                                        org.hamcrest.Matchers.containsString("Max-Age=604800"),
                                        org.hamcrest.Matchers.containsString("Secure"),
                                        org.hamcrest.Matchers.containsString("HttpOnly"),
                                        org.hamcrest.Matchers.containsString("SameSite=Lax"))));
    }

    @Test
    void logoutClearsSessionCookieWithoutRequiringAuthentication() throws Exception {
        mockMvc.perform(
                        post("/auth/session/logout")
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().isNoContent())
                .andExpect(header().string(
                                HttpHeaders.SET_COOKIE,
                                org.hamcrest.Matchers.allOf(
                                        org.hamcrest.Matchers.containsString(COOKIE_NAME + "="),
                                        org.hamcrest.Matchers.containsString("Max-Age=0"),
                                        org.hamcrest.Matchers.containsString("HttpOnly"))));
    }

    @Test
    void mutatingBearerRequestDoesNotRequireBrowserCsrfToken() throws Exception {
        stubSuccessfulBearerAuthentication(Instant.now());

        mockMvc.perform(post("/auth/session/logout").header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isNoContent());

        verify(firebaseAuthGateway).verifyIdToken(ID_TOKEN, false);
    }

    @Test
    void recentLoginAcceptsRevocationCheckedBearerToken() throws Exception {
        stubSuccessfulBearerAuthentication(Instant.now());
        when(firebaseAuthGateway.verifyIdToken(ID_TOKEN, true)).thenReturn(identity(Instant.now()));

        mockMvc.perform(get("/auth/session/recent").header(HttpHeaders.AUTHORIZATION, "Bearer " + ID_TOKEN))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(firebaseAuthGateway).verifyIdToken(ID_TOKEN, false);
        verify(firebaseAuthGateway).verifyIdToken(ID_TOKEN, true);
    }

    @Test
    void revokedSessionCannotPassRecentLoginEnforcement() throws Exception {
        FirebaseIdentity identity = identity(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(identity);
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, true))
                .thenThrow(new FirebaseAuthenticationException("revoked"));
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/auth/session/recent").cookie(new Cookie(COOKIE_NAME, SESSION_COOKIE)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("within the last 5")));

        verify(firebaseAuthGateway).verifySessionCookie(SESSION_COOKIE, false);
        verify(firebaseAuthGateway).verifySessionCookie(SESSION_COOKIE, true);
    }

    @Test
    void staleSessionCannotPassRecentLoginEnforcement() throws Exception {
        FirebaseIdentity staleIdentity = identity(Instant.now().minusSeconds(301));
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(staleIdentity);
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, true)).thenReturn(staleIdentity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/auth/session/recent").cookie(new Cookie(COOKIE_NAME, SESSION_COOKIE)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void staleAuthenticatedSessionCanListItsReauthenticationProviders() throws Exception {
        FirebaseIdentity staleIdentity = identity(Instant.now().minusSeconds(301));
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(staleIdentity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
        when(firebaseAuthGateway.getAuthProviders(UID)).thenReturn(List.of(new FirebaseAuthProvider("google", EMAIL)));

        mockMvc.perform(get("/auth/session/providers").cookie(new Cookie(COOKIE_NAME, SESSION_COOKIE)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].provider").value("google"))
                .andExpect(jsonPath("$[0].email").value(EMAIL));
    }

    @Test
    void reauthenticationRefreshesOnlyTheCurrentUsersSession() throws Exception {
        FirebaseIdentity staleIdentity = identity(Instant.now().minusSeconds(301));
        FirebaseIdentity freshIdentity = identity(Instant.now());
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(staleIdentity);
        when(firebaseAuthGateway.verifyIdToken(ID_TOKEN, true)).thenReturn(freshIdentity);
        when(firebaseAuthGateway.createSessionCookie(ID_TOKEN, Duration.ofDays(7)))
                .thenReturn(SESSION_COOKIE);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
        when(userService.getById(user.getId())).thenReturn(user);

        mockMvc.perform(
                        post("/auth/session/reauth")
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf())
                                .cookie(new Cookie(COOKIE_NAME, SESSION_COOKIE))
                                .contentType("application/json")
                                .content("{\"idToken\":\"" + ID_TOKEN + "\"}"))
                .andExpect(status().isOk());

        verify(firebaseAuthGateway).verifyIdToken(ID_TOKEN, true);
        verify(firebaseAuthGateway).createSessionCookie(ID_TOKEN, Duration.ofDays(7));
    }

    @Test
    void reauthenticationRejectsADifferentFirebaseIdentity() throws Exception {
        FirebaseIdentity staleIdentity = identity(Instant.now().minusSeconds(301));
        FirebaseIdentity otherIdentity =
                new FirebaseIdentity("other-uid", "other@example.com", true, Instant.now(), "google.com");
        when(firebaseAuthGateway.verifySessionCookie(SESSION_COOKIE, false)).thenReturn(staleIdentity);
        when(firebaseAuthGateway.verifyIdToken(ID_TOKEN, true)).thenReturn(otherIdentity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
        when(userService.getById(user.getId())).thenReturn(user);

        mockMvc.perform(
                        post("/auth/session/reauth")
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf())
                                .cookie(new Cookie(COOKIE_NAME, SESSION_COOKIE))
                                .contentType("application/json")
                                .content("{\"idToken\":\"" + ID_TOKEN + "\"}"))
                .andExpect(status().isUnauthorized());

        verify(firebaseAuthGateway, never()).createSessionCookie(any(), any(Duration.class));
    }

    @Test
    void provisioningCollisionReturnsConflictWithoutCreatingSessionCookie() throws Exception {
        FirebaseIdentity identity = identity(Instant.now());
        when(firebaseAuthGateway.verifyIdToken("id-token", true)).thenReturn(identity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.empty());
        when(userRepository.existsByEmail(EMAIL)).thenReturn(true);

        mockMvc.perform(
                        post("/auth/session")
                                .with(org.springframework.security.test.web.servlet.request
                                        .SecurityMockMvcRequestPostProcessors.csrf())
                                .contentType("application/json")
                                .content("{\"idToken\":\"id-token\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("already uses")))
                .andExpect(cookie().doesNotExist(COOKIE_NAME));

        verify(firebaseAuthGateway, never()).createSessionCookie(any(), any(Duration.class));
        verify(userRegistrationService, never()).createUserWithDefaultPlan(any(), any(Boolean.class), any());
    }

    private void stubSuccessfulSessionExchange() {
        FirebaseIdentity identity = identity(Instant.now());
        when(firebaseAuthGateway.verifyIdToken("id-token", true)).thenReturn(identity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
        when(userRepository.save(user)).thenReturn(user);
        when(firebaseAuthGateway.createSessionCookie("id-token", Duration.ofDays(7)))
                .thenReturn(SESSION_COOKIE);
    }

    private void stubSuccessfulBearerAuthentication(Instant authenticatedAt) {
        FirebaseIdentity identity = identity(authenticatedAt);
        when(firebaseAuthGateway.verifyIdToken(ID_TOKEN, false)).thenReturn(identity);
        when(userRepository.findByFirebaseUid(UID)).thenReturn(Optional.of(user));
    }

    private FirebaseIdentity identity(Instant authenticatedAt) {
        return new FirebaseIdentity(UID, EMAIL, true, authenticatedAt, "password");
    }
}
