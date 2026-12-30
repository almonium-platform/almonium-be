package com.almonium.user.core.model.entity;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.analyzer.model.enums.CEFR;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.almo.model.AlmoPreferences;
import org.junit.jupiter.api.Test;

class LearnerTest {
    @Test
    void startingALanguageUsesTheSameDefaultsAsTheBuilder() {
        Learner learner = new Learner(new User(), Language.FR, CEFR.B1);

        assertThat(learner.getAlmoPreferences()).isEqualTo(AlmoPreferences.DEFAULT);
        assertThat(learner.isAlmoPersonalityOverride()).isFalse();
        assertThat(learner.effectiveAlmoPreferences()).isEqualTo(AlmoPreferences.DEFAULT);
        assertThat(learner.isActive()).isTrue();
        assertThat(learner.getBookProgresses()).isEmpty();
    }
}
