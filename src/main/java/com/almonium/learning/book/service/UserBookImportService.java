package com.almonium.learning.book.service;

import static com.almonium.subscription.model.entity.enums.PlanFeature.MAX_BOOK_IMPORTS_ON_SHELF;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.infra.notification.service.NotificationService;
import com.almonium.learning.book.dto.request.BookImportEventRequest;
import com.almonium.learning.book.dto.request.BookImportMetadataRequest;
import com.almonium.learning.book.dto.response.BookChapter;
import com.almonium.learning.book.dto.response.BookImportDto;
import com.almonium.learning.book.dto.response.BookImportQuotaDto;
import com.almonium.learning.book.dto.response.ChapterVocabulary;
import com.almonium.learning.book.dto.response.StoredFile;
import com.almonium.learning.book.model.entity.UserBookImport;
import com.almonium.learning.book.model.enums.BookImportMetadataStatus;
import com.almonium.learning.book.model.enums.BookImportStatus;
import com.almonium.learning.book.repository.UserBookImportRepository;
import com.almonium.subscription.service.PlanValidationService;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
@Transactional
public class UserBookImportService {
    private static final List<String> SUPPORTED_EXTENSIONS = List.of(".epub", ".xml");

    private final UserBookImportRepository repository;
    private final PlanValidationService planValidationService;
    private final StudioClient processorClient;
    private final PublishedBookContentService contentService;
    private final NotificationService notificationService;
    private final LibrarySuggestionService librarySuggestionService;

    public BookImportDto create(
            User user,
            MultipartFile source,
            String title,
            String author,
            String description,
            Language language,
            Integer publicationYear) {
        validateSource(source);
        BookImportQuotaDto quota = quota(user);
        planValidationService.validatePlanFeature(user, MAX_BOOK_IMPORTS_ON_SHELF, quota.used() + 1);

        // The owner may leave every detail blank: the processor reads the file
        // header and proposes the rest, and the owner confirms it afterwards.
        String typedTitle = blankToNull(title);
        String typedAuthor = blankToNull(author);
        UserBookImport bookImport = new UserBookImport();
        bookImport.setId(UUID.randomUUID());
        bookImport.setUser(user);
        bookImport.setTitle(typedTitle == null ? placeholderTitle(source) : typedTitle);
        bookImport.setAuthor(typedAuthor == null ? "" : typedAuthor);
        bookImport.setDescription(description == null ? "" : description.trim());
        bookImport.setLanguage(language);
        bookImport.setPublicationYear(publicationYear);
        bookImport.setStatus(BookImportStatus.QUEUED);
        bookImport.setMetadataStatus(BookImportMetadataStatus.PENDING);
        bookImport.setMetadataProvenance(Map.of());
        bookImport.setError("");
        repository.save(bookImport);

        processorClient.createPrivateImport(
                bookImport.getId(),
                user.getId(),
                user.getUsername(),
                source,
                typedTitle,
                typedAuthor,
                bookImport.getDescription(),
                language,
                publicationYear);
        return toDto(bookImport);
    }

    /** Stores the owner's confirmed details here and in the processor; from then on detections never overwrite them. */
    public BookImportDto confirmMetadata(User user, UUID id, BookImportMetadataRequest request) {
        UserBookImport bookImport = findOwned(user.getId(), id);
        String description =
                request.description() == null ? "" : request.description().trim();
        Map<String, String> provenance = new java.util.HashMap<>(
                bookImport.getMetadataProvenance() == null ? Map.of() : bookImport.getMetadataProvenance());
        markIfChanged(
                provenance, "title", bookImport.getTitle(), request.title().trim());
        markIfChanged(
                provenance, "author", bookImport.getAuthor(), request.author().trim());
        markIfChanged(provenance, "description", bookImport.getDescription(), description);
        markIfChanged(provenance, "language", bookImport.getLanguage(), request.language());
        markIfChanged(provenance, "publication_year", bookImport.getPublicationYear(), request.publicationYear());

        bookImport.setTitle(request.title().trim());
        bookImport.setAuthor(request.author().trim());
        bookImport.setDescription(description);
        bookImport.setLanguage(request.language());
        bookImport.setPublicationYear(request.publicationYear());
        bookImport.setMetadataStatus(BookImportMetadataStatus.CONFIRMED);
        bookImport.setMetadataProvenance(provenance);
        repository.save(bookImport);

        processorClient.updatePrivateImportMetadata(
                bookImport.getId(),
                user.getId(),
                bookImport.getTitle(),
                bookImport.getAuthor(),
                bookImport.getDescription(),
                bookImport.getLanguage(),
                bookImport.getPublicationYear());
        return toDto(bookImport);
    }

