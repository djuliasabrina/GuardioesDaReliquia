package com.guardioes.model;

public class Esqueleto extends Inimigo {

    private static final int VIDA_INICIAL = 65;
    private static final int ATAQUE_BASE = 12;
    private static final double PERCENTUAL_VIDA_BAIXA = 0.30;

    public Esqueleto(String nome) {
        super(nome, VIDA_INICIAL, ATAQUE_BASE);
        // TODO Auto-generated constructor stub
    }

    private boolean estaComVidaBaixa() {
        return getVida() <= getVidaMaxima() * PERCENTUAL_VIDA_BAIXA;
    }

    @Override
    public String decidirAcao(Personagem alvo) {
        if (estaComVidaBaixa()) {
            defender();
            registrarAcao();
            return getNome() + " se defendeu por ter pouca vida.";
        }

        validarAlvo(alvo);
        registrarAcao();
        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou com a sua espada e causou " + dano + " de dano.";
    }

}
