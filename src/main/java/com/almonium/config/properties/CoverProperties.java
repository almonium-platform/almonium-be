package com.almonium.config.properties;

import static lombok.AccessLevel.PRIVATE;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "covers")
@FieldDefaults(level = PRIVATE)
public class CoverProperties {
    /**
     * A file is taken only when Commons marks its author as dead at least this long (PD-old-N) or the file as CC0.
     * Seventy years is the term where editions are made and in most of the world, and the bar the texts themselves
     * are published under; a hundred would clear every term in force anywhere and leave most books without art.
     */
    @Min(70)
    int minYearsSinceDeath = 70;

    /** How many candidates that pass the licence rule are offered to a judge for one book: four sheets of twelve. */
    @Min(1)
    int maxCandidates = 48;

    /** Commons asks automated clients to say who they are. */
    @NotBlank
    String userAgent = "Almonium/1.0 (https://almonium.com)";
}
