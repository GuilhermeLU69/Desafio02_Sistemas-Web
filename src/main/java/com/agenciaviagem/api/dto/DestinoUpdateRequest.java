package com.agenciaviagem.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

public record DestinoUpdateRequest(
        String nome,
        String localizacao,
        String descricao,

        @DecimalMin(value = "0.01", message = "O preco do pacote deve ser maior que zero.")
        BigDecimal precoPacote,

        @Min(value = 1, message = "O pacote deve ter pelo menos 1 dia.")
        Integer diasPacote,

        @Min(value = 0, message = "As vagas disponiveis nao podem ser negativas.")
        Integer vagasDisponiveis
) {
}
