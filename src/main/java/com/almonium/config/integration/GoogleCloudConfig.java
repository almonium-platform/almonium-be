package com.almonium.config.integration;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.config.properties.GoogleProperties;
import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.FixedCredentialsProvider;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.texttospeech.v1.TextToSpeechClient;
import com.google.cloud.texttospeech.v1.TextToSpeechSettings;
import com.google.cloud.translate.v3.LocationName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import com.google.cloud.translate.v3.TranslationServiceSettings;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("!test")
@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GoogleCloudConfig {
    GoogleProperties googleProperties;

    @Bean
    @SneakyThrows(IOException.class)
    public GoogleCredentials googleCredentials() {
        byte[] decodedServiceAccountKey = Base64.getDecoder().decode(googleProperties.getServiceAccountKeyBase64());
        InputStream serviceAccountStream = new ByteArrayInputStream(decodedServiceAccountKey);
        return GoogleCredentials.fromStream(serviceAccountStream);
    }

    @Bean
    public CredentialsProvider googleCredentialsProvider(GoogleCredentials credentials) {
        return FixedCredentialsProvider.create(credentials);
    }

    @Bean
    @SneakyThrows(IOException.class)
    public TextToSpeechClient textToSpeechClient(CredentialsProvider credentialsProvider) {
        TextToSpeechSettings settings = TextToSpeechSettings.newBuilder()
                .setCredentialsProvider(credentialsProvider)
                .build();
        return TextToSpeechClient.create(settings);
    }

    @Bean
    public TranslationServiceClient translationServiceClient(CredentialsProvider credentials) throws IOException {
        var builder = TranslationServiceSettings.newBuilder().setCredentialsProvider(credentials);
        builder.translateTextSettings().setSimpleTimeoutNoRetriesDuration(java.time.Duration.ofSeconds(12));
        return TranslationServiceClient.create(builder.build());
    }

    @Bean
    public LocationName translationLocation(GoogleCredentials credentials) {
        String projectId = credentials instanceof ServiceAccountCredentials account ? account.getProjectId() : null;
        if (projectId == null || projectId.isBlank()) {
            throw new IllegalStateException("Google Translation requires the service account's project_id");
        }
        return LocationName.of(projectId, "global");
    }
}
