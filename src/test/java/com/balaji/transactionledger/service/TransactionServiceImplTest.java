package com.balaji.transactionledger.service;

import com.balaji.transactionledger.dto.TransactionRequest;
import com.balaji.transactionledger.dto.TransactionResponse;
import com.balaji.transactionledger.exception.ResourceNotFoundException;
import com.balaji.transactionledger.model.Transaction;
import com.balaji.transactionledger.model.TransactionStatus;
import com.balaji.transactionledger.model.TransactionType;
import com.balaji.transactionledger.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @BeforeEach
    void setUp() {
        // matches application.properties default of 10000
        ReflectionTestUtils.setField(transactionService, "flagThreshold", new BigDecimal("10000"));
    }

    @Test
    void createTransaction_belowThreshold_isApproved() {
        TransactionRequest request = buildRequest(new BigDecimal("500.00"));

        when(repository.save(any(Transaction.class))).thenAnswer(invocation -> {
            Transaction t = invocation.getArgument(0);
            t.setId(1L);
            return t;
        });

        TransactionResponse response = transactionService.createTransaction(request);

        assertEquals(TransactionStatus.APPROVED, response.getStatus());
        verify(repository, times(1)).save(any(Transaction.class));
    }

    @Test
    void createTransaction_atOrAboveThreshold_isFlagged() {
        TransactionRequest request = buildRequest(new BigDecimal("15000.00"));

        when(repository.save(any(Transaction.class))).thenAnswer(invocation -> {
            Transaction t = invocation.getArgument(0);
            t.setId(2L);
            return t;
        });

        TransactionResponse response = transactionService.createTransaction(request);

        assertEquals(TransactionStatus.FLAGGED, response.getStatus());
    }

    @Test
    void getTransactionById_notFound_throwsException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> transactionService.getTransactionById(99L));
    }

    @Test
    void getFlaggedTransactions_returnsOnlyFlagged() {
        Transaction flagged = new Transaction();
        flagged.setId(1L);
        flagged.setStatus(TransactionStatus.FLAGGED);
        flagged.setAmount(new BigDecimal("20000"));
        flagged.setAccountId("ACC-1");
        flagged.setCurrency("USD");
        flagged.setType(TransactionType.DEBIT);

        when(repository.findByStatus(TransactionStatus.FLAGGED))
                .thenReturn(List.of(flagged));

        List<TransactionResponse> result = transactionService.getFlaggedTransactions();

        assertEquals(1, result.size());
        assertEquals(TransactionStatus.FLAGGED, result.get(0).getStatus());
    }

    @Test
    void updateStatus_existingTransaction_updatesAndReturns() {
        Transaction existing = new Transaction();
        existing.setId(5L);
        existing.setStatus(TransactionStatus.PENDING);
        existing.setAmount(new BigDecimal("100"));
        existing.setAccountId("ACC-5");
        existing.setCurrency("USD");
        existing.setType(TransactionType.CREDIT);

        when(repository.findById(5L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Transaction.class))).thenAnswer(inv -> inv.getArgument(0));

        TransactionResponse response = transactionService.updateStatus(5L, TransactionStatus.APPROVED);

        assertEquals(TransactionStatus.APPROVED, response.getStatus());
    }

    private TransactionRequest buildRequest(BigDecimal amount) {
        TransactionRequest request = new TransactionRequest();
        request.setAccountId("ACC-123");
        request.setAmount(amount);
        request.setCurrency("USD");
        request.setType(TransactionType.DEBIT);
        request.setDescription("Test transaction");
        return request;
    }
}
