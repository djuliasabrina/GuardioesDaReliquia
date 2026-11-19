package com.guardioes.model;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.ValorDeveSerPositivoException;

public abstract class Jogador extends Personagem {

    private static final int CURA_POCAO = 30;

    private int recurso;
    private int recursoMaximo;
    private Inventario inventario;

    public Jogador(String nome, int vidaMaxima, int ataque, int recursoMaximo) {
        super(nome, vidaMaxima, ataque);
        // Inicializa os recursos
        setRecursoMaximo(recursoMaximo);
        this.recurso = recursoMaximo; // começa cheio
        this.inventario = new Inventario();
    }

    public int getRecurso() {
        return recurso;
    }

    public void setRecurso(int recurso) {
        if (recurso < 0 || recurso > recursoMaximo) {
            throw new IllegalArgumentException("Recurso deve estar entre 0 e " + recursoMaximo);
        }
        this.recurso = recurso;
    }

    public int getRecursoMaximo() {
        return recursoMaximo;
    }

    public void setRecursoMaximo(int recursoMaximo) {
        if (recursoMaximo <= 0) {
            throw new ValorDeveSerPositivoException("Recurso máximo");
        }
        this.recursoMaximo = recursoMaximo;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        if (inventario == null) {
            throw new IllegalArgumentException("Inventário não pode ser nulo.");
        }
        this.inventario = inventario;
    }

    public abstract String usarHabilidade(Personagem alvo);

    public abstract int custoHabilidade();

    public int usarPocao() {
        inventario.consumirPocao();
        return curar(CURA_POCAO);
    }

    public void gastarRecurso(int custo) {
        if (custo > recurso) {
            throw new AcaoInvalidaException("Recurso insuficiente para a habilidade.");
        }

        recurso -= custo;
    }

}
