package com.almonium.learning.book.service;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.dto.response.EditionOfferDto;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.EditionPurchase;
import com.almonium.learning.book.model.entity.TranslationJob;
import com.almonium.learning.book.model.enums.EditionPurchaseStatus;
import com.almonium.learning.book.model.enums.TranslationJobPhase;
import com.almonium.learning.book.repository.EditionPurchaseRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.subscription.model.entity.enums.Entitlement;
import com.almonium.subscription.service.AccessGrantService;
import com.almonium.subscription.service.EffectiveAccessService;
import com.almonium.subscription.service.PaddleApiService;
import com.almonium.subscription.service.PlanSubscriptionService;
import com.almonium.user.core.exception.BadUserRequestActionException;
import com.almonium.user.core.exception.ResourceConflictException;
import com.almonium.user.core.model.entity.User;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * A reader pays once to have a missing edition of a book made: for now a translation into a language the book is not
 * in yet. The edition joins the shelf for everyone; the payment only decides that it is made now and not when an
 * operator gets to it. The account's first such payment comes with a month of Premium.
 *
 * <p>A book of any length is sold (the owner, 26 December 2026) and the price is the same for a long one. But the
 * job for an original over {@code owner-yes-over-words} words does not start by itself: it costs many times what
 * was paid, so it waits in the operators' queue for the owner. Approving the pair there starts it; declining it
 * returns the money, and so does saying nothing for {@code refund-after}.
 *
 * <p>The money is answered one of two ways and never left hanging: the edition is published, or the payment is
 * refunded in full. Nobody starts the job by hand. {@link #followUp} is run on a timer for every paid purchase and
 * does whatever is next: starts the job, starts it again after a failure, or gives the money back.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class EditionPurchaseService {
    private static final List<EditionPurchaseStatus> HELD =
            List.of(EditionPurchaseStatus.PAID, EditionPurchaseStatus.READY);
    private static final String GIFT_REASON = "A month of Premium with the account's first edition purchase";

    BookService bookService;
    ReadingRights readingRights;
    StudioClient studioClient;
    TranslationOrderService translationOrderService;
    TranslationJobService translationJobService;
    BookEmailService bookEmailService;
    PlanSubscriptionService planSubscriptionService;
    PaddleApiService paddleApiService;
    AccessGrantService accessGrantService;
    EffectiveAccessService effectiveAccessService;
    EditionPurchaseRepository purchaseRepository;

    @NonFinal
    @Value("${app.books.edition-purchase.owner-yes-over-words:120000}")
    int ownerYesOverWords;

    @NonFinal
    @Value("${app.books.edition-purchase.max-attempts:3}")
    int maxAttempts;

    @NonFinal
    @Value("${app.books.edition-purchase.refund-after:P14D}")
    Duration refundAfter;

    /**
     * Whether this reader may pay for an edition here. Where this environment only reads another's library
     * (staging reads production's), the money is test money and the work is real: production's studio makes the
     * translation. So there only an operator may pay, to try the purchase from payment to publication.
     */
    public boolean soldTo(boolean operator) {
        return operator || !studioClient.booksAreOnlyRead();
    }

    /** An original longer than this is still sold, but its job waits for the owner; the reader is told before paying. */
    public int ownerYesOverWords() {
        return ownerYesOverWords;
    }

    @Transactional(readOnly = true)
    public EditionOfferDto offer(User user, boolean operator) {
        return new EditionOfferDto(soldTo(operator), giftDue(user));
    }

    /**
     * Opens a Paddle payment for this book in this language and answers with the page that takes it. Nothing is
     * promised yet: the purchase stays PENDING until Paddle says the money arrived.
     */
    public String checkout(User user, UUID bookId, Language language, boolean operator) {
        if (!soldTo(operator)) {
            throw new ResourceConflictException(
                    "Here editions are sold to operators only; readers buy them in production");
        }
        Book book = readingRights.requireReadable(bookService.getBookById(bookId));
        if (book.getOriginalBook() != null) {
            throw new BadUserRequestActionException("Pay for a translation of the original, not of a translation");
        }
        if (book.getLanguage() == language) {
            throw new BadUserRequestActionException("%s is the book's own language".formatted(language));
        }
        if (bookService.getAvailableLanguagesForBook(book.getId()).contains(language)) {
            throw new BadUserRequestActionException("%s is already available for this book".formatted(language));
        }
        if (purchaseRepository.existsByUserIdAndBookIdAndLanguageAndStatusIn(user.getId(), bookId, language, HELD)) {
            throw new ResourceConflictException("You already paid for this book in this language");
        }

        try {
            // Asked before any money moves: a pair the studio cannot make, or a studio that is away, sells nothing.
            translationJobService.estimate(book, language);
        } catch (ApiIntegrationException exception) {
            log.warn("The studio gave no estimate, so an edition was not sold", exception);
            throw new ResourceConflictException("This edition cannot be made right now");
        }

        planSubscriptionService.setCustomerIdIfNeeded(user);
        EditionPurchase purchase = purchaseRepository.save(new EditionPurchase(user, book, language));
        try {
            PaddleApiService.CheckoutTransaction transaction =
                    paddleApiService.createEditionTransaction(user, purchase.getId());
            purchase.setPaddleTransactionId(transaction.id());
            purchaseRepository.save(purchase);
            return transaction.checkoutUrl();
        } catch (RuntimeException exception) {
            purchaseRepository.delete(purchase);
            throw exception;
        }
    }

    /**
     * Paddle says the money arrived. The purchase becomes PAID, the reader's request for the pair is opened as a
     * paid one, and the account's first payment brings its month of Premium. The job itself is started by
     * {@link #followUp}, outside this webhook, so a studio that does not answer cannot lose the payment.
     */
    @Transactional
    public void paid(UUID purchaseId, String transactionId) {
        Optional<EditionPurchase> found = purchaseRepository.findById(purchaseId);
        if (found.isEmpty()) {
            // Sandbox payments made from a developer's machine are reported to staging, which never saw them.
            log.warn(
                    "Paddle reported payment {} for an edition purchase this environment does not hold", transactionId);
            return;
        }
        EditionPurchase purchase = found.get();
        if (purchase.getStatus() != EditionPurchaseStatus.PENDING) {
            return;
        }
        User user = purchase.getUser();
        boolean gift = giftDue(user);

        Instant now = Instant.now();
        purchase.setStatus(EditionPurchaseStatus.PAID);
        purchase.setPaddleTransactionId(transactionId);
        purchase.setPaidAt(now);
        translationOrderService.promise(user, purchase.getBook(), purchase.getLanguage());
        if (gift) {
            Instant until = now.atZone(ZoneOffset.UTC).plusMonths(1).toInstant();
            accessGrantService.replace(user, null, Entitlement.PREMIUM, until, GIFT_REASON);
            purchase.setPremiumGiftUntil(until);
        }
        purchaseRepository.save(purchase);
        log.info(
                "Edition purchase {} paid: {} in {}{}",
                purchase.getId(),
                purchase.getBook().getEditionSlug(),
                purchase.getLanguage(),
                gift ? ", with a month of Premium" : "");
        if (waitsForTheOwner(purchase.getBook())) {
            // Said once, as an error, so that it is seen: nothing else tells the owner a payment waits for him.
            log.error(
                    "Edition purchase {} waits for the owner's yes: {} has {} words. Approve or decline {} in the"
                            + " translation queue; the money goes back after {} days",
                    purchase.getId(),
                    purchase.getBook().getEditionSlug(),
                    purchase.getBook().getWordCount(),
                    purchase.getLanguage(),
                    refundAfter.toDays());
        }
    }

    /** The publication webhook: the edition exists, so every payment waiting for it is answered. */
    @Transactional
    public void settlePublished(Book translation) {
        if (translation.getOriginalBook() == null) {
            return;
        }
        List<EditionPurchase> purchases = purchaseRepository.findByBookIdAndLanguageAndStatus(
                translation.getOriginalBook().getId(), translation.getLanguage(), EditionPurchaseStatus.PAID);
        Instant now = Instant.now();
        purchases.forEach(purchase -> ready(purchase, now));
        purchaseRepository.saveAll(purchases);
    }

    public List<UUID> awaitingEdition() {
        return purchaseRepository.findIdsByStatus(EditionPurchaseStatus.PAID);
    }

    /**
     * The next step for one paid purchase, whatever it is. Run again and again until the purchase is READY or
     * REFUNDED; a studio or a Paddle that does not answer throws, undoes this run, and is tried again next time.
     */
    @Transactional
    public void followUp(UUID purchaseId) {
        purchaseRepository.lockFollowUp();
        EditionPurchase purchase = purchaseRepository.findById(purchaseId).orElse(null);
        if (purchase == null || purchase.getStatus() != EditionPurchaseStatus.PAID) {
            return;
        }
        Book book = purchase.getBook();
        Language language = purchase.getLanguage();
        Instant now = Instant.now();

        if (bookService.getAvailableLanguagesForBook(book.getId()).contains(language)) {
            if (purchase.getJob() == null) {
                // Published by somebody else's job between the checkout and the payment: there was nothing to pay for.
                refund(purchase, "the edition was published before work on this payment began", now);
            } else {
                ready(purchase, now);
            }
            return;
        }
        if (purchaseRepository.existsByUserIdAndBookIdAndLanguageAndStatusInAndPaidAtBefore(
                purchase.getUser().getId(), book.getId(), language, HELD, purchase.getPaidAt())) {
            refund(purchase, "the reader had already paid for it", now);
            return;
        }
        if (translationOrderService.declined(purchase.getUser().getId(), book.getId(), language)) {
            refund(purchase, "an operator declined the edition", now);
            return;
        }
        if (purchase.getPaidAt().plus(refundAfter).isBefore(now)) {
            refund(purchase, "the edition was not published within %d days".formatted(refundAfter.toDays()), now);
            return;
        }

        TranslationJob job = purchase.getJob();
        if (job != null) {
            if (job.getPhase().isLive()) {
                job = translationJobService.refresh(job);
            }
            // Published by the studio's account but not on our shelf yet: the publication webhook is on its way.
            if (job.getPhase().isLive() || job.getPhase() == TranslationJobPhase.PUBLISHED) {
                return;
            }
        }
        Optional<TranslationJob> running = translationJobService.liveJob(book.getId(), language);
        if (running.isPresent()) {
            purchase.setJob(running.get());
            purchaseRepository.save(purchase);
            return;
        }
        if (waitsForTheOwner(book)) {
            // Too long to start unasked: the owner approves the pair in the queue, and the job is found above.
            return;
        }
        if (purchase.getAttempts() >= maxAttempts) {
            refund(purchase, "the edition failed %d times".formatted(purchase.getAttempts()), now);
            return;
        }
        purchase.setJob(translationJobService.startPaid(book, language));
        purchase.setAttempts(purchase.getAttempts() + 1);
        purchaseRepository.save(purchase);
        log.info(
                "Edition purchase {}: started job {} for {} in {} (attempt {})",
                purchase.getId(),
                purchase.getJob().getId(),
                book.getEditionSlug(),
                language,
                purchase.getAttempts());
    }

    private boolean waitsForTheOwner(Book book) {
        return book.getWordCount() > ownerYesOverWords;
    }

    private void ready(EditionPurchase purchase, Instant now) {
        purchase.setStatus(EditionPurchaseStatus.READY);
        purchase.setResolvedAt(now);
        purchaseRepository.save(purchase);
    }

    /** The money goes back in full and the reader is told. Paddle is asked first: no refund, no REFUNDED. */
    private void refund(EditionPurchase purchase, String why, Instant now) {
        paddleApiService.refundTransactionInFull(
                purchase.getPaddleTransactionId(), "The edition could not be made: " + why);
        purchase.setStatus(EditionPurchaseStatus.REFUNDED);
        purchase.setResolvedAt(now);
        purchaseRepository.save(purchase);
        log.error(
                "Edition purchase {} refunded: {} in {}, because {}",
                purchase.getId(),
                purchase.getBook().getEditionSlug(),
                purchase.getLanguage(),
                why);
        bookEmailService.editionRefunded(purchase.getUser(), purchase.getBook().getTitle(), purchase.getLanguage());
    }

    /** A month of Premium comes with the account's first payment, and only to a reader who is not a member. */
    private boolean giftDue(User user) {
        return !purchaseRepository.existsByUserIdAndPaidAtIsNotNull(user.getId())
                && effectiveAccessService.activeGrantFor(user).isEmpty()
                && !effectiveAccessService.isPremium(user);
    }
}
