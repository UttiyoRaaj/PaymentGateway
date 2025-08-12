package com.example.payment.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "transactions", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"merchant_id", "idempotency_key"})
})
public class TransactionEntity {
    @Id
    private String id;

    @Column(name = "merchant_id", nullable = false)
    private String merchantId;

    @Column(name = "amount_cents", nullable = false)
    private long amountCents;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private String channel;

    @Column(nullable = false)
    private String status;

    @Column(name = "idempotency_key")
    private String idempotencyKey;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    public TransactionEntity() {}

    public static TransactionEntity of(String merchantId, long amountCents, String currency, String channel, String idempotencyKey) {
        TransactionEntity t = new TransactionEntity();
        t.id = UUID.randomUUID().toString();
        t.merchantId = merchantId;
        t.amountCents = amountCents;
        t.currency = currency;
        t.channel = channel;
        t.status = "PENDING";
        t.idempotencyKey = idempotencyKey;
        t.createdAt = OffsetDateTime.now();
        t.updatedAt = OffsetDateTime.now();
        return t;
    }

    public void setStatus(String status) { this.status = status; }

    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
