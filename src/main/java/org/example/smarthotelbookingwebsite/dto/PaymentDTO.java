package org.example.smarthotelbookingwebsite.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDTO {

    private Long id;
    private Long bookingId;
    private double amount;
    private String method; // CREDIT_CARD, PAYPAL, BANK_TRANSFER
    private LocalDateTime paymentDate;
    private String MerchantId;
    private String Currency;
    private String ReturnUrl;
    private String CancelUrl;
    private String NotifyUrl;
    private String hash;


}
