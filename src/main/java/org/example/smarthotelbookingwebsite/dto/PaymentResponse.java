package org.example.smarthotelbookingwebsite.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private String paymentUrl;
    private String status;
    private String paymentId;
    private Long bookingId;

    // Constructors, getters, and setters


}
