package com.almonium.learning.book.model.entity;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.enums.EditionPurchaseStatus;
import com.almonium.user.core.model.entity.User;
import com.almonium.util.uuid.UuidV7;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

/**
 * One payment by one reader to have a missing edition of a book made: for now, a translation into a language the
 * book is not in yet. The edition joins the shelf for everyone; the payment only decides that it is made now.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
@EqualsAndHashCode(of = {"id"})
@EntityListeners(AuditingEntityListener.class)
@Table(name = "edition_purchase")
public class EditionPurchase {
    @Id
    @UuidV7
    UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    /** Always the original edition; a translation is never translated. */
    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    Book book;

    @Enumerated(EnumType.STRING)
    Language language;

    @Enumerated(EnumType.STRING)
    EditionPurchaseStatus status;

    String paddleTransactionId;

    /** The job making the edition: one this payment started, or one already running when the payment arrived. */
    @ManyToOne
    @JoinColumn(name = "job_id")
    TranslationJob job;

    /** How many jobs this payment has started. A job that fails is started again, up to a limit. */
    int attempts;

    /** Set when this payment, the account's first, came with a month of Premium: the day that month ends. */
    Instant premiumGiftUntil;

    @CreatedDate
    Instant createdAt;

    Instant paidAt;
    Instant resolvedAt;

    public EditionPurchase(User user, Book book, Language language) {
        this.user = user;
        this.book = book;
        this.language = language;
        this.status = EditionPurchaseStatus.PENDING;
    }
}
