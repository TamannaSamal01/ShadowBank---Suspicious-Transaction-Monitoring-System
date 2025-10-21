package com.shadowbank.controller;

import com.shadowbank.model.Customer;
import com.shadowbank.model.Transaction;
import com.shadowbank.service.CustomerService;
import com.shadowbank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private CustomerService customerService;

    // Show transactions
    @GetMapping
    public String showTransactions(Model model) {
        List<Transaction> transactions = transactionService.getAllTransactions();
        List<Customer> customers = customerService.getAllCustomers();

        model.addAttribute("transactions", transactions);
        model.addAttribute("customers", customers);
        return "transactions";
    }

    // Add transaction
    @PostMapping("/add")
    public String addTransaction(@RequestParam("customerId") Long customerId,
                                 @RequestParam("amount") Double amount,
                                 @RequestParam("type") String type) {
        transactionService.createTransaction(customerId, amount, type);
        return "redirect:/transactions";
    }
}
