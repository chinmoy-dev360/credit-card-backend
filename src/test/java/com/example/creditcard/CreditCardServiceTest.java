package com.example.creditcard;

import com.example.creditcard.dto.CreditCardRequest;
import com.example.creditcard.model.CreditCard;
import com.example.creditcard.service.CreditCardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

@SpringBootTest
public class CreditCardServiceTest {

    @Autowired
    private CreditCardService creditCardService;

    @Test
    void testAddAndGetLimit() {
        CreditCardRequest req = new CreditCardRequest();
        req.setCardHolderName("Test User");
        req.setCardNumber("1111222233334444");
        req.setExpiryDate("12/29");
        req.setCvv("123");
        req.setTotalLimit(5000.0);

        CreditCard card = creditCardService.addCard(req);
        assertNotNull(card.getId());

        Map<String, Double> limit = creditCardService.getCardLimit(card.getId());
        assertEquals(5000.0, limit.get("totalLimit"));
        assertEquals(0.0, limit.get("usedLimit"));
    }
}
