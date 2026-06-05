package com.agenciaviagem.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DestinoRequest(
        @NotBlank(message = "O nome do destino e obrigatorio.")
        String nome,

        @NotBlank(message = "A localizacao do destino e obrigatoria.")
        String localizacao,

        @NotBlank(message = "A descricao do destino e obrigatoria.")
        String descricao,

        @NotNull(message = "O preco do pacote e obrigatorio.")
        @DecimalMin(value = "0.01", message = "O preco do pacote deve ser maior que zero.")
        BigDecimal precoPacote,

        @NotNull(message = "A quantidade de dias do pacote e obrigatoria.")
        @Min(value = 1, message = "O pacote deve ter pelo menos 1 dia.")
        Integer diasPacote,

        @NotNull(message = "A quantidade de vagas disponiveis e obrigatoria.")
        @Min(value = 0, message = "As vagas disponiveis nao podem ser negativas.")
        Integer vagasDisponiveis
) {
}
