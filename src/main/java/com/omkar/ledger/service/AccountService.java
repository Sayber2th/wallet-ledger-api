package com.omkar.ledger.service;

import com.omkar.ledger.entity.Account;
import com.omkar.ledger.entity.EntryType;
import com.omkar.ledger.entity.LedgerEntry;
import com.omkar.ledger.repository.AccountRepository;
import com.omkar.ledger.repository.LedgerEntryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final LedgerEntryRepository ledgerEntryRepository;

    public AccountService(AccountRepository accountRepository,
                          LedgerEntryRepository ledgerEntryRepository) {
        this.accountRepository = accountRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
    }

    public Account createAccount(String accountOwnerName) {
        Account account = new Account(accountOwnerName);
        return accountRepository.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account with id " + id + " not found"));
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public long getBalance(Long id) {
        getAccount(id);
        long accountBalance = 0;
        List<LedgerEntry> ledgerEntries = ledgerEntryRepository.findByAccountId(id);

        for (LedgerEntry entry : ledgerEntries)
        {
            EntryType entryType = entry.getEntryType();
            long entryAmount = entry.getAmountPaise();

            if(entryType == EntryType.DEBIT)
            {
                accountBalance -= entryAmount;
            }
            else if (entryType == EntryType.CREDIT)
            {
                accountBalance += entryAmount;
            }
        }

        return accountBalance;
    }
}
