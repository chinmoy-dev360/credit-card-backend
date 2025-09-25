package com.example.creditcard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class TransactionIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setup() throws Exception {
        mockMvc.perform(post("/api/v1/cards")
                        .with(httpBasic("admin","admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardHolderName":"TxnInt","cardNumber":"3333444455556666","expiryDate":"11/28","cvv":"456","totalLimit":5000}"))
                .andExpect(status().isCreated());
    }

    @Test
    void testTxnSuccess() throws Exception {
        mockMvc.perform(post("/api/v1/transactions")
                        .with(httpBasic("admin","admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardId":1,"amount":2000,"merchantName":"Amazon"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.amount").value(2000.0));
    }

    @Test
    void testTxnExceed() throws Exception {
        mockMvc.perform(post("/api/v1/transactions")
                        .with(httpBasic("admin","admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardId":1,"amount":6000,"merchantName":"Amazon"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("LIMIT_EXCEEDED"));
    }
}