    /**
     * Swaps the file behind an import. The processor forgets its copy and reads the new one under the same id, with
     * the owner's confirmed details pinned so detection never overwrites them. No new row, so no allowance spent.
     */
    public BookImportDto replaceFile(User user, UUID id, MultipartFile source) {
        UserBookImport bookImport = findOwned(user.getId(), id);
        if (bookImport.getStatus() != BookImportStatus.READY && bookImport.getStatus() != BookImportStatus.FAILED) {
            throw new ResourceConflictException("Wait for the current import to finish before replacing the file");
        }
        validateSource(source);
        boolean confirmed = bookImport.getMetadataStatus() == BookImportMetadataStatus.CONFIRMED;
        processorClient.deletePrivateImport(bookImport.getId(), user.getId());
        processorClient.createPrivateImport(
                bookImport.getId(),
                user.getId(),
                user.getUsername(),
                source,
                confirmed ? bookImport.getTitle() : null,
                confirmed ? bookImport.getAuthor() : null,
                confirmed ? bookImport.getDescription() : "",
                confirmed ? bookImport.getLanguage() : null,
                confirmed ? bookImport.getPublicationYear() : null);
        bookImport.setStatus(BookImportStatus.QUEUED);
        bookImport.setProgress(0);
        bookImport.setWordCount(0);
        bookImport.setReadingPercentage(0);
        bookImport.setVocabulary(null);
        bookImport.setError("");
        return toDto(repository.save(bookImport));
    }

    /** The processor's copy goes first; a copy it no longer has is tolerated. Suggestions go with the row. */
    public void delete(User user, UUID id) {
        UserBookImport bookImport = findOwned(user.getId(), id);
        processorClient.deletePrivateImport(bookImport.getId(), user.getId());
        repository.delete(bookImport);
    }

