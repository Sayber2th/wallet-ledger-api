package com.omkar.ledger.controller;

import com.omkar.ledger.entity.*;
import com.omkar.ledger.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransferTestController {

    private final AccountRepository accountRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final TransferRepository transferRepository;

    public TransferTestController(AccountRepository accountRepository,
                                  LedgerEntryRepository ledgerEntryRepository,
                                  TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.transferRepository = transferRepository;
    }

    @GetMapping("test/transfer")
    @Transactional
    public Transfer createTestTransfer() {
        Account from = accountRepository.findById(1L).orElseThrow();
        Account to = accountRepository.findById(2L).orElseThrow();

        Transfer transfer = transferRepository.save(new Transfer());

        ledgerEntryRepository.save(new LedgerEntry(transfer, from, EntryType.DEBIT, 10000));
        ledgerEntryRepository.save(new LedgerEntry(transfer, to, EntryType.CREDIT, 10000));

        return transfer;
    }

    @GetMapping("test/accounts/{id}/balance")
    public long getAccountBalance(@PathVariable Long id) {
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
