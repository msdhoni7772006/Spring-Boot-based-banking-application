package com.banking.controller;

import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class WebController {

    @Autowired
    private AccountRepository accountRepository;

    // Login pages
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboardPage(Model model) {
        model.addAttribute("adminRole", "ADMIN"); // fake role for now
        return "dashboard";
    }

    // Accounts Summary Page
    @GetMapping("/accounts-summary")
    public String accountsSummaryPage(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String by,
            @RequestParam(required = false) Long accountId,
            Model model) {

        if ("search".equalsIgnoreCase(action) && keyword != null && !keyword.isEmpty()) {
            List<Account> results = accountRepository.findAll().stream()
                    .filter(a -> a.getName().toLowerCase().contains(keyword.toLowerCase())
                            || a.getAccountType().name().equalsIgnoreCase(keyword))
                    .collect(Collectors.toList());
            model.addAttribute("results", results);
            model.addAttribute("keyword", keyword);
            model.addAttribute("mode", "search");

        } else if ("sort".equalsIgnoreCase(action) && by != null) {
            List<Account> results = accountRepository.findAll();
            if ("balance".equalsIgnoreCase(by)) {
                results.sort(Comparator.comparing(Account::getBalance));
            } else if ("number".equalsIgnoreCase(by)) {
                results.sort(Comparator.comparing(Account::getAccountNo));
            }
            model.addAttribute("results", results);
            model.addAttribute("by", by);
            model.addAttribute("mode", "sort");

        } else if ("update".equalsIgnoreCase(action) && accountId != null) {
            Account account = accountRepository.findById(accountId)
                    .orElseThrow(() -> new RuntimeException("Account not found"));
            model.addAttribute("account", account);
            model.addAttribute("mode", "update");

        } else {
            List<Account> allAccounts = accountRepository.findAll();
            model.addAttribute("accounts", allAccounts);
            model.addAttribute("mode", "manage");
        }

        return "accounts-summary";
    }

    // Update Account
    @PostMapping("/accounts-summary")
    public String updateAccount(@RequestParam Long accountId,
                                @RequestParam String name,
                                @RequestParam String accountNo,
                                @RequestParam String accountType,
                                @RequestParam Double balance,
                                @RequestParam String phoneNumber,
                                @RequestParam String aadhaarCard,
                                @RequestParam String nationality) {

        Account acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setName(name);
        acc.setAccountNo(accountNo);
        acc.setAccountType(Account.AccountType.valueOf(accountType.toUpperCase()));
        acc.setBalance(BigDecimal.valueOf(balance));
        acc.setPhoneNumber(phoneNumber);
        acc.setAadhaarCard(aadhaarCard);
        acc.setNationality(nationality);

        accountRepository.save(acc);
        return "redirect:/accounts-summary";
    }

    // Create Account
    @PostMapping("/accounts-summary/create")
    public String createAccount(@RequestParam String name,
                                @RequestParam String accountNo,
                                @RequestParam String accountType,
                                @RequestParam Double balance,
                                @RequestParam String phoneNumber,
                                @RequestParam String aadhaarCard,
                                @RequestParam String nationality) {

        Account acc = new Account();
        acc.setName(name);
        acc.setAccountNo(accountNo);
        acc.setAccountType(Account.AccountType.valueOf(accountType.toUpperCase()));
        acc.setBalance(BigDecimal.valueOf(balance));
        acc.setPhoneNumber(phoneNumber);
        acc.setAadhaarCard(aadhaarCard);
        acc.setNationality(nationality);

        accountRepository.save(acc);

        return "redirect:/accounts-summary";
    }

    // Delete Account
    @PostMapping("/accounts-summary/delete")
    public String deleteAccount(@RequestParam Long accountId) {
        accountRepository.deleteById(accountId);
        return "redirect:/accounts-summary";
    }

    // Deposit into Account
    @PostMapping("/accounts-summary/deposit")
    public String deposit(@RequestParam Long accountId,
                          @RequestParam Double amount) {

        Account acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        acc.setBalance(acc.getBalance().add(BigDecimal.valueOf(amount)));
        accountRepository.save(acc);
        return "redirect:/accounts-summary";
    }

    // Withdraw from Account
    @PostMapping("/accounts-summary/withdraw")
    public String withdraw(@RequestParam Long accountId,
                           @RequestParam Double amount) {

        Account acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance().compareTo(BigDecimal.valueOf(amount)) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance().subtract(BigDecimal.valueOf(amount)));
        accountRepository.save(acc);
        return "redirect:/accounts-summary";
    }
}
