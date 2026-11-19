package com.guardioes.exception;

public class CampoDeveSerPreenchidoException extends IllegalArgumentException {
    
    public CampoDeveSerPreenchidoException(String nomeCampo) {
        super("O campo '" + nomeCampo + "' deve ser preenchido.");
    }
}