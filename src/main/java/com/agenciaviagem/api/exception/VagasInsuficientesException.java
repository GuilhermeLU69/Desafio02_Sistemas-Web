package com.agenciaviagem.api.exception;

public class VagasInsuficientesException extends RuntimeException {

    public VagasInsuficientesException() {
        super("Nao ha vagas suficientes para concluir a reserva.");
    }
}
