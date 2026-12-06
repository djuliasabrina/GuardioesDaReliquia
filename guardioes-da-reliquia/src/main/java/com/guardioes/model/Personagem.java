package com.guardioes.model;

import com.guardioes.exception.CampoDeveSerPreenchidoException;
import com.guardioes.exception.ValorDeveSerPositivoException;

public abstract class Personagem {

    private String nome;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private boolean defesaAtiva;

    public Personagem(String nome, int vidaMaxima, int ataque) {
        setNome(nome);
        setVidaMaxima(vidaMaxima);
        setAtaque(ataque);
        this.vida = vidaMaxima; // começa com a vida cheia
        this.defesaAtiva = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws CampoDeveSerPreenchidoException {
        if (nome == null || nome.isBlank()) {
            throw new CampoDeveSerPreenchidoException("Nome");
        }
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("Vida deve estar entre 0 e " + vidaMaxima);
        }
        this.vida = vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) throws ValorDeveSerPositivoException {
        if (vidaMaxima <= 0) {
            throw new ValorDeveSerPositivoException("Vida maxima");
        }
        this.vidaMaxima = vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) throws ValorDeveSerPositivoException {
        if (ataque <= 0) {
            throw new ValorDeveSerPositivoException("ataque");
        }
        this.ataque = ataque;
    }

    public boolean isDefesaAtiva() {
        return defesaAtiva;
    }

    public void setDefesaAtiva(boolean defesaAtiva) {
        this.defesaAtiva = defesaAtiva;
    }

    // Métodos
    public boolean estaVivo() {
        return vida > 0;
    }

    public int atacar(Personagem alvo) {
        return alvo.receberDano(ataque);
    }

    public void defender() {
        defesaAtiva = true;
    }

    public int receberDano(int dano) {
        if (dano < 0) {
            throw new ValorDeveSerPositivoException("Dano");
        }
        if (!estaVivo()) {
            return 0;
        }
        if (defesaAtiva) {
            dano = dano / 2; // Se a defesa estiver ativa, reduz a quantidade de dano
            defesaAtiva = false; // Defesa fica desativada, pois foi usada
        }
        if (dano > vida) {
            dano = vida; // Vida nunca poderá ficar negativa
        }

        vida = vida - dano;

        return dano;
    }

    public int curar(int quantidade) {
        if (quantidade < 0) {
            throw new ValorDeveSerPositivoException("Cura");
        }
        if (!estaVivo()) {
            return 0;
        }

        int espaco = vidaMaxima - vida;
        if (quantidade > espaco) {
            quantidade = espaco; // A vidaMaxima nunca poderá ficar maior doq é ao receber uma cura
        }

        vida = vida + quantidade;

        return quantidade;
    }

}