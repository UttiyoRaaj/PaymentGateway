package com.example.payment.service;

import com.example.payment.dto.CreatePaymentRequest;
import com.example.payment.dto.PaymentResponse;
import com.example.payment.model.OutboxEvent;
import com.example.payment.model.TransactionEntity;
import com.example.payment.repository.OutboxRepository;
import com.example.payment.repository.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class PaymentService {

    private final TransactionRepository txRepo;
    private final OutboxRepository outboxRepo;

    public PaymentService(TransactionRepository txRepo, OutboxRepository outboxRepo) {
        this.txRepo = txRepo;
        this.outboxRepo = outboxRepo;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public PaymentResponse createPayment(CreatePaymentRequest req, String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key header is required");
        }

        return txRepo.findByMerchantIdAndIdempotencyKey(req.getMerchantId(), idempotencyKey)
                .map(e -> {
                    log.info("Idempotent hit: returning existing payment {}", e.getId());
                    return new PaymentResponse(e.getId(), e.getStatus(), e.getAmountCents());
                })
                .orElseGet(() -> {
                    TransactionEntity tx = TransactionEntity.of(
                            req.getMerchantId(),
                            req.getAmountCents(),
                            req.getCurrency(),
                            req.getChannel(),
                            idempotencyKey
                    );
                    txRepo.save(tx);

                    OutboxEvent ev = OutboxEvent.of(
                            tx.getId(),
                            "PAYMENT_CREATED",
                            String.format("{\"id\":\"%s\",\"amount\":%d}", tx.getId(), tx.getAmountCents())
                    );
                    outboxRepo.save(ev);

                    log.info("Payment created: {}", tx.getId());
                    return new PaymentResponse(tx.getId(), tx.getStatus(), tx.getAmountCents());
                });
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPayment(String id) {
        TransactionEntity tx = txRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        return new PaymentResponse(tx.getId(), tx.getStatus(), tx.getAmountCents());
    }
}
