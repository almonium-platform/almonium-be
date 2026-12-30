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
@ConfigurationProperties(prefix = "almo")
@FieldDefaults(level = PRIVATE)
public class AlmoProperties {
    /** The Stream user Almo speaks as. It has no row in our database, like the app's own account. */
    @NotBlank
    String userId = "almo";

    /** The most queue words a system prompt is built from: not the whole deck. */
    @Min(1)
    int promptWords = 40;

    /** How many recent messages of the thread are sent along with each turn. */
    @Min(1)
    int historySize = 20;

    /** Replies per account in a rolling 24 hours. Premium and Unlimited share the higher limit. */
    @Min(1)
    int freeDailyMessageCeiling = 10;

    @Min(1)
    int dailyMessageCeiling = 60;
}
