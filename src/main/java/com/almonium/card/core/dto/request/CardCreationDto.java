package com.almonium.card.core.dto.request;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.dto.ExampleDto;
import com.almonium.card.core.dto.TagDto;
import com.almonium.card.core.dto.TranslationDto;
import com.almonium.card.core.model.enums.LearningIntent;
import com.almonium.card.core.model.enums.LearningItemType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Set;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
public class CardCreationDto {
    @NotBlank
    String entry;

    @NotNull
    Language language;

    @NotEmpty
    TranslationDto[] translations;

    String notes;
    String normalizedForm;
    String lemma;
    LearningItemType itemType;
    String partOfSpeech;
    String selectedSense;
    UUID senseKey;
    String sourceContext;
    /** The library edition the word was met in, sent by the reader and by nothing else. */
    UUID sourceBookId;

    /** The reader's own upload the word was met in, when it was not a library book. */
    UUID sourceImportId;

    /** The book's title and the piece the word was met in, by the number the text gives it. */
    @jakarta.validation.constraints.Size(max = 500)
    String sourceBookTitle;

    @jakarta.validation.constraints.Min(0)
    Integer sourceChapter;

    Set<LearningIntent> learningIntents;
    TagDto[] tags;
    ExampleDto[] examples;
    Boolean activeLearning;
    Boolean irregularPlural;
    Boolean falseFriend;
    Boolean irregularSpelling;
    Boolean learnt;

    String createdAt;
    String updatedAt;
    Integer priority;
}
