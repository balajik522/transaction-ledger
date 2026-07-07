package com.balaji.transactionledger.service;

import com.balaji.transactionledger.dto.TransactionRequest;
import com.balaji.transactionledger.dto.TransactionResponse;
import com.balaji.transactionledger.model.TransactionStatus;

import java.util.List;

public interface TransactionService {

    TransactionResponse createTransaction(TransactionRequest request);

    TransactionResponse getTransactionById(Long id);

    List<TransactionResponse> getAllTransactions();

    List<TransactionResponse> getFlaggedTransactions();

    TransactionResponse updateStatus(Long id, TransactionStatus status);
}
