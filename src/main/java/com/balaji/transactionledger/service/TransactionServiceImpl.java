package com.balaji.transactionledger.service;

import com.balaji.transactionledger.dto.TransactionRequest;
import com.balaji.transactionledger.dto.TransactionResponse;
import com.balaji.transactionledger.exception.ResourceNotFoundException;
import com.balaji.transactionledger.model.Transaction;
import com.balaji.transactionledger.model.TransactionStatus;
import com.balaji.transactionledger.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;

    /**
     * Any transaction at or above this amount is automatically flagged
     * for compliance review instead of being auto-approved. Configurable
     * via application.properties (compliance.flag-threshold).
     */
    @Value("${compliance.flag-threshold:10000}")
    private BigDecimal flagThreshold;

    public TransactionServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {
        Transaction transaction = new Transaction();
        transaction.setAccountId(request.getAccountId());
        transaction.setAmount(request.getAmount());
        transaction.setCurrency(request.getCurrency());
        transaction.setType(request.getType());
        transaction.setDescription(request.getDescription());

        // Simple compliance rule: large transactions are flagged for
        // manual review rather than auto-approved.
        if (request.getAmount().compareTo(flagThreshold) >= 0) {
            transaction.setStatus(TransactionStatus.FLAGGED);
        } else {
            transaction.setStatus(TransactionStatus.APPROVED);
        }

        Transaction saved = repository.save(transaction);
        return TransactionResponse.fromEntity(saved);
    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));
        return TransactionResponse.fromEntity(transaction);
    }

    @Override
    public List<TransactionResponse> getAllTransactions() {
        return repository.findAll().stream()
                .map(TransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionResponse> getFlaggedTransactions() {
        return repository.findByStatus(TransactionStatus.FLAGGED).stream()
                .map(TransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionResponse updateStatus(Long id, TransactionStatus status) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));
        transaction.setStatus(status);
        Transaction saved = repository.save(transaction);
        return TransactionResponse.fromEntity(saved);
    }
}
