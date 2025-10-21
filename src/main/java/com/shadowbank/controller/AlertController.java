package com.shadowbank.controller;

import com.shadowbank.model.Transaction;
import com.shadowbank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AlertController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/alerts")
    public String showAlerts(Model model) {
        List<Transaction> alerts = transactionService.getSuspiciousTransactions();
        model.addAttribute("alerts", alerts);
        return "alerts";
    }
}
