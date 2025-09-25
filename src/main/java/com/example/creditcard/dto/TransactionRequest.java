package com.example.creditcard.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionRequest {
    @NotNull
    private Long cardId;

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String merchantName;
}
