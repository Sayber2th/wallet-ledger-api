package com.omkar.ledger.controller;

import com.omkar.ledger.entity.Account;
import com.omkar.ledger.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class AccountTestController {
    private final AccountRepository accountRepository;

    public AccountTestController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping("/test/accounts/create")
    public Account createTestAccount() {
        Account account = new Account("Test User");
        return accountRepository.save(account);
    }

    @GetMapping("test/accounts")
    public List<Account> listTestAccounts() {
        return accountRepository.findAll();
    }

    @GetMapping("test/accounts/{id}")
    public Account getAccountFromId(@PathVariable Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
