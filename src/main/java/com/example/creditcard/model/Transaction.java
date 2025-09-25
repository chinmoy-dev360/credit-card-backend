package com.example.creditcard.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.CreatedBy;
import java.time.LocalDateTime;

@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String merchantName;

    @ManyToOne
    @JoinColumn(name = "card_id")
    private CreditCard creditCard;

    @CreatedDate
    private LocalDateTime createdAt;

    @CreatedBy
    private String createdBy;
}
