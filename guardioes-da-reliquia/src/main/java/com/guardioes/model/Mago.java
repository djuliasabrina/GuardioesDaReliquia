package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Mago extends Jogador {

    private static final int VIDA_INICIAL = 70;
    private static final int ATAQUE_BASE = 12;
    private static final int MANA_MAXIMA = 40;
    private static final int CUSTO_HABILIDADE = 15;

    public Mago(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE, MANA_MAXIMA);
    }

    @Override
    public String usarHabilidade(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a habilidade.");
        }
        gastarRecurso(custoHabilidade());
        int dano = alvo.receberDano(getAtaque() * 3);
        return getNome() + " lançou Bola de Fogo e causou " + dano + " de dano.";
    }

    @Override
    public int custoHabilidade() {
        return CUSTO_HABILIDADE;
    }

}
