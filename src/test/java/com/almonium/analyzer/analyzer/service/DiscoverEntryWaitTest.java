package com.almonium.analyzer.analyzer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.Wanted;
import com.almonium.learning.lexicon.model.enums.WantedState;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DiscoverEntryWaitTest {
    private static final Wanted WRITING = new Wanted("flânerie", WantedState.WRITING);
    private static final Wanted WRITTEN = new Wanted("flâneries", WantedState.WRITTEN);

    @Mock
    Dictionary dictionary;

    @InjectMocks
    DiscoverEntryWait wait;

    @Test
    void anObservedPhaseChangeReturnsImmediatelyForTheWaitingReader() {
        var generating = new Wanted("flânerie", WantedState.WRITING, "GENERATING");
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(generating);
        assertThat(wait.standing("fr", "flâneries", Duration.ofSeconds(20), "PREPARING"))
                .isEqualTo(generating);
    }

    @Test
    void anEntryThatIsThereIsNotWaitedFor() {
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(WRITTEN);

        assertThat(wait.standing("fr", "flâneries", Duration.ofSeconds(20))).isEqualTo(WRITTEN);

        verify(dictionary, times(1)).awaited(anyString(), anyString(), anyInt());
    }

    @Test
    void aSheetThatDoesNotWaitIsAnsweredAsTheRequestStands() {
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(WRITING);

        assertThat(wait.standing("fr", "flâneries", Duration.ZERO)).isEqualTo(WRITING);

        verify(dictionary, never()).awaited("fr", "flâneries", DiscoverEntryWait.ONE_QUESTION);
    }

    @Test
    void theDictionaryHoldsTheQuestionUntilTheEntryIsWritten() {
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(WRITING);
        when(dictionary.awaited("fr", "flâneries", DiscoverEntryWait.ONE_QUESTION))
                .thenAnswer(held -> {
                    Thread.sleep(600);
                    return WRITING;
                })
                .thenReturn(WRITTEN);

        assertThat(wait.standing("fr", "flâneries", Duration.ofSeconds(20))).isEqualTo(WRITTEN);

        verify(dictionary, times(2)).awaited("fr", "flâneries", DiscoverEntryWait.ONE_QUESTION);
    }

    @Test
    void aDictionaryThatDoesNotHoldTheQuestionIsNotAskedOverAndOver() {
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(WRITING);
        when(dictionary.awaited("fr", "flâneries", DiscoverEntryWait.ONE_QUESTION))
                .thenReturn(WRITING);

        assertThat(wait.standing("fr", "flâneries", Duration.ofSeconds(20))).isEqualTo(WRITING);

        verify(dictionary, times(1)).awaited("fr", "flâneries", DiscoverEntryWait.ONE_QUESTION);
    }

    @Test
    void noRequestIsHeldLongerThanTheLongest() {
        when(dictionary.awaited("fr", "flâneries", 0)).thenReturn(WRITING);
        when(dictionary.awaited("fr", "flâneries", 1)).thenAnswer(held -> {
            Thread.sleep(1000);
            return WRITING;
        });

        assertThat(wait.standing("fr", "flâneries", Duration.ofSeconds(1))).isEqualTo(WRITING);

        verify(dictionary, times(1)).awaited("fr", "flâneries", 1);
    }
}
