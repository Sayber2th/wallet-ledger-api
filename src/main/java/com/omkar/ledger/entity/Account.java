package com.omkar.ledger.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    @ColumnDefault("false")
    private boolean external;

    protected Account() {
    }

    public Account(String ownerName) {
        this.ownerName = ownerName;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public Instant getCreatedAt() { return createdAt; }
    public boolean isExternal() { return external; }
}
