package com.balaji.transactionledger.controller;

import com.balaji.transactionledger.dto.TransactionResponse;
import com.balaji.transactionledger.model.TransactionStatus;
import com.balaji.transactionledger.model.TransactionType;
import com.balaji.transactionledger.service.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TransactionService transactionService;

    @Test
    void createTransaction_validRequest_returns201() throws Exception {
        String requestJson = """
                {
                  "accountId": "ACC-100",
                  "amount": 250.00,
                  "currency": "USD",
                  "type": "DEBIT",
                  "description": "Test payment"
                }
                """;

        when(transactionService.createTransaction(any())).thenReturn(sampleResponse());

        mockMvc.perform(post("/api/transactions")
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountId").value("ACC-100"));
    }

    @Test
    void createTransaction_missingAccountId_returns400() throws Exception {
        String requestJson = """
                {
                  "amount": 250.00,
                  "currency": "USD",
                  "type": "DEBIT"
                }
                """;

        mockMvc.perform(post("/api/transactions")
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getFlaggedTransactions_returnsList() throws Exception {
        when(transactionService.getFlaggedTransactions())
                .thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/transactions/flagged"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].accountId").value("ACC-100"));
    }

    private TransactionResponse sampleResponse() {
        return TransactionResponse.fromEntity(buildEntity());
    }

    private com.balaji.transactionledger.model.Transaction buildEntity() {
        com.balaji.transactionledger.model.Transaction t = new com.balaji.transactionledger.model.Transaction();
        t.setId(1L);
        t.setAccountId("ACC-100");
        t.setAmount(new BigDecimal("250.00"));
        t.setCurrency("USD");
        t.setType(TransactionType.DEBIT);
        t.setStatus(TransactionStatus.APPROVED);
        t.setDescription("Test payment");
        return t;
    }
}
