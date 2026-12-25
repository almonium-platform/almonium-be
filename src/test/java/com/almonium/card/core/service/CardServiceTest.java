package com.almonium.card.core.service;

import static lombok.AccessLevel.PRIVATE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.dto.ExampleDto;
import com.almonium.card.core.dto.TagDto;
import com.almonium.card.core.dto.TranslationDto;
import com.almonium.card.core.dto.request.CardCreationDto;
import com.almonium.card.core.dto.request.CardUpdateDto;
import com.almonium.card.core.dto.response.CardDto;
import com.almonium.card.core.mapper.CardMapper;
import com.almonium.card.core.model.entity.CardTag;
import com.almonium.card.core.model.entity.Example;
import com.almonium.card.core.model.entity.LearningItem;
import com.almonium.card.core.model.entity.Tag;
import com.almonium.card.core.model.entity.Translation;
import com.almonium.card.core.model.entity.pk.CardTagPK;
import com.almonium.card.core.repository.CardTagRepository;
import com.almonium.card.core.repository.ExampleRepository;
import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.card.core.repository.TagRepository;
import com.almonium.card.core.repository.TranslationRepository;
import com.almonium.learning.book.model.entity.ChapterPlace;
import com.almonium.learning.book.service.WordSources;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.LearnerRepository;
import com.google.common.collect.Sets;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import lombok.experimental.FieldDefaults;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Refactored test class for the new CardService method signatures
 */
@ExtendWith(MockitoExtension.class)
@FieldDefaults(level = PRIVATE)
class CardServiceTest {

    @Mock
    LearningItemRepository learningItemRepository;

    @Mock
    CardTagRepository cardTagRepository;

    @Mock
    TagRepository tagRepository;

    @Mock
    ExampleRepository exampleRepository;

    @Mock
    TranslationRepository translationRepository;

    @Mock
    LearnerRepository learnerRepository;

    @Mock
    CardMapper cardMapper;

    @Mock
    WordSources wordSources;
    /**
     * NEW: The service now depends on a LearnerFinder to get Learner from (User, Language).
     */
    @Mock
    LearnerFinder learnerFinder;

    @InjectMocks
    CardService cardService;

    @Captor
    ArgumentCaptor<List<CardTag>> captor;

    @DisplayName("Should return a list of CardDto that match the search entry")
    @Test
    void givenSearchEntryAndUser_whenSearchByEntry_thenReturnMatchingCards() {
        // Arrange
        Language language = Language.EN;

        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).language(language).build();

        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId1 = UUID.randomUUID();
        UUID cardId2 = UUID.randomUUID();
        LearningItem card1 = LearningItem.builder().id(cardId1).entry("test1").build();
        LearningItem card2 = LearningItem.builder().id(cardId2).entry("test2").build();
        List<LearningItem> cards = Arrays.asList(card1, card2);
        String entry = "test";

        when(learningItemRepository.findAllByOwnerAndEntryLikeIgnoreCase(learner, "%test%"))
                .thenReturn(cards);

        when(cardMapper.cardEntityToDto(card1))
                .thenReturn(CardDto.builder().id(cardId1).build());
        when(cardMapper.cardEntityToDto(card2))
                .thenReturn(CardDto.builder().id(cardId2).build());

