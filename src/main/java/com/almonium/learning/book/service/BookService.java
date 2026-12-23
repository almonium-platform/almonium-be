package com.almonium.learning.book.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.BookDetails;
import com.almonium.learning.book.dto.response.BookDto;
import com.almonium.learning.book.dto.response.BookLanguageVariant;
import com.almonium.learning.book.dto.response.BookMiniDetails;
import com.almonium.learning.book.dto.response.BookshelfViewDto;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.mapper.BookMapper;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.BookFavorite;
import com.almonium.learning.book.model.entity.BookMiniProjection;
import com.almonium.learning.book.model.entity.LearnerBookProgress;
import com.almonium.learning.book.repository.BookFavoriteRepository;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.repository.BookRepository.ShelfEdition;
import com.almonium.learning.book.repository.LearnerBookProgressRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.learning.wanted.repository.PreparationRepository;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.model.entity.Learner;
import com.almonium.user.core.model.entity.User;
import com.almonium.user.core.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
@Transactional
public class BookService {
    LearnerFinder learnerFinder;
    PublishedBookContentService publishedBookContentService;

    BookRepository bookRepository;
    UserRepository userRepository;
    LearnerBookProgressRepository learnerBookProgressRepository;
    BookFavoriteRepository bookFavoriteRepository;
    PreparationRepository preparationRepository;

    BookMapper bookMapper;
    ReadingRights readingRights;
    BookSummaries summaries;

    public List<BookDto> getBooks() {
        return publicShelf(bookRepository.findAll());
    }

    public List<BookDto> getBooksInLanguage(Language language) {
        return publicShelf(bookRepository.findByLanguage(language));
    }

    private List<BookDto> publicShelf(List<Book> candidates) {
        List<Book> books = readingRights.readable(candidates, Book::getWorkSlug);
        var editions = shelfEditions(books.stream().map(Book::getWorkSlug));
        return books.stream()
                .map(book -> toPublicBookDto(book, editions.getOrDefault(book.getWorkSlug(), List.of())))
                .toList();
    }

    // Only look up titles for readable works. One small query serves every edition on the shelf.
    private Map<String, List<ShelfEdition>> shelfEditions(Stream<String> workSlugs) {
        var slugs = workSlugs.distinct().toList();
        if (slugs.isEmpty()) return Map.of();
        return bookRepository.findDistinctByWorkSlugIn(slugs).stream()
                .collect(Collectors.groupingBy(ShelfEdition::workSlug));
    }

    private List<String> otherTitles(List<ShelfEdition> editions, String title) {
        return editions.stream()
                .map(ShelfEdition::title)
                .filter(other -> !other.equals(title))
                .distinct()
                .sorted()
                .toList();
    }

    private BookDto toPublicBookDto(Book book, List<ShelfEdition> editions) {
        boolean hasVariant = editions.stream().anyMatch(edition -> edition.language() != book.getLanguage());
        return new BookDto(
                book.getId(),
                book.getEditionSlug(),
                book.getWorkSlug(),
                book.getTitle(),
                book.getAuthor(),
                book.getDescription(),
                book.getPublicationYear(),
                book.getCoverUrl(),
                book.getWordCount(),
                book.getLanguage(),
                book.getCefrLevel(),
                book.getEditionType(),
                book.getLiteraryRegister(),
                null,
                null,
                book.getChapterCount(),
                hasVariant,
                hasVariant,
                isTranslation(book),
                book.getAdaptsTo(),
                book.isLevelProvisional(),
                otherTitles(editions, book.getTitle()));
    }

    public BookDetails getPublicBook(String editionSlug) {
        Book book = getBookBySlug(editionSlug);
        List<BookLanguageVariant> variants =
                bookMapper.toMiniDto(bookRepository.findAvailableLanguagesForBook(book.getId()));
        BookDetails details = new BookDetails();
        details.setId(book.getId());
        details.setEditionSlug(book.getEditionSlug());
        details.setWorkSlug(book.getWorkSlug());
        details.setHasSummary(summaries.hasSummary(book));
        details.setTitle(book.getTitle());
        details.setAuthor(book.getAuthor());
        details.setDescription(book.getDescription());
        details.setPublicationYear(book.getPublicationYear());
        details.setCoverUrl(book.getCoverUrl());
        details.setWordCount(book.getWordCount());
        details.setVocabulary(book.getVocabulary());
        details.setSpelling(book.getSpelling());
        details.setSpellingUpdated(book.isSpellingUpdated());
        details.setLanguage(book.getLanguage());
        details.setCefrLevel(book.getCefrLevel());
        details.setLevelProvisional(book.isLevelProvisional());
        details.setAdaptsTo(book.getAdaptsTo());
        if (book.isLevelProvisional()) {
            preparationRepository
                    .findFirstByEditionSlugOrderByCreatedAtDesc(book.getEditionSlug())
                    .ifPresent(preparation -> {
                        details.setArrivedFrom(preparation.getSourceKind());
                        details.setArrivedAt(preparation.getCreatedAt());
                    });
        }
        details.setEditionType(book.getEditionType());
        details.setIsTranslation(isTranslation(book));
        boolean parallel = variants.stream().anyMatch(edition -> edition.getLanguage() != book.getLanguage());
        details.setHasTranslation(parallel);
        details.setHasParallelTranslation(parallel);
        if (book.getOriginalBook() != null && !book.getOriginalBook().getTitle().equals(book.getTitle())) {
            details.setOriginalTitle(book.getOriginalBook().getTitle());
        }
        details.setLanguageVariants(variants);
        details.setOriginalLanguage(book.getOriginalLanguage());
        details.setOriginalId(
                book.getOriginalBook() == null
                        ? book.getId()
                        : book.getOriginalBook().getId());
        details.setTranslator(book.getTranslator());
        return details;
    }

