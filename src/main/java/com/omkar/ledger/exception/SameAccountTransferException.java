package com.omkar.ledger.exception;

public class SameAccountTransferException extends RuntimeException {
    public SameAccountTransferException() {
        super("Cannot transfer to and from the same account");
    }
}
