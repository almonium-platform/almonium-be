package com.almonium.config.properties;

import static lombok.AccessLevel.PRIVATE;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "app")
@FieldDefaults(level = PRIVATE)
public class AppProperties {

    @NotBlank
    String name;

    @NotBlank
    String webDomain;

    @NotBlank
    String apiDomain;

    /**
     * The public PostHog project key for pages this service renders itself; the web client carries the same one. Empty
     * outside staging and production, where nothing is counted.
     */
    String analyticsKey;

    /** The browser extension's page in the Chrome Web Store. Until it has one the site does not mention it. */
    String chromeStoreUrl;

    @NotNull
    @Valid
    @NestedConfigurationProperty
    Email email = new Email();

    @NotNull
    @Valid
    @NestedConfigurationProperty
    Auth auth = new Auth();

    @NotNull
    @Valid
    @NestedConfigurationProperty
    Cors cors = new Cors();

    @Getter
    @Setter
    @FieldDefaults(level = PRIVATE)
    public static class Cors {
        /**
         * Origins allowed in addition to the web domain, as Spring origin patterns. Empty everywhere but locally,
         * where a browser tab on any port has to be able to talk to the API.
         */
        @NotNull
        List<String> allowedOriginPatterns = List.of();
    }

    @Getter
    @Setter
    @FieldDefaults(level = PRIVATE)
    public static class Email {
        boolean dryRun;

        @NotBlank
        String apiUrl;

        @NotBlank
        String apiKey;

        @NotBlank
        String fromAddress;

        @NotBlank
        String fromName;
    }

    @Getter
    @Setter
    @FieldDefaults(level = PRIVATE)
    public static class Auth {
        @NotNull
        @Valid
        @NestedConfigurationProperty
        Firebase firebase = new Firebase();

        @Getter
        @Setter
        @FieldDefaults(level = PRIVATE)
        public static class Firebase {
            @Min(60)
            int sessionLifetimeSeconds;

            @Min(1)
            int recentLoginSeconds;
        }
    }
}
