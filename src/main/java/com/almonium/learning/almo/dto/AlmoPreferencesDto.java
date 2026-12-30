package com.almonium.learning.almo.dto;

import com.almonium.learning.almo.model.AlmoPreferences.Corrections;
import com.almonium.learning.almo.model.AlmoPreferences.Personality;
import com.almonium.learning.almo.model.AlmoPreferences.ReplyLength;
import com.almonium.user.core.model.entity.Learner;
import jakarta.validation.constraints.NotNull;

/** Personality is the selected tone. The editor echoes the shared value it opened with. */
public record AlmoPreferencesDto(
        @NotNull Personality personality,
        @NotNull Personality sharedPersonality,
        @NotNull Boolean useSharedPersonality,
        @NotNull Corrections corrections,
        @NotNull ReplyLength replyLength) {
    public static AlmoPreferencesDto from(Learner learner) {
        var prefs = learner.effectiveAlmoPreferences();
        return new AlmoPreferencesDto(
                prefs.personality(),
                learner.getUser().getAlmoPersonality(),
                !learner.isAlmoPersonalityOverride(),
                prefs.corrections(),
                prefs.replyLength());
    }
}
