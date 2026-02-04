package com.banking.controller;

import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ReportController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/reports")
    public String showReports(Model model) {
        // Fetch all accounts
        List<Account> allAccounts = accountRepository.findAll();

        // Filter accounts with balance < 1000
        List<Account> lowBalanceAccounts = allAccounts.stream()
                .filter(acc -> acc.getBalance().compareTo(BigDecimal.valueOf(1000)) < 0)
                .collect(Collectors.toList());

        // Calculate total accounts
        long totalAccounts = allAccounts.size();

        // Calculate total balance
        BigDecimal totalBalance = allAccounts.stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Pass values to Thymeleaf
        model.addAttribute("allAccounts", allAccounts);
        model.addAttribute("lowBalanceAccounts", lowBalanceAccounts);
        model.addAttribute("totalAccounts", totalAccounts);
        model.addAttribute("totalBalance", totalBalance);

        return "reports"; // renders reports.html
    }
}

    