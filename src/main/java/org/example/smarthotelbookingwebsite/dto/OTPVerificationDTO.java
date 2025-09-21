package org.example.smarthotelbookingwebsite.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OTPVerificationDTO {
    private String email;
    private String otp;


}
