package com.guardioes.exception;

/**
 * Indica que um valor informado deve ser positivo.
 */

public class ValorDeveSerPositivoException extends IllegalArgumentException {

    /**
     * Inicializa uma instância de ValorDeveSerPositivoException.
     * 
     * @param nomeCampo valor utilizado na operação: nomeCampo
     */
    public ValorDeveSerPositivoException(String nomeCampo) {
        super("O campo '" + nomeCampo + "' deve ser maior que 0.");
    }
}
