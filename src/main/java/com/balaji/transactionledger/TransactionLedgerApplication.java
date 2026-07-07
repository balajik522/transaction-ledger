package com.balaji.transactionledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Transaction Compliance Ledger microservice.
 *
 * This service exposes REST endpoints to record financial transactions,
 * persists them via Spring Data JPA, and automatically flags
 * transactions that exceed a configurable compliance threshold so they
 * can be reviewed - a simplified stand-in for real-world surveillance
 * / compliance flagging workflows.
 */
@SpringBootApplication
public class TransactionLedgerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransactionLedgerApplication.class, args);
    }
}
