package com.almonium.learning.almo.service;

import static com.almonium.analyzer.translator.model.enums.Language.EN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.almonium.card.core.service.LearnerFinder;
import com.almonium.config.PostgresContainer;
import com.almonium.config.properties.AlmoProperties;
import com.almonium.learning.inference.InferenceClient;
import com.almonium.learning.review.service.ReviewService;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.user.core.model.entity.User;
import io.getstream.chat.java.models.Message;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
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

    @MockitoBean
    EffectiveAccessService access;

    @MockitoBean
    ReviewService reviews;

    @MockitoBean
    AlmoStreamGateway stream;

    @MockitoBean
    InferenceClient model;

    @Test
    void answersFromDueAndRecentlySavedWordsOutsideTheDatabaseTransaction() {
        var user = User.builder()
                .id(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaf90"))
                .build();
        when(access.isPremium(user)).thenReturn(true);
        when(stream.channelId(user.getId(), EN)).thenReturn("conversation");
        when(stream.almoUserId()).thenReturn("almo");
        Message sent = mock(Message.class);
        var author = mock(io.getstream.chat.java.models.User.class);
        when(author.getId()).thenReturn(user.getId().toString());
        when(sent.getUser()).thenReturn(author);
        when(sent.getId()).thenReturn("sent");
        when(sent.getText()).thenReturn("Hello");
        when(stream.recentMessages(eq("conversation"), anyInt())).thenReturn(List.of(sent));
        when(model.complete(eq(InferenceClient.Job.ALMO_CHAT), eq("sent"), anyString(), anyList()))
                .thenAnswer(call -> {
                    assertThat(TransactionSynchronizationManager.isActualTransactionActive())
                            .isFalse();
                    assertThat(call.<String>getArgument(2)).containsSubsequence("scarce - rare", "train - locomotive");
                    return new InferenceClient.Completion("{\"reply\":\"Where are you going?\"}", "test", 20, 5);
                });
        when(stream.sendReply(eq("conversation"), eq("Where are you going?"), any()))
                .thenReturn("reply");
        assertThat(chats.reply(user, EN, "sent").replyMessageId()).isEqualTo("reply");
        assertThat(chats.reply(user, EN, "sent").replyMessageId()).isEqualTo("reply");
        verify(stream).sendReply(anyString(), anyString(), any());
    }
}
