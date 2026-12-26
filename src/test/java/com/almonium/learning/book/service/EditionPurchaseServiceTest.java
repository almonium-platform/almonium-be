package com.almonium.learning.book.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.EditionPurchase;
import com.almonium.learning.book.model.entity.TranslationJob;
import com.almonium.learning.book.model.enums.EditionPurchaseStatus;
import com.almonium.learning.book.model.enums.TranslationJobPhase;
import com.almonium.learning.book.repository.EditionPurchaseRepository;
import com.almonium.learning.rights.service.ReadingRights;
import com.almonium.subscription.exception.PaddleIntegrationException;
import com.almonium.subscription.model.entity.AccessGrant;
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
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class EditionPurchaseServiceTest {
    @Mock
    BookService bookService;

    @Mock
    ReadingRights readingRights;

    @Mock
    StudioClient studioClient;

    @Mock
    TranslationOrderService translationOrderService;

    @Mock
    TranslationJobService translationJobService;

    @Mock
    BookEmailService bookEmailService;

    @Mock
    PlanSubscriptionService planSubscriptionService;

    @Mock
    PaddleApiService paddleApiService;

    @Mock
    AccessGrantService accessGrantService;

    @Mock
    EffectiveAccessService effectiveAccessService;

    @Mock
    EditionPurchaseRepository purchaseRepository;

    @InjectMocks
    EditionPurchaseService service;

    User reader;
    Book effi;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "ownerYesOverWords", 120_000);
        ReflectionTestUtils.setField(service, "maxAttempts", 3);
        ReflectionTestUtils.setField(service, "refundAfter", Duration.ofDays(14));
        reader = new User();
        reader.setId(UUID.randomUUID());
        effi = new Book();
        effi.setId(UUID.randomUUID());
        effi.setTitle("Effi Briest");
        effi.setEditionSlug("effi-briest-de-original");
        effi.setLanguage(Language.DE);
        effi.setWordCount(98_000);
        when(bookService.getBookById(effi.getId())).thenReturn(effi);
        when(readingRights.requireReadable(effi)).thenReturn(effi);
        when(bookService.getAvailableLanguagesForBook(effi.getId())).thenReturn(List.of(Language.DE));
        when(effectiveAccessService.activeGrantFor(reader)).thenReturn(Optional.empty());
        when(purchaseRepository.save(any(EditionPurchase.class))).thenAnswer(invocation -> {
            EditionPurchase purchase = invocation.getArgument(0);
            if (purchase.getId() == null) purchase.setId(UUID.randomUUID());
            return purchase;
        });
    }

    @Test
    void checkoutOpensAPaymentAndPromisesNothingYet() {
        when(paddleApiService.createEditionTransaction(eq(reader), any(UUID.class)))
                .thenReturn(new PaddleApiService.CheckoutTransaction("txn_01", "https://pay.example/?_ptxn=txn_01"));

        String url = service.checkout(reader, effi.getId(), Language.FR, false);

        assertThat(url).isEqualTo("https://pay.example/?_ptxn=txn_01");
        ArgumentCaptor<EditionPurchase> saved = ArgumentCaptor.forClass(EditionPurchase.class);
        verify(purchaseRepository, org.mockito.Mockito.atLeastOnce()).save(saved.capture());
        EditionPurchase purchase = saved.getValue();
        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PENDING);
        assertThat(purchase.getPaddleTransactionId()).isEqualTo("txn_01");
        verify(planSubscriptionService).setCustomerIdIfNeeded(reader);
        verify(translationJobService, never()).startPaid(any(), any());
        verifyNoInteractions(translationOrderService, accessGrantService);
    }

    @Test
    void whereBooksAreOnlyReadAnOperatorMayPayToTryThePurchase() {
        when(studioClient.booksAreOnlyRead()).thenReturn(true);
        when(paddleApiService.createEditionTransaction(eq(reader), any(UUID.class)))
                .thenReturn(new PaddleApiService.CheckoutTransaction("txn_01", "https://pay.example/?_ptxn=txn_01"));

        assertThat(service.offer(reader, true).sold()).isTrue();
        assertThat(service.checkout(reader, effi.getId(), Language.FR, true)).endsWith("_ptxn=txn_01");
    }

    @Test
    void nothingIsSoldToAReaderWhereBooksAreOnlyRead() {
        when(studioClient.booksAreOnlyRead()).thenReturn(true);

        assertThat(service.offer(reader, false).sold()).isFalse();
        assertThatThrownBy(() -> service.checkout(reader, effi.getId(), Language.FR, false))
                .isInstanceOf(ResourceConflictException.class);
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void anEditionThatExistsIsNotSold() {
        when(bookService.getAvailableLanguagesForBook(effi.getId())).thenReturn(List.of(Language.DE, Language.FR));

        assertThatThrownBy(() -> service.checkout(reader, effi.getId(), Language.FR, false))
                .isInstanceOf(BadUserRequestActionException.class);
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void aBookOfAnyLengthIsSold() {
        effi.setWordCount(560_000);
        when(paddleApiService.createEditionTransaction(eq(reader), any(UUID.class)))
                .thenReturn(new PaddleApiService.CheckoutTransaction("txn_01", "https://pay.example/?_ptxn=txn_01"));

        assertThat(service.checkout(reader, effi.getId(), Language.FR, false)).endsWith("_ptxn=txn_01");
    }

    @Test
    void aTranslationOfATranslationIsNotSold() {
        Book translation = new Book();
        translation.setId(UUID.randomUUID());
        translation.setLanguage(Language.EN);
        translation.setOriginalBook(effi);
        translation.setWordCount(98_000);
        when(bookService.getBookById(translation.getId())).thenReturn(translation);
        when(readingRights.requireReadable(translation)).thenReturn(translation);

        assertThatThrownBy(() -> service.checkout(reader, translation.getId(), Language.FR, false))
                .isInstanceOf(BadUserRequestActionException.class);
    }

    @Test
    void aReaderDoesNotPayTwiceForTheSameEdition() {
        when(purchaseRepository.existsByUserIdAndBookIdAndLanguageAndStatusIn(
                        eq(reader.getId()), eq(effi.getId()), eq(Language.FR), any()))
                .thenReturn(true);

        assertThatThrownBy(() -> service.checkout(reader, effi.getId(), Language.FR, false))
                .isInstanceOf(ResourceConflictException.class);
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void anEditionTheStudioCannotMakeIsNotSold() {
        when(translationJobService.estimate(effi, Language.FR)).thenThrow(new ApiIntegrationException("no such pair"));

        assertThatThrownBy(() -> service.checkout(reader, effi.getId(), Language.FR, false))
                .isInstanceOf(ResourceConflictException.class);
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void aPaymentPaddleRefusesLeavesNoPurchaseBehind() {
        when(paddleApiService.createEditionTransaction(eq(reader), any(UUID.class)))
                .thenThrow(new PaddleIntegrationException("down"));

        assertThatThrownBy(() -> service.checkout(reader, effi.getId(), Language.FR, false))
                .isInstanceOf(PaddleIntegrationException.class);
        verify(purchaseRepository).delete(any(EditionPurchase.class));
    }

    @Test
    void theFirstPaymentOpensAPaidRequestAndBringsAMonthOfPremium() {
        EditionPurchase purchase = pending();

        service.paid(purchase.getId(), "txn_paid");

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        assertThat(purchase.getPaddleTransactionId()).isEqualTo("txn_paid");
        assertThat(purchase.getPaidAt()).isNotNull();
        verify(translationOrderService).promise(reader, effi, Language.FR);
        ArgumentCaptor<Instant> until = ArgumentCaptor.forClass(Instant.class);
        verify(accessGrantService).replace(eq(reader), eq(null), eq(Entitlement.PREMIUM), until.capture(), anyString());
        assertThat(until.getValue())
                .isBetween(
                        Instant.now().plus(27, ChronoUnit.DAYS), Instant.now().plus(32, ChronoUnit.DAYS));
        assertThat(purchase.getPremiumGiftUntil()).isEqualTo(until.getValue());
        verifyNoInteractions(translationJobService);
    }

    @Test
    void aLaterPaymentBringsNoGift() {
        EditionPurchase purchase = pending();
        when(purchaseRepository.existsByUserIdAndPaidAtIsNotNull(reader.getId()))
                .thenReturn(true);

        service.paid(purchase.getId(), "txn_paid");

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        assertThat(purchase.getPremiumGiftUntil()).isNull();
        verifyNoInteractions(accessGrantService);
    }

    @Test
    void aMemberOrAReaderWithAGrantGetsNoGift() {
        EditionPurchase member = pending();
        when(effectiveAccessService.isPremium(reader)).thenReturn(true);
        service.paid(member.getId(), "txn_member");

        EditionPurchase granted = pending();
        when(effectiveAccessService.isPremium(reader)).thenReturn(false);
        when(effectiveAccessService.activeGrantFor(reader)).thenReturn(Optional.of(new AccessGrant()));
        service.paid(granted.getId(), "txn_granted");

        assertThat(member.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        assertThat(granted.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        verifyNoInteractions(accessGrantService);
    }

    @Test
    void aPaymentReportedTwiceIsCountedOnce() {
        EditionPurchase purchase = paid(Instant.now());

        service.paid(purchase.getId(), "txn_again");

        assertThat(purchase.getPaddleTransactionId()).isEqualTo("txn_paid");
        verifyNoInteractions(translationOrderService, accessGrantService);
    }

    @Test
    void aPaymentForAPurchaseThisEnvironmentNeverSawIsIgnored() {
        UUID unknown = UUID.randomUUID();
        when(purchaseRepository.findById(unknown)).thenReturn(Optional.empty());

        service.paid(unknown, "txn_elsewhere");

        verifyNoInteractions(translationOrderService, accessGrantService);
    }

    @Test
    void aPaidLongBookWaitsForTheOwnerAndTakesTheJobHeApproves() {
        effi.setWordCount(211_819);
        EditionPurchase purchase = paid(Instant.now());
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());

        service.followUp(purchase.getId());

        verify(translationJobService, never()).startPaid(any(), any());
        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        assertThat(purchase.getJob()).isNull();

        TranslationJob approved = job(TranslationJobPhase.TRANSLATING);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.of(approved));

        service.followUp(purchase.getId());

        assertThat(purchase.getJob()).isSameAs(approved);
        verify(translationJobService, never()).startPaid(any(), any());
    }

    @Test
    void aPaidPurchaseStartsItsJob() {
        EditionPurchase purchase = paid(Instant.now());
        TranslationJob job = job(TranslationJobPhase.TRANSLATING);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());
        when(translationJobService.startPaid(effi, Language.FR)).thenReturn(job);

        service.followUp(purchase.getId());

        assertThat(purchase.getJob()).isSameAs(job);
        assertThat(purchase.getAttempts()).isEqualTo(1);
        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        verify(purchaseRepository).lockFollowUp();
    }

    @Test
    void aPaidPurchaseJoinsAJobAlreadyRunningForThePair() {
        EditionPurchase purchase = paid(Instant.now());
        TranslationJob running = job(TranslationJobPhase.ALIGNING);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.of(running));

        service.followUp(purchase.getId());

        assertThat(purchase.getJob()).isSameAs(running);
        assertThat(purchase.getAttempts()).isZero();
        verify(translationJobService, never()).startPaid(any(), any());
    }

    @Test
    void aRunningJobIsAskedAndLeftAlone() {
        EditionPurchase purchase = paid(Instant.now());
        TranslationJob job = job(TranslationJobPhase.TRANSLATING);
        purchase.setJob(job);
        purchase.setAttempts(1);
        when(translationJobService.refresh(job)).thenReturn(job);

        service.followUp(purchase.getId());

        verify(translationJobService).refresh(job);
        verify(translationJobService, never()).startPaid(any(), any());
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void aJobTheStudioCallsPublishedWaitsForTheBookToArrive() {
        EditionPurchase purchase = paid(Instant.now());
        purchase.setJob(job(TranslationJobPhase.PUBLISHED));
        purchase.setAttempts(1);

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        verify(translationJobService, never()).startPaid(any(), any());
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void aFailedJobIsStartedAgain() {
        EditionPurchase purchase = paid(Instant.now());
        TranslationJob live = job(TranslationJobPhase.TRANSLATING);
        purchase.setJob(live);
        purchase.setAttempts(1);
        when(translationJobService.refresh(live)).thenAnswer(invocation -> {
            live.setPhase(TranslationJobPhase.FAILED);
            return live;
        });
        TranslationJob second = job(TranslationJobPhase.QUEUED);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());
        when(translationJobService.startPaid(effi, Language.FR)).thenReturn(second);

        service.followUp(purchase.getId());

        assertThat(purchase.getJob()).isSameAs(second);
        assertThat(purchase.getAttempts()).isEqualTo(2);
    }

    @Test
    void afterTheLastFailedAttemptTheMoneyGoesBack() {
        EditionPurchase purchase = paid(Instant.now());
        purchase.setJob(job(TranslationJobPhase.FAILED));
        purchase.setAttempts(3);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.REFUNDED);
        assertThat(purchase.getResolvedAt()).isNotNull();
        verify(paddleApiService).refundTransactionInFull(eq("txn_paid"), anyString());
        verify(bookEmailService).editionRefunded(reader, "Effi Briest", Language.FR);
        verify(translationJobService, never()).startPaid(any(), any());
    }

    @Test
    void anEditionNotPublishedInTimeIsRefundedEvenWhileItsJobRuns() {
        EditionPurchase purchase = paid(Instant.now().minus(15, ChronoUnit.DAYS));
        purchase.setJob(job(TranslationJobPhase.TRANSLATING));
        purchase.setAttempts(1);

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.REFUNDED);
        verify(paddleApiService).refundTransactionInFull(eq("txn_paid"), anyString());
    }

    @Test
    void aPurchaseAnOperatorDeclinedIsRefunded() {
        EditionPurchase purchase = paid(Instant.now());
        when(translationOrderService.declined(reader.getId(), effi.getId(), Language.FR))
                .thenReturn(true);

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.REFUNDED);
        verify(translationJobService, never()).startPaid(any(), any());
    }

    @Test
    void aSecondPaymentForTheSameEditionIsRefunded() {
        EditionPurchase purchase = paid(Instant.now());
        when(purchaseRepository.existsByUserIdAndBookIdAndLanguageAndStatusInAndPaidAtBefore(
                        eq(reader.getId()), eq(effi.getId()), eq(Language.FR), any(), eq(purchase.getPaidAt())))
                .thenReturn(true);

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.REFUNDED);
        verify(translationJobService, never()).startPaid(any(), any());
    }

    @Test
    void aRefundPaddleDoesNotTakeLeavesThePurchasePaid() {
        EditionPurchase purchase = paid(Instant.now());
        purchase.setAttempts(3);
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());
        org.mockito.Mockito.doThrow(new PaddleIntegrationException("down"))
                .when(paddleApiService)
                .refundTransactionInFull(anyString(), anyString());

        assertThatThrownBy(() -> service.followUp(purchase.getId())).isInstanceOf(PaddleIntegrationException.class);

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
        verifyNoInteractions(bookEmailService);
    }

    @Test
    void aStudioThatDoesNotTakeTheJobCostsNoAttempt() {
        EditionPurchase purchase = paid(Instant.now());
        when(translationJobService.liveJob(effi.getId(), Language.FR)).thenReturn(Optional.empty());
        when(translationJobService.startPaid(effi, Language.FR)).thenThrow(new ApiIntegrationException("down"));

        assertThatThrownBy(() -> service.followUp(purchase.getId())).isInstanceOf(ApiIntegrationException.class);

        assertThat(purchase.getAttempts()).isZero();
        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.PAID);
    }

    @Test
    void anEditionFoundPublishedAnswersThePurchase() {
        EditionPurchase purchase = paid(Instant.now());
        purchase.setJob(job(TranslationJobPhase.PUBLISHED));
        when(bookService.getAvailableLanguagesForBook(effi.getId())).thenReturn(List.of(Language.DE, Language.FR));

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.READY);
        verifyNoInteractions(paddleApiService);
    }

    @Test
    void anEditionPublishedBeforeAnyWorkForThePaymentIsRefunded() {
        EditionPurchase purchase = paid(Instant.now());
        when(bookService.getAvailableLanguagesForBook(effi.getId())).thenReturn(List.of(Language.DE, Language.FR));

        service.followUp(purchase.getId());

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.REFUNDED);
        verify(paddleApiService).refundTransactionInFull(eq("txn_paid"), anyString());
    }

    @Test
    void publicationAnswersEveryPaymentWaitingForTheEdition() {
        EditionPurchase purchase = paid(Instant.now());
        Book french = new Book();
        french.setId(UUID.randomUUID());
        french.setLanguage(Language.FR);
        french.setOriginalBook(effi);
        when(purchaseRepository.findByBookIdAndLanguageAndStatus(effi.getId(), Language.FR, EditionPurchaseStatus.PAID))
                .thenReturn(List.of(purchase));

        service.settlePublished(french);

        assertThat(purchase.getStatus()).isEqualTo(EditionPurchaseStatus.READY);
        assertThat(purchase.getResolvedAt()).isNotNull();
    }

    private EditionPurchase pending() {
        EditionPurchase purchase = new EditionPurchase(reader, effi, Language.FR);
        purchase.setId(UUID.randomUUID());
        purchase.setPaddleTransactionId("txn_checkout");
        when(purchaseRepository.findById(purchase.getId())).thenReturn(Optional.of(purchase));
        return purchase;
    }

    private EditionPurchase paid(Instant paidAt) {
        EditionPurchase purchase = pending();
        purchase.setStatus(EditionPurchaseStatus.PAID);
        purchase.setPaddleTransactionId("txn_paid");
        purchase.setPaidAt(paidAt);
        return purchase;
    }

    private TranslationJob job(TranslationJobPhase phase) {
        TranslationJob job = new TranslationJob();
        job.setId(UUID.randomUUID());
        job.setBook(effi);
        job.setLanguage(Language.FR);
        job.setPhase(phase);
        return job;
    }
}
