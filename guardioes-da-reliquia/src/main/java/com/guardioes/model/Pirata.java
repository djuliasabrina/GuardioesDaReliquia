package com.guardioes.model;

public class Pirata extends Inimigo {

    private static final int VIDA_INICIAL = 75;
    private static final int ATAQUE_BASE = 14;

    public Pirata(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE);
        // TODO Auto-generated constructor stub
    }

    @Override
    public String decidirAcao(Personagem alvo) {
        validarAlvo(alvo);
        registrarAcao();

        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou com seu gancho e causou " + dano + " de dano.";

    }

}
