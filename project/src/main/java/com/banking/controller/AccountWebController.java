package com.banking.controller;

import com.banking.entity.Account;
import com.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/accounts")
public class AccountWebController {

    @Autowired
    private AccountService accountService;

    // Show accounts.html with create + list
    @GetMapping
    public String accountsPage(Model model) {
        model.addAttribute("account", new Account()); // for create form
        model.addAttribute("accounts", accountService.getAllAccounts()); // for list
        return "accounts";
    }

    // Handle form submit (create account)
    @PostMapping("/create")
    public String createAccount(@ModelAttribute("account") Account account) {
        accountService.createAccount(account);
        return "redirect:/accounts"; // reload page with updated list
    }
}
