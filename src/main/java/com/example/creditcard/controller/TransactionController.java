package com.example.creditcard.controller;

import com.example.creditcard.dto.TransactionRequest;
import com.example.creditcard.model.Transaction;
import com.example.creditcard.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Transaction> makeTransaction(@Valid @RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.makeTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    @GetMapping("/card/{cardId}")
    public ResponseEntity<Page<Transaction>> getTransactionsByCard(@PathVariable Long cardId, Pageable pageable) {
        return ResponseEntity.ok(transactionService.getTransactionsByCard(cardId, pageable));
    }
}
