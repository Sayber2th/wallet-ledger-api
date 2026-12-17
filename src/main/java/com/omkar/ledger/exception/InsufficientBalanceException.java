package com.omkar.ledger.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException() {
        super("Cannot transfer amount more than the account balance");
    }
}
