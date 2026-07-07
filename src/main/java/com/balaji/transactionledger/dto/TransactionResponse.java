package com.balaji.transactionledger.dto;

import com.balaji.transactionledger.model.Transaction;
import com.balaji.transactionledger.model.TransactionStatus;
import com.balaji.transactionledger.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponse {

    private Long id;
    private String accountId;
    private BigDecimal amount;
    private String currency;
    private TransactionType type;
    private TransactionStatus status;
    private String description;
    private LocalDateTime createdAt;

    public static TransactionResponse fromEntity(Transaction t) {
        TransactionResponse r = new TransactionResponse();
        r.id = t.getId();
        r.accountId = t.getAccountId();
        r.amount = t.getAmount();
        r.currency = t.getCurrency();
        r.type = t.getType();
        r.status = t.getStatus();
        r.description = t.getDescription();
        r.createdAt = t.getCreatedAt();
        return r;
    }

    public Long getId() {
        return id;
    }

    public String getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
