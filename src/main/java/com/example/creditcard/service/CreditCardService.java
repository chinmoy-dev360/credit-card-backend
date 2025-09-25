package com.example.creditcard.service;

import com.example.creditcard.dto.CreditCardRequest;
import com.example.creditcard.model.CreditCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface CreditCardService {
    CreditCard addCard(CreditCardRequest request);
    CreditCard getCard(Long id);
    Page<CreditCard> listCards(Pageable pageable);
    void deleteCard(Long id);
    Map<String, Double> getCardLimit(Long id);
}
