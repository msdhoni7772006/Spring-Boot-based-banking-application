package com.banking.account_service.models;



import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "account")
public class Account {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Customer name is required")
    private String name;
    
    @NotBlank(message = "Account number is required")
    @Column(name = "account_no", unique = true)
    private String accountNo;
    
    @NotNull(message = "Account type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "account_type")
    private AccountType accountType;
    
    @NotNull(message = "Balance is required")
    @DecimalMin(value = "0.0", message = "Balance cannot be negative")
    @Column(precision = 15, scale = 2)
    private BigDecimal balance;

    // ✅ New fields
    @NotBlank(message = "Phone number is required")
    @Column(name = "phone_number", unique = true)
    private String phoneNumber;

    @NotBlank(message = "Aadhaar card is required")
    @Column(name = "aadhaar_card", unique = true)
    private String aadhaarCard;

    @NotBlank(message = "Nationality is required")
    private String nationality;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public enum AccountType {
        SAVINGS, CURRENT
    }
    
    // Constructors
    public Account() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Account(String name, String accountNo, AccountType accountType, BigDecimal balance,
                   String phoneNumber, String aadhaarCard, String nationality) {
        this();
        this.name = name;
        this.accountNo = accountNo;
        this.accountType = accountType;
        this.balance = balance;
        this.phoneNumber = phoneNumber;
        this.aadhaarCard = aadhaarCard;
        this.nationality = nationality;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAccountNo() { return accountNo; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
    
    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
    
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { 
        this.balance = balance; 
        this.updatedAt = LocalDateTime.now();
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAadhaarCard() { return aadhaarCard; }
    public void setAadhaarCard(String aadhaarCard) { this.aadhaarCard = aadhaarCard; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", accountType=" + accountType +
                ", balance=" + balance +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", aadhaarCard='" + aadhaarCard + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}

