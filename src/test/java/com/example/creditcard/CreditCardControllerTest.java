package com.example.creditcard;

import com.example.creditcard.controller.CreditCardController;
import com.example.creditcard.model.CreditCard;
import com.example.creditcard.service.CreditCardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditCardController.class)
public class CreditCardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CreditCardService creditCardService;

    @Test
    void testAddCard() throws Exception {
        CreditCard card = new CreditCard();
        card.setId(1L);
        card.setCardHolderName("Test User");
        card.setCardNumber("1111222233334444");
        card.setTotalLimit(5000.0);

        when(creditCardService.addCard(any())).thenReturn(card);

        mockMvc.perform(post("/api/v1/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardHolderName":"Test User","cardNumber":"1111222233334444","expiryDate":"12/29","cvv":"123","totalLimit":5000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cardHolderName").value("Test User"));
    }
}
