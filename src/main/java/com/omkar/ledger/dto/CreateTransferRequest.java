package com.omkar.ledger.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateTransferRequest(@NotNull @Positive Long fromAccountId,
                                    @NotNull @Positive Long toAccountId,
                                    @NotNull @Positive Long amountPaise) {
    
}
