package com.agenciaviagem.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ReservaRequest(
        @NotBlank(message = "O nome do cliente e obrigatorio.")
        String nomeCliente,

        @NotNull(message = "A quantidade de pessoas e obrigatoria.")
        @Min(value = 1, message = "A reserva deve ter pelo menos 1 pessoa.")
        Integer quantidadePessoas
) {
}
