package com.banking.service;

import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    
    @Autowired
    private AccountRepository accountRepository;
    
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    
    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }
    
    public Optional<Account> getAccountByAccountNo(String accountNo) {
        return accountRepository.findByAccountNo(accountNo);
    }
    
    public Account createAccount(Account account) {
        if (accountRepository.existsByAccountNo(account.getAccountNo())) {
            throw new RuntimeException("Account number already exists: " + account.getAccountNo());
        }
        return accountRepository.save(account);
    }
    
    public Account updateAccount(Account account) {
        if (!accountRepository.existsById(account.getId())) {
            throw new RuntimeException("Account not found with ID: " + account.getId());
        }
        return accountRepository.save(account);
    }
    
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account not found with ID: " + id);
        }
        accountRepository.deleteById(id);
    }
    
    public Account deposit(String accountNo, BigDecimal amount) {
        Account account = accountRepository.findByAccountNo(accountNo)
            .orElseThrow(() -> new RuntimeException("Account not found: " + accountNo));
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deposit amount must be positive");
        }
        
        account.setBalance(account.getBalance().add(amount));
        return accountRepository.save(account);
    }
    
    public Account withdraw(String accountNo, BigDecimal amount) {
        Account account = accountRepository.findByAccountNo(accountNo)
            .orElseThrow(() -> new RuntimeException("Account not found: " + accountNo));
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Withdrawal amount must be positive");
        }
        
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance. Available: " + account.getBalance());
        }
        
        account.setBalance(account.getBalance().subtract(amount));
        return accountRepository.save(account);
    }
    
    public List<Account> searchAccountsByName(String name) {
        return accountRepository.findByNameContainingIgnoreCase(name);
    }
    
    public List<Account> searchAccountsByType(Account.AccountType accountType) {
        return accountRepository.findByAccountType(accountType);
    }
    
    public List<Account> searchAccounts(String searchTerm) {
        return accountRepository.searchAccounts(searchTerm);
    }
    
    public List<Account> sortAccountsByBalance() {
        return accountRepository.findByOrderByBalanceDesc();
    }
    
    public List<Account> sortAccountsByAccountNo() {
        return accountRepository.findByOrderByAccountNoAsc();
    }
    
    public List<Account> getLowBalanceAccounts(BigDecimal threshold) {
        return accountRepository.findByBalanceLessThan(threshold);
    }
    
    public BigDecimal getTotalBalance() {
        BigDecimal total = accountRepository.getTotalBalance();
        return total != null ? total : BigDecimal.ZERO;
    }
    
    public Long getTotalAccountCount() {
        return accountRepository.getTotalAccountCount();
    }
}