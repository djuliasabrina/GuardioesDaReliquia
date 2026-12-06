package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Arqueiro extends Jogador {

    private static final int VIDA_INICIAL = 90;
    private static final int ATAQUE_BASE = 18;
    private static final int ENERGIA_MAXIMA = 30;
    private static final int CUSTO_HABILIDADE = 10;

    public Arqueiro(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE, ENERGIA_MAXIMA);
    }

    @Override
    public String usarHabilidade(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a habilidade.");
        }
        gastarRecurso(custoHabilidade());
        int dano = alvo.receberDano(getAtaque());
        dano += alvo.receberDano(getAtaque());
        return getNome() + " usou Tiro Duplo e causou " + dano + " de dano.";
    }

    @Override
    public int custoHabilidade() {
        return CUSTO_HABILIDADE;
    }

}