    /** The ids an account deletion hands to the processor cleanup; the rows themselves cascade with the user. */
    @Transactional(readOnly = true)
    public List<UUID> importIdsOwnedBy(UUID userId) {
        return repository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(UserBookImport::getId)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BookImportDto> list(User user) {
        return repository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream()
                .map(this::toDto)
                .toList();
    }

    /** The cap is a shelf count, not an allowance: every import the user still has takes a place, and deleting one frees it. */
    @Transactional(readOnly = true)
    public BookImportQuotaDto quota(User user) {
        int limit = planValidationService.effectiveLimit(user, MAX_BOOK_IMPORTS_ON_SHELF);
        long used = repository.countByUserId(user.getId());
        return new BookImportQuotaDto(limit, Math.toIntExact(used));
    }

    @Transactional(readOnly = true)
    public BookImportDto get(User user, UUID id) {
        return toDto(findOwned(user.getId(), id));
    }

    @Transactional(readOnly = true)
    /** The cover the owner's upload carries, or empty when it has none. */
    public Optional<StoredFile> cover(User user, UUID id) {
        UserBookImport bookImport = findOwned(user.getId(), id);
        return bookImport.isHasCover()
                ? processorClient.privateImportCover(bookImport.getId(), user.getId())
                : Optional.empty();
    }

    public byte[] text(User user, UUID id) {
        requireReady(user, id);
        return contentService.privateTextFor(id, user.getId());
    }

    public List<BookChapter> chapters(User user, UUID id) {
        requireReady(user, id);
        return contentService.privateChaptersFor(id, user.getId());
    }

    public ChapterVocabulary chapterVocabulary(User user, UUID id, int sequence) {
        requireReady(user, id);
        return contentService.privateVocabularyFor(id, user.getId(), sequence);
    }

    @Transactional
    public void saveReadingProgress(User user, UUID id, int percentage) {
        if (repository.saveReadingPercentage(id, user.getId(), percentage) == 0) throw new EntityNotFoundException();
    }

    private void requireReady(User user, UUID id) {
        if (findOwned(user.getId(), id).getStatus() != BookImportStatus.READY) {
            throw new IllegalStateException("Private book is not ready");
        }
    }

    public void applyEvent(BookImportEventRequest event) {
        UserBookImport bookImport = repository
                .findByIdAndUserId(event.importId(), event.ownerId())
                .orElseThrow(EntityNotFoundException::new);
        BookImportStatus previous = bookImport.getStatus();
        BookImportStatus next = BookImportStatus.valueOf(event.status().toUpperCase(Locale.ROOT));
        bookImport.setStatus(next);
        bookImport.setProgress(event.progress());
        bookImport.setWordCount(event.wordCount());
        bookImport.setVocabulary(event.vocabulary());
        bookImport.setOutline(event.outline());
        bookImport.setError(event.error() == null ? "" : event.error());
        applyDetectedMetadata(bookImport, event.metadata());
        if (event.metadata() != null && event.metadata().hasCover() != null) {
            bookImport.setHasCover(event.metadata().hasCover());
        }
        repository.save(bookImport);

        if (previous != next && (next == BookImportStatus.READY || next == BookImportStatus.FAILED)) {
            notificationService.notifyOfBookImport(
                    bookImport.getUser(), bookImport.getId(), bookImport.getTitle(), next == BookImportStatus.READY);
        }
    }

    /** Adopts the processor's proposal until the owner has confirmed the details. */
    private void applyDetectedMetadata(UserBookImport bookImport, BookImportEventRequest.Metadata metadata) {
        if (metadata == null
                || !metadata.detected()
                || bookImport.getMetadataStatus() == BookImportMetadataStatus.CONFIRMED) {
            return;
        }
        if (metadata.title() != null && !metadata.title().isBlank()) bookImport.setTitle(metadata.title());
        if (metadata.author() != null) bookImport.setAuthor(metadata.author());
        if (metadata.description() != null) bookImport.setDescription(metadata.description());
        Language language = languageFromProcessorCode(metadata.language());
        if (language != null) bookImport.setLanguage(language);
        bookImport.setPublicationYear(metadata.publicationYear());
        bookImport.setMetadataProvenance(metadata.provenance() == null ? Map.of() : metadata.provenance());
        bookImport.setMetadataStatus(BookImportMetadataStatus.PROPOSED);
    }

    private static void markIfChanged(Map<String, String> provenance, String field, Object before, Object after) {
        if (!Objects.equals(before, after) || !provenance.containsKey(field)) {
            provenance.put(field, "user");
        }
    }

    static Language languageFromProcessorCode(String code) {
        if (code == null || code.isBlank()) {
            return null;
        }
        try {
            return Language.valueOf(code.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unsupported) {
            return null;
        }
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    /** Shown on the shelf until the file's own title is known. */
    static String placeholderTitle(MultipartFile source) {
        String filename = source.getOriginalFilename();
        if (filename == null || filename.isBlank()) {
            return "Untitled book";
        }
        String stem = filename.replaceFirst("\\.[^.]+$", "")
                .replace('_', ' ')
                .replace('-', ' ')
                .trim();
        return stem.isBlank() ? "Untitled book" : stem;
    }

    private UserBookImport findOwned(UUID userId, UUID id) {
        return repository.findByIdAndUserId(id, userId).orElseThrow(EntityNotFoundException::new);
    }

    private void validateSource(MultipartFile source) {
        String filename = source.getOriginalFilename();
        String lower = filename == null ? "" : filename.toLowerCase(Locale.ROOT);
        if (source.isEmpty() || SUPPORTED_EXTENSIONS.stream().noneMatch(lower::endsWith)) {
            throw new IllegalArgumentException("Only EPUB and TEI XML files are supported");
        }
    }

    private BookImportDto toDto(UserBookImport bookImport) {
        return new BookImportDto(
                bookImport.getId(),
                bookImport.getTitle(),
                bookImport.getAuthor(),
                bookImport.getDescription(),
                bookImport.getLanguage(),
                bookImport.getPublicationYear(),
                bookImport.getStatus(),
                bookImport.getMetadataStatus() == null
                        ? BookImportMetadataStatus.CONFIRMED
                        : bookImport.getMetadataStatus(),
                bookImport.getMetadataProvenance() == null ? Map.of() : bookImport.getMetadataProvenance(),
                bookImport.getProgress(),
                bookImport.getWordCount(),
                bookImport.getError(),
                bookImport.getCreatedAt(),
                bookImport.getUpdatedAt(),
                librarySuggestionService.forImport(bookImport.getId()),
                bookImport.isHasCover(),
                bookImport.getReadingPercentage(),
                bookImport.getVocabulary());
    }
}
