package com.example.creditcard;

import com.example.creditcard.controller.TransactionController;
import com.example.creditcard.model.Transaction;
import com.example.creditcard.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
public class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService transactionService;

    @Test
    void testMakeTransaction() throws Exception {
        Transaction tx = new Transaction();
        tx.setId(1L);
        tx.setAmount(1500.0);
        tx.setMerchantName("Amazon");

        when(transactionService.makeTransaction(any())).thenReturn(tx);

        mockMvc.perform(post("/api/v1/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardId":1,"amount":1500,"merchantName":"Amazon"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.amount").value(1500.0));
    }
}
