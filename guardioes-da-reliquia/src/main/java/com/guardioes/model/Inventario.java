package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

public class Inventario {

    private static final int POCOES_INICIAIS = 2;

    private int pocoes;

    public Inventario() {
        this(POCOES_INICIAIS);
    }

    public Inventario(int pocoes) throws IllegalArgumentException {
        if (pocoes < 0) {
            throw new IllegalArgumentException("Poções não pode ser negativo.");
        }

        this.pocoes = pocoes;
    }

    public int getPocoes() {
        return pocoes;
    }

    public boolean temPocao() {
        return pocoes > 0;
    }

    public void consumirPocao() throws AcaoInvalidaException {
        if (!temPocao()) {
            throw new AcaoInvalidaException("Você não possui poções.");
        }

        pocoes--;
    }

    public void adicionarPocao(int quantidade) {
        if (quantidade <= 0) {
            throw new ValorDeveSerPositivoException("Quantidade de poções");
        }

        pocoes += quantidade;
    }

}
