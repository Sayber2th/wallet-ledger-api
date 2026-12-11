package com.omkar.ledger;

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

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private EntryType entryType;

    @Column(nullable = false, updatable = false)
    private long amountPaise;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected LedgerEntry() {
    }

    public LedgerEntry(Account account, EntryType entryType, long amountPaise) {
        if (amountPaise <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        this.account = account;
        this.entryType = entryType;
        this.amountPaise = amountPaise;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public Account getAccount() { return account; }
    public EntryType getEntryType() { return entryType; }
    public long getAmountPaise() { return amountPaise; }
    public Instant getCreatedAt() { return createdAt; }
}
