package com.omkar.ledger.service;

import com.omkar.ledger.entity.Account;
import com.omkar.ledger.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String accountOwnerName) {
        Account account = new Account(accountOwnerName);
        return accountRepository.save(account);
    }
}
