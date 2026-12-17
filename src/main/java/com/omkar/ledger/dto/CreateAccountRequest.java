package com.omkar.ledger.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateAccountRequest(@NotBlank(message = "No account name provided") String ownerName) {

}
