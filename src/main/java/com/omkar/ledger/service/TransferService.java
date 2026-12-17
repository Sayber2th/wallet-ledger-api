package com.omkar.ledger.service;

import com.omkar.ledger.dto.CreateTransferRequest;
import com.omkar.ledger.entity.Account;
import com.omkar.ledger.entity.EntryType;
import com.omkar.ledger.entity.LedgerEntry;
import com.omkar.ledger.entity.Transfer;
import com.omkar.ledger.repository.LedgerEntryRepository;
import com.omkar.ledger.repository.TransferRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TransferService {

    private final LedgerEntryRepository ledgerEntryRepository;
    private final TransferRepository transferRepository;
    private final AccountService accountService;

    public TransferService(LedgerEntryRepository ledgerEntryRepository,
                           TransferRepository transferRepository,
                           AccountService accountService) {
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.transferRepository = transferRepository;
        this.accountService = accountService;
    }

    @Transactional
    public Transfer createTransfer(CreateTransferRequest request) {
        Long from = request.fromAccountId();
        Long to = request.toAccountId();

        if(from.equals(to)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot transfer to and from the same account");
        }

        Account fromAccount = accountService.getAccount(from);
        Account toAccount = accountService.getAccount(to);

        long fromAccountBalance = accountService.getBalance(from);
        if(!fromAccount.isExternal() && fromAccountBalance < request.amountPaise()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot transfer amount more than the account balance");
        }

        Transfer transfer = transferRepository.save(new Transfer());

        ledgerEntryRepository.save(new LedgerEntry(transfer, fromAccount, EntryType.DEBIT, request.amountPaise()));
        ledgerEntryRepository.save(new LedgerEntry(transfer, toAccount, EntryType.CREDIT, request.amountPaise()));

        return transfer;
    }
}
