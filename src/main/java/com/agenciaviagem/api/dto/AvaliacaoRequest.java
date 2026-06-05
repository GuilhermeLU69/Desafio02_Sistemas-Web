package com.agenciaviagem.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AvaliacaoRequest(
        @NotNull(message = "A nota e obrigatoria.")
        @Min(value = 1, message = "A nota minima e 1.")
        @Max(value = 10, message = "A nota maxima e 10.")
        Integer nota
) {
}
