// TransactionService.java
package com.shadowbank.service;

import com.shadowbank.model.Transaction;
import java.util.List;

public interface TransactionService {
    List<Transaction> getAllTransactions();

    void createTransaction(Long customerId, Double amount, String type);

    // 🆕 New method for suspicious transactions
    List<Transaction> getSuspiciousTransactions();
}
