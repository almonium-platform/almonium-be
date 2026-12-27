package com.almonium.card.core.dto.request;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.translator.model.enums.Language;
import jakarta.validation.Validation;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class CardCreationDtoTest {
    private final JsonMapper json = JsonMapper.builder().findAndAddModules().build();

    @Test
    void acceptsDiscoverSenseAndSentenceWithoutOptionalFlags() {
        var card = json.readValue("""
                {
                  "entry":"bank", "language":"EN", "translations":[{"translation":"берег"}],
                  "partOfSpeech":"NOUN", "selectedSense":"2: берег",
                  "senseKey":"4d6e4a89-ad7a-5664-a70e-9db86e47ba3a",
                  "sourceContext":"We sat on the bank and watched the boats.",
                  "learningIntents":["UNDERSTAND"], "itemType":"WORD",
                  "examples":[{"example":"We sat on the bank and watched the boats.","translation":""}],
                  "activeLearning":true, "learnt":false, "priority":0
                }
                """, CardCreationDto.class);

        try (var factory = Validation.buildDefaultValidatorFactory()) {
            assertThat(factory.getValidator().validate(card)).isEmpty();
        }
        assertThat(card.getLanguage()).isEqualTo(Language.EN);
        assertThat(card.getSenseKey()).isEqualTo(UUID.fromString("4d6e4a89-ad7a-5664-a70e-9db86e47ba3a"));
        assertThat(card.getExamples()[0].getExample()).isEqualTo(card.getSourceContext());
    }

    @Test
    void requiresLanguageEvenWhenFlagsAreAbsent() {
        var card = json.readValue("""
                {"entry":"bank","translations":[{"translation":"берег"}]}
                """, CardCreationDto.class);

        try (var factory = Validation.buildDefaultValidatorFactory()) {
            assertThat(factory.getValidator().validate(card))
                    .extracting(v -> v.getPropertyPath().toString())
                    .containsExactly("language");
        }
    }
}
