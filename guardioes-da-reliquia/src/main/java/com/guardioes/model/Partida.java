package com.guardioes.model;

import com.guardioes.exception.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Controla o estado, os turnos, os encontros, as ações e o histórico de uma
 * partida.
 */

public class Partida {
    // satic = enconteos não mudam, são 3
    private static final int MAX_ENCONTROS = 3;

    private Jogador jogador;
    private Inimigo inimigo;
    private int encontroAtual;
    private int turno;
    private Resultado resultado;
    private List<String> historico;
    private FabricaDeInimigos fabrica;

    // valida se jogador e fabrica são nulos, se não inicializa
    /**
     * Inicializa uma instância de Partida.
     * 
     * @param jogador jogador associado à partida
     * @param fabrica fábrica utilizada para criar inimigos
     */
    public Partida(Jogador jogador, FabricaDeInimigos fabrica) {
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador não pode ser nulo");
        }
        if (fabrica == null) {
            throw new IllegalArgumentException("Fábrica de inimigos não pode ser nula");
        }

        this.jogador = jogador;
        this.fabrica = fabrica;
        this.encontroAtual = 1;
        this.turno = 1;
        this.resultado = Resultado.EM_ANDAMENTO;
        this.historico = new ArrayList<>();
        this.inimigo = this.fabrica.criar(this.encontroAtual);

    }

    /**
     * Inicializa uma instância de Partida.
     * 
     * @param jogador       jogador associado à partida
     * @param inimigo       inimigo associado à partida
     * @param encontroAtual número do encontro atual
     * @param turno         número do turno atual
     * @param resultado     resultado obtido na partida
     * @param historico     eventos registrados durante a partida
     * @param fabrica       fábrica utilizada para criar inimigos
     */
    public Partida(Jogador jogador,
            Inimigo inimigo,
            int encontroAtual,
            int turno,
            Resultado resultado,
            List<String> historico,
            FabricaDeInimigos fabrica) {
        validarEstadoCarregado(jogador, inimigo, encontroAtual, turno, resultado, historico, fabrica);

        this.jogador = jogador;
        this.inimigo = inimigo;
        this.encontroAtual = encontroAtual;
        this.turno = turno;
        this.resultado = resultado;
        this.historico = new ArrayList<>(historico);
        this.fabrica = fabrica;
    }

    private void validarEstadoCarregado(Jogador jogador, Inimigo inimigo, int encontroAtual, int turno,
            Resultado resultado, List<String> historico, FabricaDeInimigos fabrica) {
        if (jogador == null || inimigo == null || resultado == null || historico == null || fabrica == null) {
            throw new IllegalArgumentException("Estado da partida incompleto.");
        }
        if (encontroAtual < 1 || encontroAtual > MAX_ENCONTROS) {
            throw new IllegalArgumentException("Encontro deve estar entre 1 e " + MAX_ENCONTROS);
        }
        if (turno < 1) {
            throw new IllegalArgumentException("Turno deve ser maior que zero.");
        }

    }

    /**
     * Executa a ação escolhida pelo jogador e atualiza o estado da partida.
     * 
     * @param acao ação solicitada pelo jogador
     * @throws AcaoInvalidaException se ocorrer uma condição inválida durante a
     *                               operação.
     */
    public void executarAcao(Acao acao) throws AcaoInvalidaException {
        if (!acaoPermitida(acao)) {
            throw new AcaoInvalidaException("Ação inválida para o estado atual da partida: " + acao);
        }

        String eventoJogador = executarAcaoJogador(acao);
        historico.add("Turno " + turno + " (Encontro " + encontroAtual + " ): " + eventoJogador);

        if (!inimigo.estaVivo()) {
            if (encontroAtual == MAX_ENCONTROS) {
                resultado = Resultado.VITORIA;
                historico.add("Vitória na partida!");
            }
            return;
        }

        String eventoInimigo = inimigo.agir(jogador);
        historico.add("Turno " + turno + "(Inimigo)" + eventoInimigo);

        if (!jogador.estaVivo()) {
            resultado = Resultado.DERROTA;
            historico.add("Derrota na partida");
            return;
        }

        turno++;

    }

    /**
     * Verifica se a ação pode ser executada no estado atual da partida.
     * 
     * @param acao ação solicitada pelo jogador
     * @return {@code true} se a condição for satisfeita; caso contrário,
     *         {@code false}.
     */
    public boolean acaoPermitida(Acao acao) {
        if (acao == null || terminou() || !jogador.estaVivo() || !inimigo.estaVivo()) {
            return false;
        }

        return switch (acao) {
            case ATACAR, DEFENDER -> true;
            case HABILIDADE -> jogador.getRecurso() >= jogador.custoHabilidade();
            case POCAO -> jogador.getInventario().temPocao();
        };
    }

    /**
     * Avança a partida para o próximo encontro e cria o inimigo correspondente.
     */
    public void proximoEncontro() {
        if (terminou() || inimigo.estaVivo() || encontroAtual >= MAX_ENCONTROS) {
            throw new IllegalArgumentException("Não é possível avançar para o próximo encontro");
        }
        encontroAtual++;
        inimigo = fabrica.criar(encontroAtual);
        historico.add("Inicio do encontro " + encontroAtual + " contra " + inimigo.getNome() + ".");
    }

    /**
     * Verifica se a partida já foi finalizada.
     * 
     * @return {@code true} se a condição for satisfeita; caso contrário,
     *         {@code false}.
     */
    public boolean terminou() {
        return resultado != Resultado.EM_ANDAMENTO;
    }

    /**
     * Calcula e retorna a pontuação atual da partida.
     * 
     * @return valor numérico resultante da operação.
     */
    public int calcularPontuacao() {
        int encontrosVencidos = encontroAtual - 1 + (inimigo.estaVivo() ? 0 : 1);
        return CalcularPontuacao.calcular(resultado, turno, jogador.getVida(), encontrosVencidos);
    }

    /**
     * Retorna o jogador que participa da partida.
     * 
     * @return jogador associado à operação.
     */
    public Jogador getJogador() {
        return jogador;
    }

    /**
     * Retorna o inimigo do encontro atual.
     * 
     * @return inimigo criado para o encontro informado.
     */
    public Inimigo getInimigo() {
        return inimigo;
    }

    /**
     * Retorna o número do encontro atual.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getEncontroAtual() {
        return encontroAtual;
    }

    /**
     * Retorna o resultado registrado na entrada do ranking.
     * 
     * @return resultado atual da partida.
     */
    public Resultado getResultado() {
        return resultado;
    }

    /**
     * Retorna o número do turno atual.
     * 
     * @return valor numérico resultante da operação.
     */
    public int getTurno() {
        return turno;
    }

    /**
     * Retorna uma visão não modificável do histórico da partida.
     * 
     * @return lista com os elementos correspondentes.
     */
    public List<String> getHistorico() {
        return Collections.unmodifiableList(historico);
    }

    private String executarAcaoJogador(Acao acao) throws AcaoInvalidaException {
        return switch (acao) {
            case ATACAR -> {
                int dano = jogador.atacar(inimigo);
                yield jogador.getNome() + " atacou e causou " + dano + " de dano.";
            }
            case DEFENDER -> {
                jogador.defender();
                yield jogador.getNome() + " defendeu.";
            }
            case HABILIDADE -> jogador.usarHabilidade(inimigo);
            case POCAO -> {
                int cura = jogador.usarPocao();
                yield jogador.getNome() + " usou poção e recuperou " + cura + " de vida.";
            }
        };
    }

}
