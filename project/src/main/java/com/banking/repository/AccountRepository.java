package com.banking.repository;

import com.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    
    Optional<Account> findByAccountNo(String accountNo);
    
    List<Account> findByNameContainingIgnoreCase(String name);
    
    List<Account> findByAccountType(Account.AccountType accountType);
    
    List<Account> findByOrderByBalanceDesc();
    
    List<Account> findByOrderByAccountNoAsc();
    
    List<Account> findByBalanceLessThan(BigDecimal balance);
    
    @Query("SELECT SUM(a.balance) FROM Account a")
    BigDecimal getTotalBalance();
    
    @Query("SELECT COUNT(a) FROM Account a")
    Long getTotalAccountCount();
    
    @Query("SELECT a FROM Account a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(a.accountNo) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Account> searchAccounts(@Param("searchTerm") String searchTerm);
    
    boolean existsByAccountNo(String accountNo);
}