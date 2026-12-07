package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

/**
 * Define os atributos, recursos e operações comuns a todas as classes de
 * jogador.
 */
public abstract class Jogador extends Personagem {

    private static final int CURA_POCAO = 30;

    private int recurso;
    private int recursoMaximo;
    private Inventario inventario;

    /**
     * Inicializa uma instância de Jogador.
     * 
     * @param nome          nome utilizado para identificar o elemento
     * @param vidaMaxima    limite máximo de pontos de vida
     * @param ataque        valor de ataque do personagem
     * @param recursoMaximo limite máximo de recurso
     */
    public Jogador(String nome, int vidaMaxima, int ataque, int recursoMaximo) {
        super(nome, vidaMaxima, ataque);
        // Inicializa os recursos
        setRecursoMaximo(recursoMaximo);
        this.recurso = recursoMaximo; // começa cheio
        this.inventario = new Inventario();
    }

    /**
     * Retorna a quantidade atual de recurso do jogador.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getRecurso() {
        return recurso;
    }

    /**
     * Atualiza a quantidade de recurso do jogador.
     * 
     * @param recurso quantidade atual de recurso
     */
    public void setRecurso(int recurso) {
        if (recurso < 0 || recurso > recursoMaximo) {
            throw new IllegalArgumentException("Recurso deve estar entre 0 e " + recursoMaximo);
        }
        this.recurso = recurso;
    }

    /**
     * Retorna o limite máximo de recurso do jogador.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getRecursoMaximo() {
        return recursoMaximo;
    }

    /**
     * Define o limite máximo de recurso do jogador.
     * 
     * @param recursoMaximo limite máximo de recurso
     */
    public void setRecursoMaximo(int recursoMaximo) {
        if (recursoMaximo <= 0) {
            throw new ValorDeveSerPositivoException("Recurso máximo");
        }
        this.recursoMaximo = recursoMaximo;
    }

    /**
     * Retorna o inventário do jogador.
     * 
     * @return inventário associado ao jogador.
     */

    public Inventario getInventario() {
        return inventario;
    }

    /**
     * Substitui o inventário associado ao jogador.
     * 
     * @param inventario valor utilizado na operação: inventario
     */
    public void setInventario(Inventario inventario) {
        if (inventario == null) {
            throw new IllegalArgumentException("Inventário não pode ser nulo.");
        }
        this.inventario = inventario;
    }

    public abstract String usarHabilidade(Personagem alvo);

    public abstract int custoHabilidade();

    /**
     * Utiliza uma poção para recuperar a vida do jogador.
     * 
     * @return valor numérico resultante da operação.
     */
    public int usarPocao() {
        inventario.consumirPocao();
        return curar(CURA_POCAO);
    }

    /**
     * Deduz do jogador a quantidade de recurso utilizada por uma habilidade.
     * 
     * @param custo valor utilizado na operação: custo
     */
    public void gastarRecurso(int custo) {
        if (custo > recurso) {
            throw new AcaoInvalidaException("Recurso insuficiente para a habilidade.");
        }

        recurso -= custo;
    }

}
