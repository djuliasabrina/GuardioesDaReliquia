package com.guardioes.exception;

public class ValorDeveSerPositivoException extends IllegalArgumentException {
    
    public ValorDeveSerPositivoException(String nomeCampo) {
        super("O campo '" + nomeCampo + "' deve ser maior que 0.");
    }
}
