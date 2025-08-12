package com.example.payment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;

@Getter
public class CreatePaymentRequest {
    @NotBlank
    private String merchantId;
    @Min(1)
    private long amountCents;
    @NotBlank
    private String currency;
    @NotBlank
    @Pattern(regexp = "^(UPI|CARD|NETBANK)$", message = "channel must be UPI, CARD or NETBANK")
    private String channel; // UPI, CARD, NETBANK

    public CreatePaymentRequest() {}

    public void setMerchantId(String merchantId) { this.merchantId = merchantId; }

    public void setAmountCents(long amountCents) { this.amountCents = amountCents; }

    public void setCurrency(String currency) { this.currency = currency; }

    public void setChannel(String channel) { this.channel = channel; }
}
