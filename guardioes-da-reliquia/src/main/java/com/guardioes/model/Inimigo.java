package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

public abstract class Inimigo extends Personagem {

    private int acoesRealizadas;

    /**
     * Inicializa uma instância de Inimigo.
     * 
     * @param nome       nome utilizado para identificar o elemento
     * @param vidaMaxima limite máximo de pontos de vida
     * @param ataque     valor de ataque do personagem
     */
    public Inimigo(String nome, int vidaMaxima, int ataque) {
        super(nome, vidaMaxima, ataque);
        setAcoesRealizadas(0);
    }

    public abstract String agir(Jogador alvo) throws AcaoInvalidaException;

    /**
     * Retorna a quantidade de ações já realizadas pelo inimigo.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getAcoesRealizadas() {
        return acoesRealizadas;
    }

    /**
     * Atualiza a quantidade de ações realizadas pelo inimigo.
     * 
     * @param acoesRealizadas valor utilizado na operação: acoesRealizadas
     */
    public void setAcoesRealizadas(int acoesRealizadas) {
        if (acoesRealizadas < 0) {
            throw new ValorDeveSerPositivoException("Ações Realizadas");
        }
        this.acoesRealizadas = acoesRealizadas;
    }

    /**
     * Registra que o inimigo realizou uma ação.
     */
    protected void registrarAcao() {
        setAcoesRealizadas(acoesRealizadas + 1);
    }

    /**
     * Valida se o personagem informado pode ser alvo da ação.
     * 
     * @param alvo personagem que receberá a ação
     */
    protected void validarAlvo(Personagem alvo) {
        if (alvo == null || !alvo.estaVivo()) {
            throw new AcaoInvalidaException("Alvo inválido para a ação do inimigo.");
        }
    }
}
