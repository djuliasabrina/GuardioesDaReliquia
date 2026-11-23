package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;

public class Pirata extends Inimigo {

    private static final int VIDA_PADRAO = 75;
    private static final int ATAQUE_PADRAO = 14;
    private static final int MULTIPLICAR_ATAQUE_FORTE = 2;
    private static final int INTERVALO_ATAQUE_FORTE = 3;

    public Pirata(int vidaMaxima, int ataque) {
        super("Pirata", vidaMaxima, ataque);
    }

    public Pirata() {
        this(VIDA_PADRAO, ATAQUE_PADRAO);
        // TODO Auto-generated constructor stub
    }

    @Override
    public String agir(Jogador alvo) throws AcaoInvalidaException {
        validarAlvo(alvo);
        registrarAcao();

        if (deveFazerAtaqueForte()) {
            int dano = alvo.receberDano(ATAQUE_PADRAO * MULTIPLICAR_ATAQUE_FORTE);
            return getNome() + " lançou um ataque forte com seu gancho e causou " + dano + " de dano.";
        }

        int dano = alvo.receberDano(getAtaque());
        return getNome() + " atacou com seu gancho e causou " + dano + " de dano.";
    }

    private boolean deveFazerAtaqueForte() {
        return getAcoesRealizadas() % INTERVALO_ATAQUE_FORTE == 0;
    }

}
