package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

/**
 * Representa a classe de jogador Mago, especializada no uso de habilidades.
 */

public class Mago extends Jogador {

    private static final int VIDA_INICIAL = 70;
    private static final int ATAQUE_BASE = 12;
    private static final int MANA_MAXIMA = 40;
    private static final int CUSTO_HABILIDADE = 15;

    /**
     * Inicializa uma instância de Mago.
     * 
     * @param nome nome utilizado para identificar o elemento
     */
    public Mago(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE, MANA_MAXIMA);
    }

    @Override
    /**
     * Executa a habilidade especial da classe contra o personagem informado.
     * 
     * @param alvo personagem que receberá a ação
     * @return descrição textual do resultado da operação.
     */
    public String usarHabilidade(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a habilidade.");
        }
        gastarRecurso(custoHabilidade());
        int dano = alvo.receberDano(getAtaque() * 3);
        return getNome() + " lançou Bola de Fogo e causou " + dano + " de dano.";
    }

    @Override
    /**
     * Retorna o custo de recurso exigido pela habilidade especial.
     * 
     * @return valor numérico resultante da operação.
     */
    public int custoHabilidade() {
        return CUSTO_HABILIDADE;
    }

}
