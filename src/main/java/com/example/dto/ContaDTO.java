package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ContaDTO(
        @NotBlank
        String numeroAgencia,
        @NotBlank
        String numeroConta,
        @NotNull
        double saldo,
        @NotBlank
        String nomeCliente,
        @NotBlank
        String tipoConta) {
}
