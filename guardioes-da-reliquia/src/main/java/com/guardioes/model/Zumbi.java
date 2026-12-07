package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

/**
 * Representa um inimigo do tipo Zumbi e implementa seu comportamento de
 * combate.
 */

public class Zumbi extends Inimigo {

    private static final int VIDA_PADRAO = 85;
    private static final int ATAQUE_PADRAO = 10;

    /**
     * Inicializa uma instância de Zumbi.
     * 
     * @param vidaMaxima limite máximo de pontos de vida
     * @param ataque     valor de ataque do personagem
     */
    public Zumbi(int vidaMaxima, int ataque) {
        super("Zumbi", vidaMaxima, ataque);
    }

    /**
     * Inicializa uma instância de Zumbi.
     */
    public Zumbi() {
        this(VIDA_PADRAO, ATAQUE_PADRAO);
    }

    @Override
    /**
     * Executa a ação do inimigo contra o jogador informado.
     * 
     * @param alvo personagem que receberá a ação
     * @return descrição textual do resultado da operação.
     * @throws AcaoInvalidaException se ocorrer uma condição inválida durante a
     *                               operação.
     */
    public String agir(Jogador alvo) throws AcaoInvalidaException {
        validarAlvo(alvo);
        registrarAcao();

        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou e causou " + dano + " de dano.";
    }

}
