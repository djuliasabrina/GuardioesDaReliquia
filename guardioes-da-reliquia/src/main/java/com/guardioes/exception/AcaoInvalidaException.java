package com.guardioes.exception;

public class AcaoInvalidaException extends RuntimeException {

    public AcaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}