package com.example.creditcard.service;

import com.example.creditcard.dto.TransactionRequest;
import com.example.creditcard.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    Transaction makeTransaction(TransactionRequest request);
    Page<Transaction> getTransactionsByCard(Long cardId, Pageable pageable);
}
