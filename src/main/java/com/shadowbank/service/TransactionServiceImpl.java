package com.shadowbank.service;

import com.shadowbank.model.Customer;
import com.shadowbank.model.Transaction;
import com.shadowbank.repository.CustomerRepository;
import com.shadowbank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public void createTransaction(Long customerId, Double amount, String type) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer ID"));

        Transaction tx = new Transaction();
        tx.setCustomer(customer);
        tx.setAmount(amount);
        tx.setType(type);
        tx.setTimestamp(LocalDateTime.now());

        // 🔎 Risk scoring logic
        double risk = Math.random() * 100;
        if (amount > 10000) risk += 10;
        tx.setRiskScore(risk);

        // 💰 Balance updates based on type
        if ("Deposit".equalsIgnoreCase(type)) {
            customer.setBalance(customer.getBalance() + amount);
        } else if ("Withdraw".equalsIgnoreCase(type)) {
            customer.setBalance(customer.getBalance() - amount);
        }

        customerRepository.save(customer);
        transactionRepository.save(tx);
    }
    @Override
    public List<Transaction> getSuspiciousTransactions() {
        List<Transaction> allTx = transactionRepository.findAll();

        return allTx.stream()
                .filter(tx -> tx.getAmount() > 10000 || tx.getRiskScore() > 70)
                .peek(tx -> {
                    StringBuilder reason = new StringBuilder();
                    if (tx.getAmount() > 10000) {
                        reason.append("High Amount (> 10,000) ");
                    }
                    if (tx.getRiskScore() > 70) {
                        reason.append("High Risk Score (> 70)");
                    }
                    tx.setAlertReason(reason.toString().trim());
                })
                .toList();
    }


}
