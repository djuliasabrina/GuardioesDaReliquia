package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Esqueleto extends Inimigo {

    private static final int VIDA_PADRAO = 65;
    private static final int ATAQUE_PADRAO = 12;

    public Esqueleto(int vidaMaxima, int ataque) {
        super("Esqueleto", vidaMaxima, ataque);
    }

    public Esqueleto() {
        this(VIDA_PADRAO, ATAQUE_PADRAO);

    }

    private boolean vidaAbaixoDaMetade() {
        return getVida() * 2 < getVidaMaxima();
    }

    @Override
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
