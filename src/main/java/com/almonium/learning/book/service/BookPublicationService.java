package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.request.BookPublicationRequest;
import com.almonium.learning.book.dto.request.BookWithdrawalRequest;
import com.almonium.learning.book.dto.response.BookPublicationResponse;
import com.almonium.learning.book.dto.response.BookWithdrawalResponse;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.rights.service.ProductionGate;
import com.almonium.learning.rights.service.WorkRightsService;
import com.almonium.learning.wanted.service.WantService;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookPublicationService {
    private final BookRepository bookRepository;
    private final BookBylines bylines;
    private final TranslationOrderService translationOrderService;
    private final TranslationJobService translationJobService;
    private final EditionPurchaseService editionPurchaseService;
    private final LibrarySuggestionService librarySuggestionService;
    private final WantService wantService;
    private final RestRequestService restRequestService;
    private final ProductionGate productionGate;
    private final WorkRightsService workRightsService;
    private final ApplicationEventPublisher events;

    public BookPublicationResponse publish(BookPublicationRequest request) {
        productionGate.requirePublishable(
                request.workSlug(), request.title(), request.author(), request.publicationYear());
        // Update the work before loading any edition into the persistence context.
        bookRepository.updateAdaptationFloor(request.workSlug(), request.adaptsTo());
        var existing = bookRepository.findAnyByEditionSlug(request.editionSlug());
        Book book = existing.orElseGet(Book::new);
        BookSample sampleBefore = book.getSample();
        int wordsBefore = book.getWordCount();
        // Publishing again is how a withdrawn book comes back.
        book.setWithdrawnAt(null);
        book.setEditionSlug(request.editionSlug());
        book.setWorkSlug(request.workSlug());
        book.setSourceHash(request.sourceHash());
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setDescription(request.description());
        book.setLanguage(request.language());
        bylines.localize(book);
        book.setWordCount(request.wordCount());
        book.setVocabulary(request.vocabulary());
        book.setSpelling(request.spelling());
        book.setSpellingUpdated(Boolean.TRUE.equals(request.spellingUpdated()));
        book.setChapterCount(request.chapterCount());
        book.setOutline(request.outline());
        book.setSample(request.sample());
        book.setPublicationYear(request.publicationYear());
        book.setCoverUrl(request.coverUrl());
        book.setCefrLevel(request.cefrLevel());
        book.setLevelProvisional(Boolean.TRUE.equals(request.levelProvisional()));
        book.setAdaptsTo(request.adaptsTo());
        book.setOriginalLanguage(request.originalLanguage());
        book.setEditionType(request.editionType());
        book.setLiteraryRegister(request.literaryRegister());
        book.setTranslator(request.translator());
        book.setEditionNote(request.editionNote());
        if (request.sourceEditionSlug() != null) {
            book.setOriginalBook(bookRepository
                    .findByEditionSlug(request.sourceEditionSlug())
                    .orElseThrow(() -> new EntityNotFoundException("Source edition must be published first")));
        } else {
            book.setOriginalBook(null);
        }
        boolean newOriginal = existing.isEmpty() && "original".equals(book.getEditionType());
        Book saved = bookRepository.save(book);
        if (saved.getOriginalBook() != null
                && ("machine_translation".equals(saved.getEditionType())
                        || "human_translation".equals(saved.getEditionType()))) {
            translationOrderService.publishTranslation(saved);
            translationJobService.settlePublished(saved);
            editionPurchaseService.settlePublished(saved);
        }
        if (request.externalJobId() != null) {
            librarySuggestionService.settlePublished(request.externalJobId(), saved);
        }
        wantService.settlePublished(saved);
        restRequestService.settlePublished(saved, sampleBefore, wordsBefore);
        workRightsService.recompute(saved.getWorkSlug());
        if (newOriginal) events.publishEvent(new AuthorFollows.NewOriginal(saved));
        events.publishEvent(new BookPublicationChanged(saved.getEditionSlug(), false));
        return new BookPublicationResponse(saved.getId());
    }

    public BookWithdrawalResponse withdraw(BookWithdrawalRequest request) {
        Optional<Book> found = bookRepository.findAnyByEditionSlug(request.editionSlug());
        if (found.isEmpty()) {
            // An edition we never published is already as withdrawn as it gets.
            // Saying so lets a retried takedown finish instead of stalling.
            return new BookWithdrawalResponse(false, null);
        }
        Book book = found.get();
        long translations = bookRepository.countTranslationsOf(book.getId());
        if (translations > 0) {
            throw new IllegalStateException(
                    "Withdraw the %d translation(s) generated from this book first".formatted(translations));
        }
        if (book.getWithdrawnAt() != null) {
            return new BookWithdrawalResponse(false, book.getId());
        }
        book.setWithdrawnAt(Instant.now());
        bookRepository.save(book);
        events.publishEvent(new BookPublicationChanged(book.getEditionSlug(), true));
        return new BookWithdrawalResponse(true, book.getId());
    }
}
