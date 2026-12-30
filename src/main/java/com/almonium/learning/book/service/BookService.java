package com.almonium.learning.book.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.card.core.service.LearnerFinder;
import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.BookDetails;
import com.almonium.learning.book.dto.response.BookDto;
import com.almonium.learning.book.dto.response.BookLanguageVariant;
import com.almonium.learning.book.dto.response.BookMiniDetails;
import com.almonium.learning.book.dto.response.BookPassage;
import com.almonium.learning.book.dto.response.BookText;
import com.almonium.learning.book.dto.response.BookshelfViewDto;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.mapper.BookMapper;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.BookFavorite;
import com.almonium.learning.book.model.entity.BookMiniProjection;
import com.almonium.learning.book.model.entity.BookOutline;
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
    BookTextCopies bookTextCopies;

    BookRepository bookRepository;
    UserRepository userRepository;
    LearnerBookProgressRepository learnerBookProgressRepository;
    BookFavoriteRepository bookFavoriteRepository;
    PreparationRepository preparationRepository;

    BookMapper bookMapper;
    ReadingRights readingRights;
    BookSummaries summaries;
    BookPitches pitches;
    BookSubjectsService subjects;

    public List<BookDto> getBooks() {
        return publicShelf(bookRepository.findShelfBy());
    }

    public List<BookDto> getBooksInLanguage(Language language) {
        return publicShelf(bookRepository.findByLanguage(language));
    }

    private List<BookDto> publicShelf(List<Book> candidates) {
        List<Book> books = readingRights.readable(candidates, Book::getWorkSlug);
        var editions = shelfEditions(books.stream().map(Book::getWorkSlug));
        var aligned = publishedBookContentService.alignedEditions();
        var hooks = pitches.hooks(books.stream().map(Book::getWorkSlug).toList());
        var about = subjects.of(books.stream().map(Book::getWorkSlug).toList());
        return books.stream()
                .map(book -> toPublicBookDto(
                        book,
                        editions.getOrDefault(book.getWorkSlug(), List.of()),
                        aligned.getOrDefault(book.getEditionSlug(), Set.of()),
                        hooks.get(book.getWorkSlug()),
                        about.getOrDefault(book.getWorkSlug(), List.of())))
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

    private BookDto toPublicBookDto(
            Book book, List<ShelfEdition> editions, Set<String> aligned, String hook, List<String> about) {
        boolean hasVariant = editions.stream().anyMatch(edition -> edition.language() != book.getLanguage());
        return new BookDto(
                book.getId(),
                book.getEditionSlug(),
                book.getWorkSlug(),
                book.getTitle(),
                book.getAuthor(),
                null,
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
                null,
                hasVariant,
                editions.stream()
                        .anyMatch(e -> e.language() != book.getLanguage() && aligned.contains(e.editionSlug())),
                isTranslation(book),
                book.getAdaptsTo(),
                book.isLevelProvisional(),
                otherTitles(editions, book.getTitle()),
                hook,
                book.getSpelling(),
                about,
                book.getSample());
    }

    private List<BookLanguageVariant> variantsFor(Book primary) {
        var aligned = publishedBookContentService.alignedEditions().getOrDefault(primary.getEditionSlug(), Set.of());
        var variants = bookMapper.toMiniDto(bookRepository.findAvailableLanguagesForBook(primary.getId()));
        variants.forEach(variant -> variant.setAligned(aligned.contains(variant.getEditionSlug())));
        return variants;
    }

    public BookDetails getPublicBook(String editionSlug) {
        Book book = getBookBySlug(editionSlug);
        List<BookLanguageVariant> variants = variantsFor(book);
        BookDetails details = new BookDetails();
        details.setId(book.getId());
        details.setEditionSlug(book.getEditionSlug());
        details.setWorkSlug(book.getWorkSlug());
        String summaryPath = summaries.pathBeside(book).orElse(null);
        details.setHasSummary(summaryPath != null);
        details.setSummaryPath(summaryPath);
        details.setTitle(book.getTitle());
        details.setAuthor(book.getAuthor());
        details.setDescription(book.getDescription());
        tell(details, book.getWorkSlug());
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
        details.setHasTranslation(variants.stream().anyMatch(e -> e.getLanguage() != book.getLanguage()));
        details.setHasParallelTranslation(
                variants.stream().anyMatch(e -> e.getLanguage() != book.getLanguage() && e.isAligned()));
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
        details.setSample(book.getSample());
        return details;
    }

    public BookText getPublicText(String editionSlug) {
        return bookTextCopies.textFor(getBookBySlug(editionSlug).getEditionSlug());
    }

    public BookPassage getPublicPassage(String editionSlug, int sequence, String text) {
        if (sequence < 0 || text.isBlank() || text.codePointCount(0, text.length()) > 300) {
            throw new BadUserRequestActionException("Choose a passage of at most 300 characters");
        }
        BookDetails book = getPublicBook(editionSlug);
        String chapter = PassageSearch.chapterTitle(bookTextCopies.textFor(book.getEditionSlug()), sequence, text);
        return new BookPassage(book, chapter, text);
    }

    public List<BookChapter> getPublicChapters(String editionSlug) {
        return publishedBookContentService.chaptersFor(getBookBySlug(editionSlug));
    }

    public ChapterVocabulary getPublicChapterVocabulary(String editionSlug, int sequence) {
        return publishedBookContentService.vocabularyFor(getBookBySlug(editionSlug), sequence);
    }

    public BookText getPublicParallelBook(String editionSlug, Language language) {
        Book primary = getBookBySlug(editionSlug);
        return parallelInLanguage(primary, language);
    }

    private BookText parallelInLanguage(Book primary, Language language) {
        Book secondary = variantsFor(primary).stream()
                .filter(BookLanguageVariant::isAligned)
                .filter(variant -> variant.getLanguage() == language)
                .map(variant -> getBookById(variant.getId()))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("No aligned edition in this language"));
        if (primary.getId().equals(secondary.getId())) {
            throw new BadUserRequestActionException("This book is already in this language");
        }
        return bookTextCopies.parallelTextFor(primary.getEditionSlug(), secondary.getEditionSlug());
    }

    public BookText getPublicParallelEdition(String editionSlug, String companionSlug) {
        Book primary = getBookBySlug(editionSlug);
        Book secondary = getBookBySlug(companionSlug);
        if (primary.getId().equals(secondary.getId()) || !primary.getWorkSlug().equals(secondary.getWorkSlug())) {
            throw new BadUserRequestActionException("Choose a different edition of the same work");
        }
        // The processor remains authoritative for actual pair compatibility.
        return bookTextCopies.parallelTextFor(primary.getEditionSlug(), secondary.getEditionSlug());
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
                bookRepository.findBooksInProgressByLearner(learnerId, language, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var available = readingRights.readable(
                bookRepository.findAvailableBooks(language, learnerId, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var favorites = readingRights.readable(
                bookRepository.findFavoriteBooks(language, learnerId, includeTranslations),
                BookDetailsProjection::getWorkSlug);
        var editions = shelfEditions(
                Stream.of(started, available, favorites).flatMap(List::stream).map(BookDetailsProjection::getWorkSlug));
        var aligned = publishedBookContentService.alignedEditions();
        var hooks = pitches.hooks(editions.keySet());
        var about = subjects.of(editions.keySet());
        var reading = started.stream()
                .filter(b -> Boolean.TRUE.equals(b.getOnShelf()))
                .toList();
        var other = Stream.concat(
                        started.stream().filter(b -> !Boolean.TRUE.equals(b.getOnShelf())), available.stream())
                .toList();
        var recent = started.stream()
                .filter(b -> b.getOpenedAt() != null)
                .sorted(java.util.Comparator.comparing(BookDetailsProjection::getOpenedAt)
                        .reversed())
                .map(BookDetailsProjection::getId)
                .toList();
        var finished = started.stream()
                .filter(b -> b.getFinishedAt() != null)
                .sorted(java.util.Comparator.comparing(BookDetailsProjection::getFinishedAt)
                        .reversed())
                .map(b -> new BookshelfViewDto.Completion(b.getId(), b.getFinishedAt()))
                .toList();
        return new BookshelfViewDto(
                convertToBookDtos(reading, editions, aligned, fluentLanguages, hooks, about),
                convertToBookDtos(other, editions, aligned, fluentLanguages, hooks, about),
                convertToBookDtos(favorites, editions, aligned, fluentLanguages, hooks, about),
                recent,
                finished);
    }

    /** The pitch of the book's work, where it has one: the page shows it in place of the description. */
    private void tell(BookDetails details, String workSlug) {
        pitches.of(workSlug).ifPresent(pitch -> {
            details.setHook(pitch.getHook());
            details.setWhyRead(pitch.getWhyRead());
        });
    }

    private List<BookDto> convertToBookDtos(
            List<BookDetailsProjection> books,
            Map<String, List<ShelfEdition>> editions,
            Map<String, Set<String>> aligned,
            Set<Language> fluentLanguages,
            Map<String, String> hooks,
            Map<String, List<String>> about) {
        return books.stream()
                .map(book -> {
                    var siblings = editions.getOrDefault(book.getWorkSlug(), List.of());
                    var companions = aligned.getOrDefault(book.getEditionSlug(), Set.of());
                    boolean parallel = siblings.stream()
                            .anyMatch(e -> e.language() != book.getLanguage()
                                    && fluentLanguages.contains(e.language())
                                    && companions.contains(e.editionSlug()));
                    return bookMapper.toDto(
                            book,
                            otherTitles(siblings, book.getTitle()),
                            parallel,
                            hooks.get(book.getWorkSlug()),
                            about.getOrDefault(book.getWorkSlug(), List.of()));
                })
                .toList();
    }

    public boolean deleteBookProgress(User user, UUID bookId) {
        learnerBookProgressRepository.lockReader(user.getId());
        var progress = learnerBookProgressRepository.findByUserIdAndBookId(user.getId(), bookId);
        progress.ifPresent(LearnerBookProgress::resetPlace);
        return progress.isPresent();
    }

    public void saveBookProgress(User user, UUID bookId, int progressPercentage) {
        saveBookProgress(user, bookId, progressPercentage, null);
    }

    /**
     * The percentage always lands; the chapter only when the client sends one, and a client that
     * sends none leaves the last known chapter alone. The count it is read against is the book's.
     */
    public void saveBookProgress(User user, UUID bookId, int progressPercentage, Integer currentChapter) {
        if (progressPercentage < 0 || progressPercentage > 100)
            throw new BadUserRequestActionException("Invalid percentage");
        var progress = progressFor(user, bookId);
        var book = progress.getBook();
        applyReadingPlace(progress, book, currentChapter);
        progress.setProgressPercentage(progressPercentage);
        progress.setLastReadAt(Instant.now());
        if (progressPercentage == 100 && book.getSample() == null) progress.finish(Instant.now());
        learnerBookProgressRepository.save(progress);
    }

    private LearnerBookProgress progressFor(User user, UUID bookId) {
        Book book = getReadableBookById(bookId);
        learnerBookProgressRepository.lockReader(user.getId());
        return learnerBookProgressRepository
                .findByUserIdAndBookId(user.getId(), bookId)
                .orElseGet(() -> {
                    var progress =
                            new LearnerBookProgress(learnerFinder.findLearner(user, book.getLanguage()), book, 0);
                    progress.setLastReadAt(Instant.now());
                    return progress;
                });
    }

    public int openReader(User user, UUID bookId) {
        var progress = progressFor(user, bookId);
        int seconds = progress.open(Instant.now());
        learnerBookProgressRepository.save(progress);
        learnerBookProgressRepository.trimRecent(progress.getLearner().getId());
        return seconds;
    }

    public void clearRecent(User user, Language language) {
        learnerBookProgressRepository.lockReader(user.getId());
        learnerBookProgressRepository.clearRecent(
                learnerFinder.findLearner(user, language).getId());
    }

    public enum ShelfAction {
        ADD,
        REMOVE,
        FINISH,
        REREAD,
        FORGET,
        QUALIFY
    }

    public void changeShelf(User user, UUID bookId, ShelfAction action) {
        var progress = progressFor(user, bookId);
        switch (action) {
            case FORGET -> progress.setOpenedAt(null);
            case REMOVE -> {
                progress.setOnShelf(false);
                progress.setVisitedAt(null);
            }
            case ADD, REREAD, QUALIFY -> {
                if (action == ShelfAction.QUALIFY && progress.getVisitedAt() == null) return;
                if (action == ShelfAction.REREAD) progress.resetPlace();
                progress.setOnShelf(true);
                progress.setLastReadAt(Instant.now());
            }
            case FINISH -> finish(progress);
        }
        learnerBookProgressRepository.save(progress);
    }

    private void finish(LearnerBookProgress progress) {
        if (progress.getBook().getSample() != null)
            throw new BadUserRequestActionException("A sample cannot be finished");
        progress.finish(Instant.now());
        progress.setCurrentChapter(null);
    }

    /** A first certificate requested during a reread still belongs to the original completion. */
    public Instant certificateDate(User user, UUID bookId) {
        var progress = progressFor(user, bookId);
        if (progress.getFinishedAt() == null) {
            finish(progress);
            learnerBookProgressRepository.save(progress);
        }
        return progress.getFinishedAt();
    }

    private static void applyReadingPlace(LearnerBookProgress progress, Book book, Integer currentChapter) {
        if (currentChapter == null) {
            return;
        }
        // the number is a piece's, and most books count their pieces from 0
        boolean known = book.getOutline() != null
                ? BookOutline.place(book.getOutline(), currentChapter) != null
                : currentChapter >= 0 && (book.getChapterCount() == null || currentChapter <= book.getChapterCount());
        if (!known) {
            throw new BadUserRequestActionException("The book has no such chapter.");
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
        Book primary = getReadableBookById(bookId);
        Language language = primary.getLanguage();
        List<BookLanguageVariant> languageVariants = variantsFor(primary);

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
        Book primary = getReadableBookById(bookId);
        UUID learnerId = learnerFinder.findLearner(user, language).getId();
        Set<Language> fluentLanguages = userRepository.findFluentLangsById(user.getId());

        BookDetailsProjection projection =
                bookRepository.findBookDtoById(bookId, learnerId).orElseThrow(EntityNotFoundException::new);

        List<BookLanguageVariant> availableLanguages = variantsFor(primary);
        Optional<BookFavorite> favorite = bookFavoriteRepository.findByLearnerIdAndBookId(learnerId, bookId);

        BookDetails details = bookMapper.toDetailsDto(projection, availableLanguages, favorite);
        tell(details, primary.getWorkSlug());
        details.setHasParallelTranslation(availableLanguages.stream()
                .anyMatch(e -> e.isAligned()
                        && e.getLanguage() != primary.getLanguage()
                        && fluentLanguages.contains(e.getLanguage())));
        return details;
    }

    public BookText getText(User user, UUID bookId) {
        Book book = getReadableBookById(bookId);
        return bookTextCopies.textFor(book.getEditionSlug());
    }

    public BookText getParallelBook(User user, Language language, UUID bookId) {
        return parallelInLanguage(getReadableBookById(bookId), language);
    }
}
