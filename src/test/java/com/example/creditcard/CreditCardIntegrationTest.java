package com.example.creditcard;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.http.MediaType;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class CreditCardIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddAndGet() throws Exception {
        mockMvc.perform(post("/api/v1/cards")
                        .with(httpBasic("admin","admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"cardHolderName":"Integration","cardNumber":"2222333344445555","expiryDate":"12/29","cvv":"123","totalLimit":7000}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/v1/cards")
                        .with(httpBasic("admin","admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].cardHolderName").value("Integration"));
    }
}
