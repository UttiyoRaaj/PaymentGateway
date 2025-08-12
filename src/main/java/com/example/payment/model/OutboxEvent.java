package com.example.payment.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "outbox")
public class OutboxEvent {
    @Id
    private String id;
    private String aggregateId;
    private String type;
    @Column(length = 2000)
    private String payload;
    private boolean published = false;
    private OffsetDateTime createdAt;

    public OutboxEvent() {}
    public static OutboxEvent of(String aggregateId, String type, String payload) {
        OutboxEvent e = new OutboxEvent();
        e.id = UUID.randomUUID().toString();
        e.aggregateId = aggregateId;
        e.type = type;
        e.payload = payload;
        e.createdAt = OffsetDateTime.now();
        return e;
    }

    public void setPublished(boolean published) { this.published = published; }
}
