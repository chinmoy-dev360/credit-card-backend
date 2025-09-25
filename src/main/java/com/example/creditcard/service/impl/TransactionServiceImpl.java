package com.example.creditcard.service.impl;

import com.example.creditcard.dto.TransactionRequest;
import com.example.creditcard.exception.LimitExceededException;
import com.example.creditcard.model.CreditCard;
import com.example.creditcard.model.Transaction;
import com.example.creditcard.repository.CreditCardRepository;
import com.example.creditcard.repository.TransactionRepository;
import com.example.creditcard.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final CreditCardRepository creditCardRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public Transaction makeTransaction(TransactionRequest request) {
        CreditCard card = creditCardRepository.findById(request.getCardId())
                .orElseThrow(() -> new RuntimeException("Card not found with id " + request.getCardId()));

        double availableLimit = card.getTotalLimit() - card.getUsedLimit();

        if (request.getAmount() > availableLimit) {
            throw new LimitExceededException("Transaction amount exceeds available limit.");
        }

        card.setUsedLimit(card.getUsedLimit() + request.getAmount());
        creditCardRepository.save(card);

        Transaction transaction = new Transaction();
        transaction.setCreditCard(card);
        transaction.setAmount(request.getAmount());
        transaction.setMerchantName(request.getMerchantName());

        return transactionRepository.save(transaction);
    }

    @Override
    public Page<Transaction> getTransactionsByCard(Long cardId, Pageable pageable) {
        return transactionRepository.findByCreditCardId(cardId, pageable);
    }
}
