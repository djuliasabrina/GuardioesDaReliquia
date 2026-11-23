package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

public abstract class Inimigo extends Personagem {

    private int acoesRealizadas;

    public Inimigo(String nome, int vidaMaxima, int ataque) {
        super(nome, vidaMaxima, ataque);
        setAcoesRealizadas(0);
        // TODO Auto-generated constructor stub
    }

    public abstract String agir(Jogador alvo) throws AcaoInvalidaException;

    public int getAcoesRealizadas() {
        return acoesRealizadas;
    }

    public void setAcoesRealizadas(int acoesRealizadas) {
        if (acoesRealizadas < 0) {
            throw new ValorDeveSerPositivoException("Ações Realizadas");
        }
        this.acoesRealizadas = acoesRealizadas;
    }

    protected void registrarAcao() {
        setAcoesRealizadas(acoesRealizadas + 1);
    }

    protected void validarAlvo(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a ação do inimigo.");
        }
    }
}
