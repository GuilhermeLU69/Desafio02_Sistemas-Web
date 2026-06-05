package com.agenciaviagem.api.exception;

public class DestinoNaoEncontradoException extends RuntimeException {

    public DestinoNaoEncontradoException(Long id) {
        super("Destino com id " + id + " nao encontrado.");
    }
}
