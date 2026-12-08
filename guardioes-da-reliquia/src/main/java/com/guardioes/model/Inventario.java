package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

/**
 * Gerencia a quantidade de poções disponíveis para o jogador.
 */
public class Inventario {

    private static final int POCOES_INICIAIS = 2;

    private int pocoes;

    /**
     * Inicializa uma instância de Inventario.
     */
    public Inventario() {
        this(POCOES_INICIAIS);
    }

    /**
     * Inicializa uma instância de Inventario.
     * 
     * @param pocoes quantidade inicial de poções
     * @throws IllegalArgumentException se ocorrer uma condição inválida durante a
     *                                  operação.
     */
    public Inventario(int pocoes) throws IllegalArgumentException {
        if (pocoes < 0) {
            throw new IllegalArgumentException("Poções não pode ser negativo.");
        }

        this.pocoes = pocoes;
    }

    /**
     * Retorna a quantidade de poções disponíveis no inventário.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getPocoes() {
        return pocoes;
    }

    /**
     * Verifica se o inventário possui pelo menos uma poção.
     * 
     * @return {@code true} se a condição for satisfeita; caso contrário,
     *         {@code false}.
     */
    public boolean temPocao() {
        return pocoes > 0;
    }

    /**
     * Consome uma poção do inventário, se houver alguma disponível.
     * 
     * @throws AcaoInvalidaException se ocorrer uma condição inválida durante a
     *                               operação.
     */
    public void consumirPocao() throws AcaoInvalidaException {
        if (!temPocao()) {
            throw new AcaoInvalidaException("Você não possui poções.");
        }

        pocoes--;
    }

    /**
     * Adiciona a quantidade informada de poções ao inventário.
     * 
     * @param quantidade quantidade a ser aplicada
     */
    public void adicionarPocao(int quantidade) {
        if (quantidade <= 0) {
            throw new ValorDeveSerPositivoException("Quantidade de poções");
        }

        pocoes += quantidade;
    }

}