    public byte[] getPublicText(String editionSlug) {
        return publishedBookContentService.textFor(getBookBySlug(editionSlug));
    }

    public List<BookChapter> getPublicChapters(String editionSlug) {
        return publishedBookContentService.chaptersFor(getBookBySlug(editionSlug));
    }

    public ChapterVocabulary getPublicChapterVocabulary(String editionSlug, int sequence) {
        return publishedBookContentService.vocabularyFor(getBookBySlug(editionSlug), sequence);
    }

    public byte[] getPublicParallelBook(String editionSlug, Language language) {
        Book primary = getBookBySlug(editionSlug);
        Book secondary = bookRepository.findAvailableLanguagesForBook(primary.getId()).stream()
                .filter(variant -> variant.getLanguage().equals(language))
                .map(variant -> getBookById(variant.getId()))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Book not found in this language"));
        if (primary.getId().equals(secondary.getId())) {
            throw new BadUserRequestActionException("This book is already in this language");
        }
        return publishedBookContentService.parallelTextFor(primary, secondary);
    }

    public byte[] getPublicParallelEdition(String editionSlug, String companionSlug) {
        Book primary = getBookBySlug(editionSlug);
        Book secondary = getBookBySlug(companionSlug);
        if (primary.getId().equals(secondary.getId()) || !primary.getWorkSlug().equals(secondary.getWorkSlug())) {
            throw new BadUserRequestActionException("Choose a different edition of the same work");
        }
        // The processor remains authoritative for actual pair compatibility.
        return publishedBookContentService.parallelTextFor(primary, secondary);
    }

    private boolean isTranslation(Book book) {
        return "machine_translation".equals(book.getEditionType()) || "human_translation".equals(book.getEditionType());
    }

