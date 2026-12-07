package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

/**
 * Representa a classe de jogador Guerreiro, especializada em combate direto.
 */
public class Guerreiro extends Jogador {

    private static final int VIDA_INICIAL = 120;
    private static final int ATAQUE_BASE = 15;
    private static final int ENERGIA_MAXIMA = 30;
    private static final int CUSTO_HABILIDADE = 10;

    /**
     * Inicializa uma instância de Guerreiro.
     * 
     * @param nome nome utilizado para identificar o elemento
     */
    public Guerreiro(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE, ENERGIA_MAXIMA);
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
        gastarRecurso(custoHabilidade()); // recusa antes de alterar qualquer estado
        int dano = alvo.receberDano(getAtaque() * 2);
        return getNome() + " usou Golpe Poderoso e causou " + dano + " de dano.";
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
