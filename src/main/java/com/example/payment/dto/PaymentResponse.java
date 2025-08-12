package com.example.payment.dto;

import lombok.Getter;

@Getter
public class PaymentResponse {
    private String id;
    private String status;
    private long amountCents;

    public PaymentResponse() {}
    public PaymentResponse(String id, String status, long amountCents) {
        this.id = id; this.status = status; this.amountCents = amountCents;
    }

    public void setId(String id) { this.id = id; }

    public void setStatus(String status) { this.status = status; }

    public void setAmountCents(long amountCents) { this.amountCents = amountCents; }
}
