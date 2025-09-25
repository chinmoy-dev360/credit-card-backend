package com.example.creditcard;

import com.example.creditcard.dto.CreditCardRequest;
import com.example.creditcard.dto.TransactionRequest;
import com.example.creditcard.exception.LimitExceededException;
import com.example.creditcard.model.Transaction;
import com.example.creditcard.service.CreditCardService;
import com.example.creditcard.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TransactionServiceTest {

    @Autowired
    private CreditCardService creditCardService;

    @Autowired
    private TransactionService transactionService;

    private Long cardId;

    @BeforeEach
    void setup() {
        CreditCardRequest req = new CreditCardRequest();
        req.setCardHolderName("Txn User");
        req.setCardNumber("9999888877776666");
        req.setExpiryDate("11/28");
        req.setCvv("456");
        req.setTotalLimit(3000.0);

        cardId = creditCardService.addCard(req).getId();
    }

    @Test
    void testMakeTransactionSuccess() {
        TransactionRequest tr = new TransactionRequest();
        tr.setCardId(cardId);
        tr.setAmount(1000.0);
        tr.setMerchantName("Merchant");

        Transaction tx = transactionService.makeTransaction(tr);
        assertNotNull(tx.getId());
        assertEquals(1000.0, tx.getAmount());
    }

    @Test
    void testMakeTransactionExceed() {
        TransactionRequest tr = new TransactionRequest();
        tr.setCardId(cardId);
        tr.setAmount(5000.0);
        tr.setMerchantName("Merchant");

        assertThrows(LimitExceededException.class, () -> transactionService.makeTransaction(tr));
    }
}
