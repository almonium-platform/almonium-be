package com.almonium.analyzer.analyzer.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.analyzer.translator.model.enums.LanguageVariety;
import com.almonium.analyzer.translator.service.TranslationService;
import com.almonium.analyzer.translator.service.VoiceCatalogue;
import com.google.protobuf.ByteString;
import java.util.Optional;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class LanguageProcessor {
    TranslationService googleService;
    VoiceCatalogue voiceCatalogue;

    /** Voice on every play follows the variety (design V7); the vendor code behind it is the catalogue's business. */
    public ByteString textToSpeech(Language language, Optional<LanguageVariety> variety, String text) {
        return googleService.textToSpeech(
                voiceCatalogue.requireVoice(variety.orElseGet(
                        () -> LanguageVariety.defaultFor(language).orElseThrow())),
                text);
    }
}
