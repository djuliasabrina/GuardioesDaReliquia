package com.guardioes.model;

public class Zumbi extends Inimigo {

    private static final int VIDA_INICIAL = 85;
    private static final int ATAQUE_BASE = 10;
    private static final int MULTIPLICADOR_GOLPE_PESADO = 2;

    public Zumbi(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE);
        // TODO Auto-generated constructor stub
    }

    @Override
    public String decidirAcao(Personagem alvo) {
        validarAlvo(alvo);
        registrarAcao();

        if (getAcoesRealizadas() % 3 == 0) {
            int dano = alvo.receberDano(getAtaque() * MULTIPLICADOR_GOLPE_PESADO);
            return getNome() + " desferiu um Golpe Pesado e causou " + dano + "de dano.";
        }

        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou e causou " + dano + " de dano.";
    }

}
