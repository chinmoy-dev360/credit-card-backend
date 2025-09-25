package com.example.creditcard.service.impl;

import com.example.creditcard.dto.CreditCardRequest;
import com.example.creditcard.model.CreditCard;
import com.example.creditcard.repository.CreditCardRepository;
import com.example.creditcard.service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CreditCardServiceImpl implements CreditCardService {

    private final CreditCardRepository creditCardRepository;

    @Override
    public CreditCard addCard(CreditCardRequest request) {
        CreditCard card = new CreditCard();
        card.setCardHolderName(request.getCardHolderName());
        card.setCardNumber(request.getCardNumber());
        card.setExpiryDate(request.getExpiryDate());
        card.setCvv(request.getCvv());
        card.setTotalLimit(request.getTotalLimit());
        card.setUsedLimit(0.0);
        return creditCardRepository.save(card);
    }

    @Override
    public CreditCard getCard(Long id) {
        return creditCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found with id " + id));
    }

    @Override
    public Page<CreditCard> listCards(Pageable pageable) {
        return creditCardRepository.findAll(pageable);
    }

    @Override
    public void deleteCard(Long id) {
        if (!creditCardRepository.existsById(id)) {
            throw new RuntimeException("Card not found with id " + id);
        }
        creditCardRepository.deleteById(id);
    }

    @Override
    public Map<String, Double> getCardLimit(Long id) {
        CreditCard card = getCard(id);
        Double availableLimit = card.getTotalLimit() - card.getUsedLimit();

        Map<String, Double> limitInfo = new HashMap<>();
        limitInfo.put("totalLimit", card.getTotalLimit());
        limitInfo.put("usedLimit", card.getUsedLimit());
        limitInfo.put("availableLimit", availableLimit);
        return limitInfo;
    }
}
