package com.guardioes.model;

import com.guardioes.exception.CampoDeveSerPreenchidoException;
import com.guardioes.exception.ValorDeveSerPositivoException;

/**
 * Define os atributos e ações comuns aos personagens, incluindo vida, ataque,
 * defesa e cura.
 */
public abstract class Personagem {

    private String nome;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private boolean defesaAtiva;

    /**
     * Inicializa uma instância de Personagem.
     * 
     * @param nome       nome utilizado para identificar o elemento
     * @param vidaMaxima limite máximo de pontos de vida
     * @param ataque     valor de ataque do personagem
     */
    public Personagem(String nome, int vidaMaxima, int ataque) {
        setNome(nome);
        setVidaMaxima(vidaMaxima);
        setAtaque(ataque);
        this.vida = vidaMaxima; // começa com a vida cheia
        this.defesaAtiva = false;
    }

    /**
     * Retorna o nome do personagem.
     * 
     * @return descrição textual do resultado da operação.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome do personagem após validar o preenchimento.
     * 
     * @param nome nome utilizado para identificar o elemento
     * @throws CampoDeveSerPreenchidoException se ocorrer uma condição inválida
     *                                         durante a operação.
     */
    public void setNome(String nome) throws CampoDeveSerPreenchidoException {
        if (nome == null || nome.isBlank()) {
            throw new CampoDeveSerPreenchidoException("Nome");
        }
        this.nome = nome;
    }

    /**
     * Retorna a quantidade atual de pontos de vida.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getVida() {
        return vida;
    }

    /**
     * Atualiza os pontos de vida, respeitando os limites mínimo e máximo.
     * 
     * @param vida valor utilizado na operação: vida
     */
    public void setVida(int vida) {
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("Vida deve estar entre 0 e " + vidaMaxima);
        }
        this.vida = vida;
    }

    /**
     * Retorna o limite máximo de pontos de vida.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getVidaMaxima() {
        return vidaMaxima;
    }

    /**
     * Define o limite máximo de pontos de vida.
     * 
     * @param vidaMaxima limite máximo de pontos de vida
     * @throws ValorDeveSerPositivoException se ocorrer uma condição inválida
     *                                       durante a operação.
     */
    public void setVidaMaxima(int vidaMaxima) throws ValorDeveSerPositivoException {
        if (vidaMaxima <= 0) {
            throw new ValorDeveSerPositivoException("Vida maxima");
        }
        this.vidaMaxima = vidaMaxima;
    }

    /**
     * Retorna o valor de ataque do personagem.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getAtaque() {
        return ataque;
    }

    /**
     * Define o valor de ataque do personagem.
     * 
     * @param ataque valor de ataque do personagem
     * @throws ValorDeveSerPositivoException se ocorrer uma condição inválida
     *                                       durante a operação.
     */
    public void setAtaque(int ataque) throws ValorDeveSerPositivoException {
        if (ataque <= 0) {
            throw new ValorDeveSerPositivoException("ataque");
        }
        this.ataque = ataque;
    }

    /**
     * Informa se a defesa do personagem está ativa.
     * 
     * @return {@code true} se a condição for satisfeita; caso contrário,
     *         {@code false}.
     */
    public boolean isDefesaAtiva() {
        return defesaAtiva;
    }

    /**
     * Define se a defesa do personagem está ativa.
     * 
     * @param defesaAtiva valor utilizado na operação: defesaAtiva
     */
    public void setDefesaAtiva(boolean defesaAtiva) {
        this.defesaAtiva = defesaAtiva;
    }

    // Métodos
    /**
     * Verifica se o personagem ainda possui pontos de vida.
     * 
     * @return {@code true} se a condição for satisfeita; caso contrário,
     *         {@code false}.
     */
    public boolean estaVivo() {
        return vida > 0;
    }

    /**
     * Realiza um ataque contra o personagem informado.
     * 
     * @param alvo personagem que receberá a ação
     * @return valor numérico resultante da operação.
     */
    public int atacar(Personagem alvo) {
        return alvo.receberDano(ataque);
    }

    /**
     * Ativa a defesa do personagem para reduzir o próximo dano recebido.
     */
    public void defender() {
        defesaAtiva = true;
    }

    /**
     * Aplica o dano recebido, considerando a defesa e a vida disponível.
     * 
     * @param dano valor utilizado na operação: dano
     * @return valor numérico resultante da operação.
     */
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

    /**
     * Recupera pontos de vida respeitando o limite máximo do personagem.
     * 
     * @param quantidade quantidade a ser aplicada
     * @return valor numérico resultante da operação.
     */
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