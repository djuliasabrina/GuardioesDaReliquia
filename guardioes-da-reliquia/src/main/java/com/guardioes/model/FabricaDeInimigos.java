package com.guardioes.model;

/**
 * Cria os inimigos correspondentes a cada encontro da partida.
 */

public class FabricaDeInimigos {

    private static final int TOTAL_ENCONTROS = 3;

    private static final int VIDA_BASE_ZUMBI = 85;
    private static final int ATAQUE_BASE_ZUMBI = 10;

    private static final int VIDA_BASE_PIRATA = 75;
    private static final int ATAQUE_BASE_PIRATA = 14;

    private static final int VIDA_BASE_ESQUELETO = 65;
    private static final int ATAQUE_BASE_ESQUELETO = 12;

    /**
     * Inicializa uma instância de FabricaDeInimigos.
     */
    public FabricaDeInimigos() {
    }

    /**
     * Cria a instância correspondente ao tipo informado.
     * 
     * @param encontro valor utilizado na operação: encontro
     * @return inimigo criado para o encontro informado.
     */

    public Inimigo criar(int encontro) {

        if (encontro < 1 || encontro > TOTAL_ENCONTROS) {
            throw new IllegalArgumentException(
                    "Encontro deve estar entre 1 e " + TOTAL_ENCONTROS + "Recebido: " + encontro);
        }

        return switch (encontro) {
            case 1 -> new Zumbi(VIDA_BASE_ZUMBI, ATAQUE_BASE_ZUMBI);
            case 2 -> new Esqueleto(VIDA_BASE_ESQUELETO, ATAQUE_BASE_ESQUELETO);
            case 3 -> new Pirata(VIDA_BASE_PIRATA, ATAQUE_BASE_PIRATA);
            default -> throw new IllegalArgumentException("Encontro deve estar entre ");
        };
    }

}
