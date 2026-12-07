package com.guardioes.exception;

/**
 * Indica que uma ação solicitada não é válida para o estado atual do jogo.
 */

public class AcaoInvalidaException extends RuntimeException {

    /**
     * Inicializa uma instância de AcaoInvalidaException.
     * 
     * @param mensagem valor utilizado na operação: mensagem
     */
    public AcaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}