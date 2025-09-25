package com.example.creditcard.repository;

import com.example.creditcard.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Page<Transaction> findByCreditCardId(Long cardId, Pageable pageable);
}
