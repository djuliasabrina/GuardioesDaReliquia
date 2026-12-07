package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

/**
 * Representa um inimigo do tipo Esqueleto e define seu comportamento de
 * combate.
 */

public class Esqueleto extends Inimigo {

    private static final int VIDA_PADRAO = 65;
    private static final int ATAQUE_PADRAO = 12;

    /**
     * Inicializa uma instância de Esqueleto.
     * 
     * @param vidaMaxima limite máximo de pontos de vida
     * @param ataque     valor de ataque do personagem
     */
    public Esqueleto(int vidaMaxima, int ataque) {
        super("Esqueleto", vidaMaxima, ataque);
    }

    /**
     * Inicializa uma instância de Esqueleto.
     */
    public Esqueleto() {
        this(VIDA_PADRAO, ATAQUE_PADRAO);

    }

    private boolean vidaAbaixoDaMetade() {
        return getVida() * 2 < getVidaMaxima();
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

        if (vidaAbaixoDaMetade()) {
            defender();
            return getNome() + " se defendeu por ter pouca vida.";
        }
        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou com a sua espada e causou " + dano + " de dano.";
    }

}
