package com.example.creditcard.model;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.annotation.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardHolderName;

    @Column(unique = true, length = 16)
    private String cardNumber;

    private String expiryDate;
    private String cvv;
    private Double totalLimit;
    private Double usedLimit = 0.0;

    @CreatedDate
    private LocalDateTime createdAt;

    @CreatedBy
    private String createdBy;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @LastModifiedBy
    private String updatedBy;

    @OneToMany(mappedBy = "creditCard", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();
}
