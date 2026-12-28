package com.financetracker.contapagar.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PagarOcorrenciaRequest(
        @NotBlank(message = "Meio de pagamento é obrigatório (CONTA ou CARTAO)")
        String meio,

        UUID contaId,

        UUID cartaoId,

        @NotNull(message = "Data de pagamento é obrigatória")
        LocalDate dataPagamento,

        @NotNull(message = "Valor pago é obrigatório")
        @Positive(message = "Valor pago deve ser positivo")
        BigDecimal valorPago,

        String linhaDigitavel,

        String observacao,

        @Min(value = 1, message = "Número de parcelas deve ser no mínimo 1")
        @Max(value = 96, message = "Número de parcelas deve ser no máximo 96")
        Integer totalParcelas,

        LocalDate mesPrimeiraFatura
) {
    public PagarOcorrenciaRequest(
            String meio,
            UUID contaId,
            UUID cartaoId,
            LocalDate dataPagamento,
            BigDecimal valorPago,
            String linhaDigitavel,
            String observacao
    ) {
        this(meio, contaId, cartaoId, dataPagamento, valorPago, linhaDigitavel, observacao, null, null);
    }
}
