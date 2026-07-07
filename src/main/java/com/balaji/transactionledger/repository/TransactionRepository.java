package com.balaji.transactionledger.repository;

import com.balaji.transactionledger.model.Transaction;
import com.balaji.transactionledger.model.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByStatus(TransactionStatus status);

    List<Transaction> findByAccountId(String accountId);
}
