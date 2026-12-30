package com.almonium.learning.almo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;

/** One set per learner language. Only closed choices can affect Almo's instructions. */
@Embeddable
public record AlmoPreferences(
        @NotNull @Enumerated(EnumType.STRING) @Column(name = "almo_personality")
        Personality personality,

        @NotNull @Enumerated(EnumType.STRING) @Column(name = "almo_corrections")
        Corrections corrections,

        @NotNull @Enumerated(EnumType.STRING) @Column(name = "almo_length")
        ReplyLength replyLength) {

    public enum Personality {
        FRIENDLY,
        PLAYFUL,
        CURIOUS,
        DIRECT
    }

    public enum Corrections {
        ON_REQUEST,
        AS_NEEDED,
        OFTEN
    }

    public enum ReplyLength {
        BRIEF,
        REGULAR
    }

    public static final AlmoPreferences DEFAULT =
            new AlmoPreferences(Personality.FRIENDLY, Corrections.AS_NEEDED, ReplyLength.REGULAR);
}
