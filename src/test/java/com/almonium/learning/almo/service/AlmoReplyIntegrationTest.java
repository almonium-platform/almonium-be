package com.almonium.learning.almo.service;

import static com.almonium.analyzer.translator.model.enums.Language.EN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.config.properties.AlmoProperties;
import com.almonium.learning.almo.dto.AlmoMemory;
import com.almonium.learning.almo.dto.AlmoPreferencesDto;
import com.almonium.learning.almo.model.AlmoPreferences.Corrections;
import com.almonium.learning.almo.model.AlmoPreferences.Personality;
import com.almonium.learning.almo.model.AlmoPreferences.ReplyLength;
import com.almonium.learning.almo.repository.AlmoMemoryStore;
import com.almonium.learning.almo.repository.AlmoTurnRepository;
import com.almonium.learning.fluency.FluencyReviewRepository;
import com.almonium.learning.fluency.FluencyReviewService;
import com.almonium.learning.fluency.FluencyService;
import com.almonium.learning.inference.InferenceClient;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import io.getstream.chat.java.models.Message;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest(showSql = false)
@ImportTestcontainers(PostgresContainer.class)
@Import({
    AlmoChatService.class,
    AlmoFluency.class,
    FluencyReviewService.class,
    FluencyReviewRepository.class,
    FluencyService.class,
    org.springframework.validation.beanvalidation.LocalValidatorFactoryBean.class,
    AlmoAllowanceService.class,
    AlmoMemoryService.class,
    AlmoMemoryStore.class,
    AlmoLanguageCopy.class,
    AlmoPromptBuilder.class,
    LearnerFinder.class,
    AlmoProperties.class,
    ObjectMapper.class
})
// Match a web request. A test transaction would keep lazy associations alive across the Stream and Studio calls.
@Transactional(propagation = Propagation.NOT_SUPPORTED)
@Sql(
        statements = "delete from user_core where id='01956ce2-34fa-71f2-97b1-dacd41dbaf90'",
        executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
@Sql(
        statements = {
            "insert into user_core(id,username,email,email_verified,registered,setup_step) values ('01956ce2-34fa-71f2-97b1-dacd41dbaf90','almo_tester','almo@example.com',true,now(),'COMPLETED')",
            "insert into learner(id,user_id,language,self_reported_level,active,created_at) values (gen_random_uuid(),'01956ce2-34fa-71f2-97b1-dacd41dbaf90','EN','B1',true,now())",
            """
    insert into card(id,public_id,owner_id,learner_id,language,entry,normalized_form,created_at,updated_at,due_at,frequency)
    select gen_random_uuid(),gen_random_uuid(),user_id,id,'EN',word,word,now(),now(),due,0 from learner
    cross join (values ('scarce', now()-interval '1 hour'),('train',now()+interval '1 day')) words(word,due)
    where user_id='01956ce2-34fa-71f2-97b1-dacd41dbaf90' and language='EN';
    """,
            "insert into translation(id,card_id,translation) select gen_random_uuid(),id,'rare' from card where entry='scarce'",
            "insert into translation(id,card_id,translation) select gen_random_uuid(),id,'locomotive' from card where entry='train'"
        })
class AlmoReplyIntegrationTest {
    @Autowired
    AlmoChatService chats;

    @Autowired
    AlmoMemoryService memory;

    @MockitoBean
    EffectiveAccessService access;

    @MockitoBean
    ReviewService reviews;

    @MockitoBean
    AlmoStreamGateway stream;

    @MockitoBean
    InferenceClient model;

    @Autowired
    AlmoTurnRepository turns;

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    AlmoAllowanceService allowances;

    @Test
    void savedNotesSurviveRequestsAndCannotBeRestoredByAStaleDevice() {
        var user = User.builder()
                .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90"))
                .build();
        jdbc.update(
                "insert into learner(id,user_id,language,self_reported_level,active,created_at) values(gen_random_uuid(),?,'DE','A2',true,now())",
                user.getId());
        assertThat(memory.read(user, EN)).isEqualTo(AlmoMemory.EMPTY);
        var saved = memory.save(
                user, EN, new AlmoMemory(0L, true, List.of("My English exam."), 0L, List.of("  I play the cello.  ")));
        assertThat(saved.personalNotes()).containsExactly("I play the cello.");
        assertThat(memory.read(user, EN)).isEqualTo(saved);
        var german = memory.read(user, Language.DE);
        assertThat(german).isEqualTo(new AlmoMemory(0L, true, List.of(), 1L, saved.personalNotes()));
        assertThatThrownBy(
                        () -> memory.save(User.builder().id(UUID.randomUUID()).build(), EN, saved))
                .isInstanceOf(jakarta.persistence.EntityNotFoundException.class);
        assertThatThrownBy(() -> memory.save(user, EN, AlmoMemory.EMPTY)).isInstanceOf(ResourceConflictException.class);
        var paused = memory.save(
                user, Language.DE, new AlmoMemory(0L, false, List.of("German B2"), 1L, german.personalNotes()));
        assertThat(memory.read(user, Language.DE)).isEqualTo(paused);
        assertThat(memory.read(user, EN)).isEqualTo(saved);

        // Move the hobby to German only, then try restoring it from an old English tab.
        var moved = memory.save(
                user,
                Language.DE,
                new AlmoMemory(paused.revision(), true, saved.personalNotes(), paused.personalRevision(), List.of()));
        assertThat(memory.read(user, EN)).isEqualTo(new AlmoMemory(1L, true, saved.notes(), 2L, List.of()));
        assertThatThrownBy(() -> memory.save(user, EN, saved)).isInstanceOf(ResourceConflictException.class);
        assertThat(memory.read(user, Language.DE)).isEqualTo(moved);
        assertThat(memory.read(user, EN).personalNotes()).isEmpty();

        var shared = memory.save(
                user,
                Language.DE,
                new AlmoMemory(moved.revision(), true, List.of(), moved.personalRevision(), moved.notes()));
        assertThat(memory.read(user, EN).personalNotes()).isEqualTo(shared.personalNotes());
        assertThat(memory.read(user, EN).notes()).isEqualTo(saved.notes());
        var cleared = memory.save(
                user,
                Language.DE,
                new AlmoMemory(shared.revision(), true, List.of(), shared.personalRevision(), List.of()));
        assertThat(memory.read(user, EN).personalNotes()).isEmpty();
        assertThat(memory.read(user, Language.DE)).isEqualTo(cleared);
        assertThat(turns.recent(user.getId())).isEmpty();
        verifyNoInteractions(model, stream, reviews);
    }

    @Test
    void sharingFollowsTheAccountUntilOverriddenWithoutSharingCorrectionsOrSpendingReplies() {
        var user = User.builder()
                .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90"))
                .build();
        jdbc.update(
                "insert into learner(id,user_id,language,self_reported_level,active,created_at) values(gen_random_uuid(),?,'DE','A2',true,now())",
                user.getId());
        var initial = new AlmoPreferencesDto(
                Personality.FRIENDLY, Personality.FRIENDLY, true, Corrections.AS_NEEDED, ReplyLength.REGULAR);
        assertThat(chats.preferences(user, EN)).isEqualTo(initial);
        var preferences = new AlmoPreferencesDto(
                Personality.PLAYFUL, Personality.FRIENDLY, true, Corrections.OFTEN, ReplyLength.BRIEF);
        var saved = chats.savePreferences(user, EN, preferences);
        assertThat(chats.preferences(user, EN)).isEqualTo(saved);
        assertThat(chats.preferences(user, Language.DE))
                .isEqualTo(new AlmoPreferencesDto(
                        Personality.PLAYFUL, Personality.PLAYFUL, true, Corrections.AS_NEEDED, ReplyLength.REGULAR));
        assertThatThrownBy(() -> chats.savePreferences(user, Language.DE, initial))
                .isInstanceOf(ResourceConflictException.class);

        var local = new AlmoPreferencesDto(
                Personality.DIRECT, Personality.PLAYFUL, false, Corrections.ON_REQUEST, ReplyLength.REGULAR);
        assertThat(chats.savePreferences(user, Language.DE, local)).isEqualTo(local);
        assertThat(chats.preferences(user, EN)).isEqualTo(saved);
        chats.savePreferences(
                user,
                EN,
                new AlmoPreferencesDto(
                        Personality.CURIOUS, Personality.PLAYFUL, true, Corrections.OFTEN, ReplyLength.BRIEF));
        assertThat(chats.preferences(user, Language.DE))
                .isEqualTo(new AlmoPreferencesDto(
                        Personality.DIRECT, Personality.CURIOUS, false, Corrections.ON_REQUEST, ReplyLength.REGULAR));
        var rejoined = new AlmoPreferencesDto(
                Personality.CURIOUS, Personality.CURIOUS, true, Corrections.ON_REQUEST, ReplyLength.REGULAR);
        chats.savePreferences(user, Language.DE, rejoined);
        assertThat(chats.preferences(user, Language.DE)).isEqualTo(rejoined);
        assertThat(chats.preferences(user, EN).personality()).isEqualTo(Personality.CURIOUS);

        jdbc.update(
                "insert into learner(id,user_id,language,self_reported_level,active,created_at) values(gen_random_uuid(),?,'FR','A2',true,now())",
                user.getId());
        assertThat(chats.preferences(user, Language.FR).personality()).isEqualTo(Personality.CURIOUS);
        assertThatThrownBy(() -> chats.savePreferences(
                        User.builder().id(UUID.randomUUID()).build(), EN, preferences))
                .isInstanceOf(jakarta.persistence.EntityNotFoundException.class);
        jdbc.update("update learner set active=false where user_id=? and language='DE'", user.getId());
        assertThatThrownBy(() -> chats.savePreferences(user, Language.DE, preferences))
                .isInstanceOf(com.almonium.user.core.exception.BadUserRequestActionException.class);
        assertThat(turns.recent(user.getId())).isEmpty();
        verifyNoInteractions(model, stream);
    }

    @Test
    void freeAccountSharesTenRepliesAcrossLanguagesAndRecoversOneAtATime() {
        UUID owner = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90");
        var user = User.builder().id(owner).build();
        seedReplies(owner, 10);
        var first = turns.findByUserMessageId("sent-10").orElseThrow();
        var blocked = chats.reply(user, EN, "eleventh");
        assertThat(blocked.ceilingReached()).isTrue();
        assertThat(blocked.allowance().dailyLimit()).isEqualTo(10);
        assertThat(blocked.allowance().nextReplyAt())
                .isEqualTo(first.getCreatedAt().plusSeconds(86400));
        assertThat(chats.reply(user, EN, "sent-10").replyMessageId()).isEqualTo("reply-10");
        verifyNoInteractions(model, stream);
        when(access.isPremium(user)).thenReturn(true);
        assertThat(allowances.current(user).nextReplyAt()).isNull();
        when(access.isPremium(user)).thenReturn(false);
        jdbc.update("update almo_turn set created_at = now() - interval '24 hours' where id = ?", first.getId());
        assertThat(allowances.current(user).nextReplyAt()).isNull();
    }

    private void seedReplies(UUID owner, int count) {
        jdbc.update("""
            insert into almo_turn(id,user_id,language,user_message_id,reply_message_id,model,created_at)
            select gen_random_uuid(),?,case when i % 2 = 0 then 'EN' else 'DE' end,
                'sent-' || i,'reply-' || i,'test',now() - i * interval '1 minute' from generate_series(1,?) i
            """, owner, count);
    }

    @Test
    void onlyCompletedTurnsCountAndAnAbandonedClaimCanBeRecovered() {
        UUID owner = UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90");
        UUID old = UUID.randomUUID();
        UUID next = UUID.randomUUID();
        assertThat(turns.claim(old, owner, "EN", "retry")).isOne();
        assertThat(turns.claim(next, owner, "EN", "retry")).isZero();
        assertThat(turns.recent(owner)).hasSize(1);
        assertThat(allowances.current(User.builder().id(owner).build()).nextReplyAt())
                .isNull();
        turns.release(old);
        assertThat(turns.claim(old, owner, "EN", "retry")).isOne();
        jdbc.update("update almo_turn set created_at = now() - interval '3 minutes' where id = ?", old);
        assertThat(turns.claim(next, owner, "EN", "retry")).isOne();
        turns.release(old);
        assertThat(turns.finish(old, "old", "test", 1, 2)).isZero();
        assertThat(turns.finish(next, "reply", "test", 1, 2)).isOne();
        turns.release(next);
        assertThat(turns.claim(old, owner, "EN", "retry")).isZero();
        assertThat(turns.recent(owner)).extracting(t -> t.getReplyMessageId()).containsExactly("reply");
    }

    @Test
    void concurrentRequestsUseOnePromptAndPostOneReplyWithoutHoldingATransaction() throws Exception {
        var user = User.builder()
                .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90"))
                .build();
        chats.savePreferences(
                user,
                EN,
                new AlmoPreferencesDto(
                        Personality.PLAYFUL, Personality.FRIENDLY, true, Corrections.OFTEN, ReplyLength.BRIEF));
        seedReplies(user.getId(), 9);
        when(stream.channelId(user.getId(), EN)).thenReturn("conversation");
        when(stream.almoUserId()).thenReturn("almo");
        Message sent = mock(Message.class);
        var author = mock(io.getstream.chat.java.models.User.class);
        when(author.getId()).thenReturn(user.getId().toString());
        when(sent.getUser()).thenReturn(author);
        when(sent.getId()).thenReturn("sent");
        when(sent.getText()).thenReturn("Hello");
        when(stream.recentMessages(eq("conversation"), anyInt())).thenReturn(List.of(sent));
        CountDownLatch writing = new CountDownLatch(1);
        CountDownLatch finish = new CountDownLatch(1);
        when(model.complete(eq(InferenceClient.Job.ALMO_CHAT), eq("sent"), anyString(), anyList()))
                .thenAnswer(call -> {
                    assertThat(TransactionSynchronizationManager.isActualTransactionActive())
                            .isFalse();
                    assertThat(call.<String>getArgument(2))
                            .contains("gentle humour", "one useful correction", "one short sentence")
                            .doesNotContain("scarce", "locomotive");
                    var vocabulary =
                            call.<List<InferenceClient.Turn>>getArgument(3).getFirst();
                    assertThat(vocabulary.role()).isEqualTo("vocabulary");
                    assertThat(vocabulary.content()).containsSubsequence("scarce", "rare", "train", "locomotive");
                    writing.countDown();
                    assertThat(finish.await(10, TimeUnit.SECONDS)).isTrue();
                    return new InferenceClient.Completion(
                            "{\"intent\":\"conversation\",\"reply\":\"Where are you going?\"}", "test", 20, 5);
                });
        when(stream.sendReply(eq("conversation"), eq("sent"), eq("Where are you going?"), any()))
                .thenReturn("reply");
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var first = executor.submit(() -> chats.reply(user, EN, "sent"));
            try {
                assertThat(writing.await(10, TimeUnit.SECONDS)).isTrue();
                assertThat(chats.reply(user, EN, "sent").replyMessageId()).isNull();
                assertThatThrownBy(() -> allowances.reserve(UUID.randomUUID(), user.getId(), EN, "parallel", 10))
                        .isInstanceOf(ResourceConflictException.class);
                assertThat(turns.findByUserMessageId("parallel")).isEmpty();
                verify(stream, never()).sendReply(any(), any(), any(), any());
            } finally {
                finish.countDown();
            }
            var result = first.get();
            assertThat(result.replyMessageId()).isEqualTo("reply");
            assertThat(result.ceilingReached()).isFalse();
            assertThat(result.allowance().nextReplyAt()).isNotNull();
        }
        assertThat(chats.reply(user, EN, "sent").replyMessageId()).isEqualTo("reply");
        verify(stream).sendReply(anyString(), eq("sent"), anyString(), any());
        verify(model).complete(any(), any(), any(), any());
    }

    @Autowired
    FluencyService trainer;

    @Test
    void completedChatTurnsAndTrainerChecksShareOneRuleAndNeverExposeItOnStream() {
        var user = User.builder()
                .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90"))
                .build();
        jdbc.update(
                "insert into user_fluent_lang(user_id,language) values (?, 'UK'), (?, 'DE')",
                user.getId(),
                user.getId());
        when(stream.channelId(user.getId(), EN)).thenReturn("chat");
        var author = mock(io.getstream.chat.java.models.User.class);
        when(author.getId()).thenReturn(user.getId().toString());
        Message message = mock(Message.class);
        when(message.getUser()).thenReturn(author);
        when(stream.recentMessages(eq("chat"), anyInt())).thenReturn(List.of(message));
        when(stream.sendReply(eq("chat"), anyString(), eq("Where was it?"), eq(java.util.Map.of())))
                .thenReturn("reply1", "reply2", "reply3", "reply4");
        when(model.complete(eq(InferenceClient.Job.ALMO_CHAT), anyString(), anyString(), anyList()))
                .thenReturn(new InferenceClient.Completion("""
                    {"intent":"conversation","reply":"Where was it?","mistake":{"before":"made a photo","after":"took a photo",
                    "kind":"Дієслово","pattern":"take-a-photo","practice":"Вона сфотографувала кота."}}
                    """, "test", 20, 5));
        when(message.getId()).thenReturn("first");
        when(message.getText()).thenReturn("I made a photo.");
        chats.reply(user, EN, "first", Language.UK, null);
        assertThat(trainer.suggestions(user, EN, Language.UK)).isEmpty();
        assertThat(jdbc.queryForObject(
                        "select cardinality(attempts) from fluency_review where learner_id in (select id from learner where user_id=?)",
                        Integer.class,
                        user.getId()))
                .isOne();
        chats.reply(user, EN, "first", Language.UK, null);
        verify(model).complete(eq(InferenceClient.Job.ALMO_CHAT), eq("first"), contains("Ukrainian"), anyList());

        when(model.complete(eq(InferenceClient.Job.FLUENCY_FEEDBACK), anyString(), anyString(), anyList()))
                .thenAnswer(call -> {
                    assertThat(call.<List<InferenceClient.Turn>>getArgument(3)
                                    .getFirst()
                                    .content())
                            .contains("take-a-photo");
                    return new InferenceClient.Completion("""
                    {"natural":"We took a photo.","note":"Verb","fixes":[{"kind":"Verb","before":"made","after":"took","why":"Collocation",
                    "pattern":"take-a-photo","practice":"Зроби фото в музеї."}],"casual":{"text":"A","why":"B"},"formal":{"text":"C","why":"D"}}
                    """, "test", 10, 5);
                });
        trainer.feedback(user, EN, new FluencyService.Attempt(Language.UK, "We made a photo.", null, null, null, null));
        assertThat(trainer.suggestions(user, EN, Language.UK))
                .singleElement()
                .satisfies(review -> assertThat(review.source()).isEqualTo("Зроби фото в музеї."));
        assertThat(trainer.suggestions(user, EN, Language.DE)).isEmpty();
        var previous = trainer.suggestions(user, EN, Language.UK).getFirst();
        trainer.forget(user, EN, previous.id());

        memory.save(user, EN, new AlmoMemory(0L, false, List.of(), 0L, List.of()));
        when(message.getId()).thenReturn("paused");
        when(message.getText()).thenReturn("We made a photo at school.");
        chats.reply(user, EN, "paused", Language.UK, null);
        verify(model)
                .complete(
                        eq(InferenceClient.Job.ALMO_CHAT),
                        eq("paused"),
                        contains("Always set mistake to null"),
                        anyList());
        assertThat(jdbc.queryForObject(
                        "select count(*) from fluency_review where learner_id in (select id from learner where user_id=?)",
                        Integer.class,
                        user.getId()))
                .isZero();
        memory.save(user, EN, new AlmoMemory(1L, true, List.of(), 0L, List.of()));
        for (String place : List.of("park", "school")) {
            when(message.getId()).thenReturn(place);
            when(message.getText()).thenReturn("I made a photo at the " + place + ".");
            chats.reply(user, EN, place, Language.UK, null);
        }
        assertThat(trainer.suggestions(user, EN, Language.UK))
                .singleElement()
                .satisfies(review -> assertThat(review.source()).isEqualTo("Вона сфотографувала кота."));
        verify(stream, times(4)).sendReply(eq("chat"), anyString(), eq("Where was it?"), eq(java.util.Map.of()));
    }
}
