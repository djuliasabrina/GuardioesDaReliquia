package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Zumbi extends Inimigo {

    private static final int VIDA_PADRAO = 85;
    private static final int ATAQUE_PADRAO = 10;

    public Zumbi(int vidaMaxima, int ataque) {
        super("Zumbi", vidaMaxima, ataque);
        // TODO Auto-generated constructor stub
    }

    public Zumbi() {
        this(VIDA_PADRAO, ATAQUE_PADRAO);
    }

    @Override
    public String agir(Jogador alvo) throws AcaoInvalidaException {
        validarAlvo(alvo);
        registrarAcao();

        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou e causou " + dano + " de dano.";
    }

}
