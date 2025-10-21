package com.shadowbank.controller;

import com.shadowbank.model.Customer;
import com.shadowbank.model.Transaction;
import com.shadowbank.service.CustomerService;
import com.shadowbank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private TransactionService transactionService;

    @GetMapping({"/", "/dashboard"})
    public String showDashboard(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        List<Transaction> transactions = transactionService.getAllTransactions();

        long totalCustomers = customers.size();
        long totalTransactions = transactions.size();
        double totalBalance = customers.stream().mapToDouble(Customer::getBalance).sum();
        long alertCount = transactions.stream()
                .filter(tx -> tx.getRiskScore() > 70 || tx.getAmount() > 10000)
                .count();

        // Limit recent transactions to latest 5
        List<Transaction> recent = transactions.stream()
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .limit(5)
                .toList();

        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalTransactions", totalTransactions);
        model.addAttribute("alertCount", alertCount);
        model.addAttribute("totalBalance", totalBalance);
        model.addAttribute("recentTransactions", recent);

        return "dashboard";
    }
}
