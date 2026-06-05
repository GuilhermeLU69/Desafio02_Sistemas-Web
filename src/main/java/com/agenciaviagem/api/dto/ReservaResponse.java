package com.agenciaviagem.api.dto;

public record ReservaResponse(
        Long destinoId,
        String destino,
        String cliente,
        Integer quantidadePessoas,
        Integer vagasRestantes,
        String mensagem
) {
}
