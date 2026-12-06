package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Guerreiro extends Jogador {

    private static final int VIDA_INICIAL = 120;
    private static final int ATAQUE_BASE = 15;
    private static final int ENERGIA_MAXIMA = 30;
    private static final int CUSTO_HABILIDADE = 10;

    public Guerreiro(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE, ENERGIA_MAXIMA);
    }

    @Override
    public String usarHabilidade(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a habilidade.");
        }
        gastarRecurso(custoHabilidade()); // recusa antes de alterar qualquer estado
        int dano = alvo.receberDano(getAtaque() * 2);
        return getNome() + " usou Golpe Poderoso e causou " + dano + " de dano.";
    }

    @Override
    public int custoHabilidade() {
        return CUSTO_HABILIDADE;
    }

}