        // Act
        List<CardDto> result = cardService.searchByEntry(entry, language, user);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getId()).isEqualTo(cardId1);
        assertThat(result.get(1).getId()).isEqualTo(cardId2);
    }

    @Test
    @DisplayName("Should attach created translations and examples to their card")
    void givenCardCreationDto_whenCreateCard_thenChildrenOwnTheCard() {
        User user = User.builder().id(UUID.randomUUID()).build();
        Learner learner =
                Learner.builder().id(UUID.randomUUID()).language(Language.FR).build();
        Translation translation = Translation.builder().translation("hello").build();
        Example example =
                Example.builder().example("Bonjour!").translation("Hello!").build();
        LearningItem mappedCard = LearningItem.builder()
                .language(Language.FR)
                .translations(new ArrayList<>(List.of(translation)))
                .examples(new ArrayList<>(List.of(example)))
                .build();
        CardCreationDto dto = CardCreationDto.builder()
                .entry("bonjour")
                .language(Language.FR)
                .translations(new TranslationDto[] {new TranslationDto(null, "hello")})
                .examples(new ExampleDto[] {new ExampleDto(null, "Bonjour!", "Hello!")})
                .build();
        when(learnerFinder.findActiveLearner(user, Language.FR)).thenReturn(learner);
        when(cardMapper.cardDtoToEntity(dto)).thenReturn(mappedCard);

        CardDto createdDto =
                CardDto.builder().id(UUID.randomUUID()).entry("bonjour").build();
        when(cardMapper.cardEntityToDto(mappedCard)).thenReturn(createdDto);

        UUID bookId = UUID.randomUUID();
        dto.setSourceBookId(bookId);
        dto.setSourceChapter(3);
        ChapterPlace place = new ChapterPlace(2, 3, 6);
        when(wordSources.place(user.getId(), bookId, null, 3)).thenReturn(place);

        CardDto result = cardService.createCard(user, dto);

        assertThat(mappedCard.getSourcePlace()).isEqualTo(place);
        assertThat(translation.getCard()).isSameAs(mappedCard);
        assertThat(example.getCard()).isSameAs(mappedCard);
        assertThat(mappedCard.getOwner()).isSameAs(learner);
        assertThat(result).isSameAs(createdDto);
        verify(translationRepository).saveAll(List.of(translation));
        verify(exampleRepository).saveAll(List.of(example));
    }

    @DisplayName("Should return CardDto when getCardById is called")
    @Test
    void givenCardId_whenGetCardById_thenReturnCardDto() {
        // Arrange
        UUID id = UUID.randomUUID();
        LearningItem card = LearningItem.builder().id(id).build();
        CardDto expectedDto = CardDto.builder().id(id).build();

        User user = User.builder().id(UUID.randomUUID()).build();
        when(learningItemRepository.findByIdAndOwnerUserId(id, user.getId())).thenReturn(Optional.of(card));
        when(cardMapper.cardEntityToDto(card)).thenReturn(expectedDto);

        // Act
        CardDto result = cardService.getCardById(user, id);

        // Assert
        assertThat(result).isEqualTo(expectedDto);
    }

    @Test
    @DisplayName("Should not expose another user's card by private ID")
    void givenAnotherUsersCardId_whenGetCardById_thenThrowNotFound() {
        UUID cardId = UUID.randomUUID();
        User user = User.builder().id(UUID.randomUUID()).build();
        when(learningItemRepository.findByIdAndOwnerUserId(cardId, user.getId()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> cardService.getCardById(user, cardId)).isInstanceOf(EntityNotFoundException.class);
        verify(cardMapper, never()).cardEntityToDto(any());
    }

    @Test
    @DisplayName("Should return CardDto when getCardByPublicId is called")
    void givenCardHash_whenGetCardByPublicId_thenReturnCardDto() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        LearningItem card = LearningItem.builder().publicId(uuid).build();
        CardDto expectedDto = CardDto.builder()
                .id(uuid)
                .sourceContext("A sentence of the owner's book.")
                .sourceBookTitle("The owner's own upload")
                .sourceChapter(3)
                .sourcePlace(new ChapterPlace(2, 3, 6))
                .build();

        when(learningItemRepository.getByPublicId(uuid)).thenReturn(Optional.of(card));
        when(cardMapper.cardEntityToDto(card)).thenReturn(expectedDto);

        // Act
        CardDto result = cardService.getCardByPublicId(uuid.toString());

        // Assert
        assertThat(result.getId()).isEqualTo(uuid);
        assertThat(result.getSourceContext()).isNull();
        assertThat(result.getSourceBookTitle()).isNull();
        assertThat(result.getSourceChapter()).isNull();
        assertThat(result.getSourcePlace()).isNull();
    }

    @DisplayName("Should return list of CardDto (for a given user+language) when getUsersCardsOfLang is called")
    @Test
    void givenUserAndLanguage_whenGetUsersCardsOfLang_thenReturnListOfCardDto() {
        // Arrange
        Language language = Language.EN;

        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();

        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId1 = UUID.randomUUID();
        UUID cardId2 = UUID.randomUUID();
        LearningItem card1 = LearningItem.builder().id(cardId1).build();
        LearningItem card2 = LearningItem.builder().id(cardId2).build();
        List<LearningItem> cards = Arrays.asList(card1, card2);

        CardDto dto1 = CardDto.builder().id(cardId1).build();
        CardDto dto2 = CardDto.builder().id(cardId2).build();
        List<CardDto> expectedDtos = Arrays.asList(dto1, dto2);

        when(learningItemRepository.findAllByOwner(learner)).thenReturn(cards);
        when(cardMapper.cardEntityToDto(card1)).thenReturn(dto1);
        when(cardMapper.cardEntityToDto(card2)).thenReturn(dto2);

        // Act
        List<CardDto> result = cardService.getUsersCardsOfLang(user, language);

        // Assert
        assertThat(result).isEqualTo(expectedDtos);
    }

    @Test
    @DisplayName("Should throw exception when getCardByPublicId is called with non-existent UUID")
    void givenNonExistentCardHash_whenGetCardByPublicId_thenThrowException() {
        // Arrange
        UUID random = UUID.randomUUID();

        when(learningItemRepository.getByPublicId(random)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> cardService.getCardByPublicId(random.toString()))
                .isInstanceOf(NoSuchElementException.class);
    }

    @DisplayName("Should delete card by ID")
    @Test
    void givenCardId_whenDeleteById_thenCardIsDeleted() {
        // Arrange
        UUID id = UUID.randomUUID();

        // Act
        User user = User.builder().id(UUID.randomUUID()).build();
        LearningItem card = LearningItem.builder().id(id).build();
        when(learningItemRepository.findByIdAndOwnerUserId(id, user.getId())).thenReturn(Optional.of(card));

        cardService.deleteById(user, id);

        // Assert
        verify(learningItemRepository).delete(card);
    }

    @Test
    @DisplayName("Should not delete another user's card")
    void givenAnotherUsersCardId_whenDeleteById_thenThrowNotFound() {
        UUID cardId = UUID.randomUUID();
        User user = User.builder().id(UUID.randomUUID()).build();
        when(learningItemRepository.findByIdAndOwnerUserId(cardId, user.getId()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> cardService.deleteById(user, cardId)).isInstanceOf(EntityNotFoundException.class);
        verify(learningItemRepository, never()).delete(any());
    }

    @Test
    @DisplayName("Should not update another user's card")
    void givenAnotherUsersCardId_whenUpdateCard_thenThrowNotFound() {
        UUID cardId = UUID.randomUUID();
        User user = User.builder().id(UUID.randomUUID()).build();
        CardUpdateDto dto =
                CardUpdateDto.builder().id(cardId).language(Language.EN).build();
        when(learnerFinder.findLearner(user, Language.EN))
                .thenReturn(Learner.builder().id(UUID.randomUUID()).build());
        when(learningItemRepository.findByIdAndOwnerUserId(cardId, user.getId()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> cardService.updateCard(user, dto)).isInstanceOf(EntityNotFoundException.class);
        verify(learningItemRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should not mutate a translation from another card")
    void givenForeignTranslationId_whenUpdateCard_thenThrowNotFound() {
        UUID cardId = UUID.randomUUID();
        UUID translationId = UUID.randomUUID();
        User user = User.builder().id(UUID.randomUUID()).build();
        LearningItem card = LearningItem.builder()
                .id(cardId)
                .translations(new ArrayList<>())
                .cardTags(Set.of())
                .build();
        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .language(Language.EN)
                .translations(new TranslationDto[] {new TranslationDto(translationId, "stolen")})
                .build();
        when(learnerFinder.findLearner(user, Language.EN))
                .thenReturn(Learner.builder().id(UUID.randomUUID()).build());
        when(learningItemRepository.findByIdAndOwnerUserId(cardId, user.getId()))
                .thenReturn(Optional.of(card));

        assertThatThrownBy(() -> cardService.updateCard(user, dto)).isInstanceOf(EntityNotFoundException.class);
        verify(translationRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should delete specified examples")
    void givenCardUpdateDto_whenUpdateCard_thenExamplesDeleted() {
        // Arrange
        UUID cardId = UUID.randomUUID();
        UUID[] deletedExamplesIds = {UUID.randomUUID(), UUID.randomUUID()};

        List<Example> examples = new ArrayList<>();
        examples.add(Example.builder().id(deletedExamplesIds[0]).build());
        examples.add(Example.builder().id(deletedExamplesIds[1]).build());

        LearningItem card = LearningItem.builder().id(cardId).examples(examples).build();
        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .deletedExamplesIds(deletedExamplesIds)
                .build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(User.builder().id(UUID.randomUUID()).build(), dto);

        // Assert
        for (UUID id : deletedExamplesIds) {
            verify(exampleRepository).delete(argThat(example -> example.getId().equals(id)));
        }
    }

    @DisplayName("Should delete specified translations")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenTranslationsDeleted() {
        // Arrange
        Language language = Language.EN;

        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();

        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        UUID translationId1 = UUID.randomUUID();
        UUID translationId2 = UUID.randomUUID();
        UUID translationId3 = UUID.randomUUID();

        UUID[] deletedTranslationsIds = {translationId2, translationId3};

        List<Translation> translations = new ArrayList<>();
        translations.add(
                Translation.builder().id(translationId1).translation("trans1").build());
        translations.add(
                Translation.builder().id(translationId2).translation("trans2").build());
        translations.add(
                Translation.builder().id(translationId3).translation("trans3").build());

        LearningItem card = LearningItem.builder()
                .id(cardId)
                .translations(translations)
                .cardTags(Set.of())
                .build();

        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .language(language)
                .deletedTranslationsIds(deletedTranslationsIds)
                .deletedExamplesIds(new UUID[] {})
                .tags(new TagDto[] {})
                .translations(new TranslationDto[] {})
                .examples(new ExampleDto[] {})
                .build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        for (UUID id : deletedTranslationsIds) {
            verify(translationRepository)
                    .delete(argThat(translation -> translation.getId().equals(id)));
        }
    }

    @Test
    @DisplayName("Should update existing translations")
    void givenCardUpdateDto_whenUpdateCard_thenExistingTranslationsUpdated() {
        // Arrange
        UUID cardId = UUID.randomUUID();
        TranslationDto[] updatedTranslations = {
            new TranslationDto(UUID.randomUUID(), "updatedTranslation1"),
            new TranslationDto(UUID.randomUUID(), "updatedTranslation2")
        };

        List<Translation> originalTranslations = new ArrayList<>();
        for (TranslationDto t : updatedTranslations) {
            originalTranslations.add(Translation.builder().id(t.getId()).build());
        }

        LearningItem card = LearningItem.builder()
                .id(cardId)
                .translations(originalTranslations)
                .build();
        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .translations(updatedTranslations)
                .build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(User.builder().id(UUID.randomUUID()).build(), dto);

        // Assert
        for (TranslationDto updatedTranslation : updatedTranslations) {
            verify(translationRepository)
                    .save(argThat(tr -> tr.getId().equals(updatedTranslation.getId())
                            && tr.getTranslation().equals(updatedTranslation.getTranslation())));
        }
    }

    @DisplayName("Should update existing examples")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenExistingExamplesUpdated() {
        // Arrange
        Language language = Language.EN;

        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();

        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        UUID exampleId1 = UUID.randomUUID();
        UUID exampleId2 = UUID.randomUUID();

        ExampleDto[] updatedExamples = {
            new ExampleDto(exampleId1, "updatedExample1", "updatedTranslation1"),
            new ExampleDto(exampleId2, "updatedExample2", "updatedTranslation2")
        };

        List<Example> originalExamples = new ArrayList<>();
        originalExamples.add(Example.builder()
                .id(exampleId1)
                .example("originalExample1")
                .translation("originalTranslation1")
                .build());
        originalExamples.add(Example.builder()
                .id(exampleId2)
                .example("originalExample2")
                .translation("originalTranslation2")
                .build());

        LearningItem card = LearningItem.builder()
                .id(cardId)
                .examples(originalExamples)
                .cardTags(Set.of())
                .build();

        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .language(language)
                .examples(updatedExamples)
                .translations(new TranslationDto[] {})
                .tags(new TagDto[] {})
                .deletedTranslationsIds(new UUID[] {})
                .deletedExamplesIds(new UUID[] {})
                .build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        for (ExampleDto updatedExample : updatedExamples) {
            verify(exampleRepository)
                    .save(argThat(example -> example.getId().equals(updatedExample.getId())
                            && example.getExample().equals(updatedExample.getExample())
                            && example.getTranslation().equals(updatedExample.getTranslation())));
        }
    }

    @Test
    @DisplayName("Should create new translations")
    void givenCardUpdateDto_whenUpdateCard_thenNewTranslationsCreated() {
        // Arrange
        UUID cardId = UUID.randomUUID();
        TranslationDto[] newTranslations = {
            new TranslationDto(null, "newTranslation1"), new TranslationDto(null, "newTranslation2")
        };

        LearningItem card = LearningItem.builder()
                .id(cardId)
                .translations(new ArrayList<>())
                .build();
        CardUpdateDto dto =
                CardUpdateDto.builder().id(cardId).translations(newTranslations).build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(User.builder().id(UUID.randomUUID()).build(), dto);

        // Assert
        for (TranslationDto t : newTranslations) {
            verify(translationRepository)
                    .save(argThat(tr -> tr.getTranslation().equals(t.getTranslation())
                            && tr.getCard().equals(card)));
        }
    }

    @DisplayName("Should create new examples")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenNewExamplesCreated() {
        // Arrange
        Language language = Language.EN;
        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();
        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        ExampleDto[] newExamples = {
            new ExampleDto(null, "newExample1", "newTranslation1"),
            new ExampleDto(null, "newExample2", "newTranslation2")
        };

        LearningItem card = LearningItem.builder()
                .id(cardId)
                .examples(new ArrayList<>())
                .cardTags(Set.of())
                .build();
        CardUpdateDto dto = CardUpdateDto.builder()
                .id(cardId)
                .language(language)
                .examples(newExamples)
                .build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        for (ExampleDto e : newExamples) {
            verify(exampleRepository)
                    .save(argThat(ex -> ex.getExample().equals(e.getExample())
                            && ex.getTranslation().equals(e.getTranslation())
                            && ex.getCard().equals(card)));
        }
    }

    @DisplayName("Should update the timestamp of the card")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenTimestampUpdated() {
        // Arrange
        Language language = Language.EN;
        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();
        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        LearningItem card = LearningItem.builder().id(cardId).cardTags(Set.of()).build();
        CardUpdateDto dto =
                CardUpdateDto.builder().id(cardId).language(language).build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        assertThat(card.getUpdatedAt()).isCloseTo(Instant.now(), within(2, ChronoUnit.SECONDS));
    }

    @DisplayName("Should save the updated card")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenCardSaved() {
        // Arrange
        Language language = Language.EN;
        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();
        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        LearningItem card = LearningItem.builder().id(cardId).cardTags(Set.of()).build();
        CardUpdateDto dto =
                CardUpdateDto.builder().id(cardId).language(language).build();

        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        verify(learningItemRepository).save(card);
    }

    @DisplayName("Should update tags for a given card")
    @Test
    void givenCardUpdateDto_whenUpdateCard_thenTagsUpdated() {
        // Arrange
        Language language = Language.EN;
        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();
        when(learnerFinder.findLearner(user, language)).thenReturn(learner);

        UUID cardId = UUID.randomUUID();
        String tagToBeDeleted = "tagtobedeleted";
        String oldTag1 = "oldtag1";
        String oldTag2 = "oldtag2";
        String newTag = "newtag";

        CardUpdateDto dto = createCardUpdateDto(cardId, language, oldTag1, oldTag2, newTag);
        LearningItem card = LearningItem.builder().id(cardId).build();

        CardTag cardTagToBeDeleted = createCardTag(card, learner, tagToBeDeleted);
        CardTag oldCardTag1 = createCardTag(card, learner, oldTag1);
        CardTag oldCardTag2 = createCardTag(card, learner, oldTag2);
        HashSet<CardTag> existingCardTagsSet = Sets.newHashSet(cardTagToBeDeleted, oldCardTag1, oldCardTag2);
        card.setCardTags(existingCardTagsSet);

        mockCardTagRepository(List.of(cardTagToBeDeleted));

        // Act
        cardService.updateCard(user, dto);

        // Assert
        verify(cardTagRepository).delete(cardTagToBeDeleted);
        verify(cardTagRepository, never()).delete(oldCardTag1);
        verify(cardTagRepository, never()).delete(oldCardTag2);

        // Assert that we saved the new tag
        ArgumentCaptor<CardTag> argumentCaptor = ArgumentCaptor.forClass(CardTag.class);
        verify(cardTagRepository, times(1)).save(argumentCaptor.capture());

        List<CardTag> capturedTags = argumentCaptor.getAllValues();
        assertThat(capturedTags)
                .extracting(CardTag::getTag)
                .extracting(Tag::getText)
                .containsExactlyInAnyOrder(newTag);
    }

    @DisplayName("Should return user's cards of the specified language")
    @Test
    void givenUserAndLanguageCode_whenGetUsersCardsOfLang_thenReturnRightCards() {
        // Arrange
        Language testLanguage = Language.DE;
        UUID userId = UUID.randomUUID();
        UUID learnerId = UUID.randomUUID();
        User user = User.builder().id(userId).build();
        Learner learner = Learner.builder().id(learnerId).build();
        when(learnerFinder.findLearner(user, testLanguage)).thenReturn(learner);

        List<LearningItem> mockedCards = List.of(
                LearningItem.builder().id(UUID.randomUUID()).build(),
                LearningItem.builder().id(UUID.randomUUID()).build(),
                LearningItem.builder().id(UUID.randomUUID()).build());
        when(learningItemRepository.findAllByOwner(learner)).thenReturn(mockedCards);

        List<CardDto> mockedCardDtos = new ArrayList<>();
        for (LearningItem card : mockedCards) {
            mockedCardDtos.add(CardDto.builder().id(card.getId()).build());
            when(cardMapper.cardEntityToDto(card))
                    .thenReturn(CardDto.builder().id(card.getId()).build());
        }

        // Act
        List<CardDto> result = cardService.getUsersCardsOfLang(user, testLanguage);

        // Assert
        assertThat(result).hasSize(mockedCardDtos.size()).containsExactlyElementsOf(mockedCardDtos);
    }
    // -------------------------------------------------------------------------
    // Helper methods for building DTOs / mocks
    // -------------------------------------------------------------------------

    private CardUpdateDto createCardUpdateDto(UUID cardId, Language language, String... tags) {
        TagDto[] tagDtos = Arrays.stream(tags).map(TagDto::new).toArray(TagDto[]::new);
        return CardUpdateDto.builder()
                .id(cardId)
                .language(language)
                .translations(new TranslationDto[] {})
                .examples(new ExampleDto[] {})
                .tags(tagDtos)
                .deletedTranslationsIds(new UUID[] {})
                .deletedExamplesIds(new UUID[] {})
                .build();
    }

    private CardTag createCardTag(LearningItem card, Learner learner, String tagText) {
        return CardTag.builder()
                .id(new CardTagPK(card.getId(), UUID.randomUUID()))
                .card(card)
                .tag(new Tag(tagText))
                .learner(learner)
                .build();
    }

    private void mockCardTagRepository(List<CardTag> existingCardTags) {
        // Assume all tags belong to the same card
        LearningItem card = existingCardTags.iterator().next().getCard();
        when(learningItemRepository.findByIdAndOwnerUserId(any(UUID.class), any(UUID.class)))
                .thenReturn(Optional.of(card));

        existingCardTags.forEach(cardTag -> when(cardTagRepository.getByCardAndText(
                        card, cardTag.getTag().getText()))
                .thenReturn(cardTag));
    }
}
