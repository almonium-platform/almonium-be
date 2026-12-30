package com.almonium.analyzer.translator.service;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.cloud.translate.v3.LocationName;
import com.google.cloud.translate.v3.TranslateTextRequest;
import com.google.cloud.translate.v3.TranslateTextResponse;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.util.List;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GooglePassageTranslator {
    private final TranslationServiceClient client;
    private final LocationName location;

    public record Result(List<String> lines, String model) {}

    public Result translate(Language source, Language target, List<String> sentences) {
        var request = TranslateTextRequest.newBuilder()
                .setParent(location.toString())
                .setMimeType("text/plain")
                .setSourceLanguageCode(source.name().toLowerCase(Locale.ROOT))
                .setTargetLanguageCode(target.name().toLowerCase(Locale.ROOT))
                .addAllContents(sentences);
        try {
            try {
                return call(request, "translation-llm");
            } catch (InvalidArgumentException unsupportedPair) {
                // NMT covers additional language pairs. Never retry a quota, access or transport failure.
                return call(request, "nmt");
            }
        } catch (ApiException failure) {
            throw new ApiIntegrationException("Google could not translate the passage", failure);
        }
    }

    private Result call(TranslateTextRequest.Builder request, String model) {
        TranslateTextResponse response = client.translateText(
                request.setModel(location + "/models/general/" + model).build());
        List<String> lines = response.getTranslationsList().stream()
                .map(item -> item.getTranslatedText().strip().replaceAll("\\R+", " "))
                .toList();
        if (lines.size() != request.getContentsCount() || lines.stream().anyMatch(String::isBlank)) {
            throw new ApiIntegrationException("Incomplete passage translation");
        }
        return new Result(lines, model);
    }
}
