package com.omkar.ledger.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateTransferRequest(
        @NotNull(message = "No id provided to transfer amount from")
        @Positive(message = "The id of the account to transfer from must be positive")
        Long fromAccountId,
        @NotNull(message =  "No id provided to transfer amount to")
        @Positive(message = "The id of the account to transfer to must be positive")
        Long toAccountId,
        @NotNull(message =  "No transfer amount provided")
        @Positive(message =  "The transfer amount must be positive")
        Long amountPaise) {
    
}