    /** A book a reader asked for by slug: it must exist and be readable from the reader's country. */
    private Book getBookBySlug(String editionSlug) {
        return readingRights.requireReadable(bookRepository
                .findByEditionSlug(editionSlug)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with slug: " + editionSlug)));
    }

    /** A book a reader asked for by id: it must exist and be readable from the reader's country. */
    private Book getReadableBookById(UUID bookId) {
        return readingRights.requireReadable(getBookById(bookId));
    }

    public void addToFavorites(User user, UUID bookId, Language language) {
        Learner learner = learnerFinder.findLearner(user, language);
        Book book = getReadableBookById(bookId);

        BookFavorite bookFavorite = new BookFavorite(learner, book);
        bookFavoriteRepository.save(bookFavorite);
    }

    public boolean deleteFromFavorites(User user, UUID bookId, Language language) {
        Learner learner = learnerFinder.findLearner(user, language);
        return bookFavoriteRepository.deleteByLearnerIdAndBookId(learner.getId(), bookId) > 0;
    }

    public Book getBookById(UUID bookId) {
        return bookRepository
                .findById(bookId)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + bookId));
    }

    public BookshelfViewDto getBooksInLanguage(User user, Language language, boolean includeTranslations) {
        UUID learnerId = learnerFinder.findLearner(user, language).getId();
        Set<Language> fluentLanguages = userRepository.findFluentLangsById(user.getId());

        var started = readingRights.readable(
                bookRepository.findBooksInProgressByLearner(learnerId, language, fluentLanguages, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var available = readingRights.readable(
                bookRepository.findAvailableBooks(language, learnerId, fluentLanguages, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var favorites = readingRights.readable(
                bookRepository.findFavoriteBooks(language, learnerId, fluentLanguages, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var editions = shelfEditions(
                Stream.of(started, available, favorites).flatMap(List::stream).map(BookDetailsProjection::getWorkSlug));
        return new BookshelfViewDto(
                convertToBookDtos(started, editions),
                convertToBookDtos(available, editions),
                convertToBookDtos(favorites, editions));
    }

    private List<BookDto> convertToBookDtos(
            List<BookDetailsProjection> books, Map<String, List<ShelfEdition>> editions) {
        return books.stream()
                .map(book -> bookMapper.toDto(
                        book, otherTitles(editions.getOrDefault(book.getWorkSlug(), List.of()), book.getTitle())))
                .toList();
    }

    public boolean deleteBookProgress(User user, UUID bookId) {
        int deletedCount = learnerBookProgressRepository.deleteByUserIdAndBookId(user.getId(), bookId);
        return deletedCount > 0;
    }

    public void saveBookProgress(User user, UUID bookId, int progressPercentage) {
        saveBookProgress(user, bookId, progressPercentage, null);
    }

    /**
     * The percentage always lands; the chapter only when the client sends one, and a client that
     * sends none leaves the last known chapter alone. The count it is read against is the book's.
     */
    public void saveBookProgress(User user, UUID bookId, int progressPercentage, Integer currentChapter) {
        // Resolve the book first: a withdrawn one is not readable any more, and
        // the reader should be told that rather than have its progress row load
        // an association that no longer resolves.
        Book book = getReadableBookById(bookId);
        Optional<LearnerBookProgress> progressOptional =
                learnerBookProgressRepository.findByUserIdAndBookId(user.getId(), bookId);

        if (progressOptional.isPresent()) {
            LearnerBookProgress progress = progressOptional.get();
            progress.setProgressPercentage(progressPercentage);
            progress.setLastReadAt(Instant.now());
            applyReadingPlace(progress, book, currentChapter);
            learnerBookProgressRepository.save(progress);
            log.debug("Updated progress for user {} and book {}", user.getId(), bookId);
        } else {
            log.debug("No existing progress found for user {} and book {}. Creating new record.", user.getId(), bookId);

            Learner learner = learnerFinder.findLearner(user, book.getLanguage());

            LearnerBookProgress newProgress = new LearnerBookProgress(learner, book, progressPercentage);
            newProgress.setLastReadAt(Instant.now());
            applyReadingPlace(newProgress, book, currentChapter);
            learnerBookProgressRepository.save(newProgress);
        }
    }

    private static void applyReadingPlace(LearnerBookProgress progress, Book book, Integer currentChapter) {
        if (currentChapter == null) {
            return;
        }
        Integer chapterCount = book.getChapterCount();
        if (currentChapter < 1 || (chapterCount != null && chapterCount < currentChapter)) {
            throw new BadUserRequestActionException("The chapter must be between 1 and the book's chapter count.");
        }
        progress.setCurrentChapter(currentChapter);
    }

    // by other services
    public List<Language> getAvailableLanguagesForBook(UUID bookId) {
        return bookRepository.findAvailableLanguagesForBook(bookId).stream()
                .map(BookMiniProjection::getLanguage)
                .toList();
    }

    public BookMiniDetails getBookById(UUID userId, UUID bookId) {
        Language language = getReadableBookById(bookId).getLanguage();

        List<BookLanguageVariant> languageVariants =
                bookMapper.toMiniDto(bookRepository.findAvailableLanguagesForBook(bookId));

        int progressPercentage = learnerBookProgressRepository
                .findByUserIdAndBookId(userId, bookId)
                .map(LearnerBookProgress::getProgressPercentage)
                .orElse(0);

        return BookMiniDetails.builder()
                .languageVariants(languageVariants)
                .language(language)
                .progressPercentage(progressPercentage)
                .build();
    }

    public BookDetails getBookById(User user, Language language, UUID bookId) {
        getReadableBookById(bookId);
        UUID learnerId = learnerFinder.findLearner(user, language).getId();
        Set<Language> fluentLanguages = userRepository.findFluentLangsById(user.getId());

        BookDetailsProjection projection = bookRepository
                .findBookDtoById(bookId, learnerId, fluentLanguages)
                .orElseThrow(EntityNotFoundException::new);

        List<BookLanguageVariant> availableLanguages =
                bookMapper.toMiniDto(bookRepository.findAvailableLanguagesForBook(bookId));
        Optional<BookFavorite> favorite = bookFavoriteRepository.findByLearnerIdAndBookId(learnerId, bookId);

        return bookMapper.toDetailsDto(projection, availableLanguages, favorite);
    }

    public byte[] getText(User user, UUID bookId) {
        Book book = getReadableBookById(bookId);
        return publishedBookContentService.textFor(book);
    }

    public byte[] getParallelBook(User user, Language language, UUID bookId) {
        List<BookLanguageVariant> availableLanguages =
                bookMapper.toMiniDto(bookRepository.findAvailableLanguagesForBook(bookId));

        BookLanguageVariant miniDetails = availableLanguages.stream()
                .filter(book -> book.getLanguage().equals(language))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Book not found in this language"));

        UUID secondId = miniDetails.getId();

        if (bookId.equals(secondId)) {
            throw new BadUserRequestActionException("This book is already in this language");
        }

        return publishedBookContentService.parallelTextFor(getReadableBookById(bookId), getBookById(secondId));
    }
}
