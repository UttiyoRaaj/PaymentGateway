package com.example.payment.service;

import com.example.payment.model.OutboxEvent;
import com.example.payment.repository.OutboxRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Slf4j
public class OutboxPublisher {

    private final OutboxRepository outboxRepo;

    public OutboxPublisher(OutboxRepository outboxRepo) {
        this.outboxRepo = outboxRepo;
    }

    @Scheduled(fixedDelayString = "${app.outbox.publish-interval-ms:5000}")
    @Transactional
    public void publishPending() {
        List<OutboxEvent> pending = outboxRepo.findByPublishedFalse();
        for (OutboxEvent e : pending) {
            // In prod, publish to RabbitMQ/Kafka. Here we simulate by logging.
            log.info("Publishing outbox event id={} type={} payload={}", e.getId(), e.getType(), e.getPayload());
            e.setPublished(true);
            outboxRepo.save(e);
        }
    }
}
