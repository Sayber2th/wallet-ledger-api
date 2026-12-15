package com.omkar.ledger.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "ledger_entries")
public class LedgerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false, updatable = false)
    private Account account;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "transfer_id", nullable = false, updatable = false)
    private Transfer transfer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private EntryType entryType;

    @Column(nullable = false, updatable = false)
    private long amountPaise;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected LedgerEntry() {
    }

    public LedgerEntry(Transfer transfer, Account account, EntryType entryType, long amountPaise) {
        if (amountPaise <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        this.transfer = transfer;
        this.account = account;
        this.entryType = entryType;
        this.amountPaise = amountPaise;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public Transfer getTransfer() { return transfer; }
    public Account getAccount() { return account; }
    public EntryType getEntryType() { return entryType; }
    public long getAmountPaise() { return amountPaise; }
    public Instant getCreatedAt() { return createdAt; }
}
