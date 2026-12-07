package com.guardioes.exception;

/**
 * Indica que um campo obrigatório não foi preenchido corretamente.
 */

public class CampoDeveSerPreenchidoException extends IllegalArgumentException {

    /**
     * Inicializa uma instância de CampoDeveSerPreenchidoException.
     * 
     * @param nomeCampo valor utilizado na operação: nomeCampo
     */
    public CampoDeveSerPreenchidoException(String nomeCampo) {
        super("O campo '" + nomeCampo + "' deve ser preenchido.");
    }
}