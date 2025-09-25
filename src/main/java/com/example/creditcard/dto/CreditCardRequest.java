package com.example.creditcard.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreditCardRequest {
    @NotBlank
    private String cardHolderName;

    @Pattern(regexp = "\\d{16}")
    private String cardNumber;

    @Pattern(regexp = "(0[1-9]|1[0-2])/\\d{2}")
    private String expiryDate;

    @Pattern(regexp = "\\d{3}")
    private String cvv;

    @NotNull
    @Positive
    private Double totalLimit;
}
