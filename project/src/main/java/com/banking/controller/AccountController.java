package com.banking.controller;

import com.banking.entity.Account;
import com.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // Get all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    // Get account by ID
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
    }

    // Create new account
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    // Update account
    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account account) {
        account.setId(id);
        return accountService.updateAccount(account);
    }

    // Delete account
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return "Account deleted successfully with ID: " + id;
    }

    // Deposit money
    @PostMapping("/{accountNo}/deposit")
    public Account deposit(@PathVariable String accountNo, @RequestParam BigDecimal amount) {
        return accountService.deposit(accountNo, amount);
    }

    // Withdraw money
    @PostMapping("/{accountNo}/withdraw")
    public Account withdraw(@PathVariable String accountNo, @RequestParam BigDecimal amount) {
        return accountService.withdraw(accountNo, amount);
    }

    // Search by name
    @GetMapping("/search")
    public List<Account> searchByName(@RequestParam String name) {
        return accountService.searchAccountsByName(name);
    }

    // Sort accounts
    @GetMapping("/sort")
    public List<Account> sort(@RequestParam String by) {
        if ("balance".equalsIgnoreCase(by)) {
            return accountService.sortAccountsByBalance();
        } else {
            return accountService.sortAccountsByAccountNo();
        }
    }
}
