package com.guardioes.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.guardioes.exception.AcaoInvalidaException;

/**
 * Testes do fluxo de turnos da Partida: ações recusadas, fim de jogo,
 * transição de encontro e pontuação.
 */
public class PartidaTest {

    // ===================== CASO 7 (negativo) =====================

    @Test
    @DisplayName("Caso 7 (-) Habilidade sem recurso é recusada sem mudar o estado nem consumir turno")
    void habilidadeSemRecursoNaoConsomeTurno() {
        Mago mago = new Mago("M");
        mago.setRecurso(10); // Bola de Fogo custa 15
        Partida partida = new Partida(mago, new FabricaDeInimigos());

        int turnoAntes = partida.getTurno();
        int vidaInimigoAntes = partida.getInimigo().getVida();
        int historicoAntes = partida.getHistorico().size();

        assertFalse(partida.acaoPermitida(Acao.HABILIDADE));
        assertThrows(AcaoInvalidaException.class, () -> partida.executarAcao(Acao.HABILIDADE));

        assertEquals(turnoAntes, partida.getTurno());
        assertEquals(10, mago.getRecurso());
        assertEquals(70, mago.getVida(), "o inimigo não pode agir depois de uma ação inválida");
        assertEquals(vidaInimigoAntes, partida.getInimigo().getVida());
        assertEquals(historicoAntes, partida.getHistorico().size());
    }

    // ===================== CASO 8 (negativo) =====================

    @Test
    @DisplayName("Caso 8 (-) Poção com estoque vazio é recusada sem efeitos")
    void pocaoSemEstoqueRecusada() {
        Guerreiro guerreiro = new Guerreiro("G");
        guerreiro.setVida(50);
        guerreiro.setInventario(new Inventario(0));
        Partida partida = new Partida(guerreiro, new FabricaDeInimigos());

        assertFalse(partida.acaoPermitida(Acao.POCAO));
        assertThrows(AcaoInvalidaException.class, () -> partida.executarAcao(Acao.POCAO));

        assertEquals(50, guerreiro.getVida());
        assertEquals(0, guerreiro.getInventario().getPocoes());
        assertEquals(1, partida.getTurno());
        assertEquals(85, partida.getInimigo().getVida());
    }

    // ===================== CASO 10 (negativo) =====================

    @Test
    @DisplayName("Caso 10 (-) Depois da derrota, novas ações são bloqueadas e o estado final é mantido")
    void acaoAposDerrotaBloqueada() {
        Guerreiro guerreiro = new Guerreiro("G");
        guerreiro.setVida(1);
        Partida partida = new Partida(guerreiro, new FabricaDeInimigos());

        partida.executarAcao(Acao.ATACAR); // zumbi sobrevive e devolve 10 de dano

        assertEquals(Resultado.DERROTA, partida.getResultado());
        assertTrue(partida.terminou());
        int turnoFinal = partida.getTurno();
        int vidaInimigoFinal = partida.getInimigo().getVida();
        int historicoFinal = partida.getHistorico().size();

        for (Acao acao : Acao.values()) {
            assertFalse(partida.acaoPermitida(acao));
            assertThrows(AcaoInvalidaException.class, () -> partida.executarAcao(acao));
        }

        assertEquals(Resultado.DERROTA, partida.getResultado());
        assertEquals(0, guerreiro.getVida());
        assertEquals(turnoFinal, partida.getTurno());
        assertEquals(vidaInimigoFinal, partida.getInimigo().getVida());
        assertEquals(historicoFinal, partida.getHistorico().size());
    }

    // ===================== EXTRAS =====================

    @Test
    @DisplayName("Extra (+) Derrotar o inimigo do 3º encontro dá vitória e bloqueia ações")
    void vitoriaNoTerceiroEncontro() {
        Guerreiro guerreiro = new Guerreiro("G");
        Pirata pirata = new Pirata();
        pirata.setVida(1);
        Partida partida = new Partida(guerreiro, pirata, 3, 7, Resultado.EM_ANDAMENTO,
                new ArrayList<>(), new FabricaDeInimigos());

        partida.executarAcao(Acao.ATACAR);

        assertEquals(Resultado.VITORIA, partida.getResultado());
        assertEquals(120, guerreiro.getVida(), "inimigo derrotado não pode agir");
        assertThrows(AcaoInvalidaException.class, () -> partida.executarAcao(Acao.ATACAR));
        assertEquals(Resultado.VITORIA, partida.getResultado());
    }

    @Test
    @DisplayName("Extra (+) Turno completo: jogador age, inimigo responde e o turno avança")
    void turnoCompleto() {
        Partida partida = new Partida(new Guerreiro("G"), new FabricaDeInimigos());

        partida.executarAcao(Acao.ATACAR);

        assertEquals(2, partida.getTurno());
        assertEquals(70, partida.getInimigo().getVida()); // 85 - 15
        assertEquals(110, partida.getJogador().getVida()); // 120 - 10
        assertEquals(2, partida.getHistorico().size()); // ação do jogador + do inimigo
    }

    @Test
    @DisplayName("Extra (+) Transição de encontro mantém o estado do jogador e cria o próximo inimigo")
    void transicaoDeEncontro() {
        Guerreiro guerreiro = new Guerreiro("G");
        Partida partida = new Partida(guerreiro, new FabricaDeInimigos());
        partida.getInimigo().setVida(1);
        guerreiro.setVida(90);
        guerreiro.setRecurso(20);

        partida.executarAcao(Acao.ATACAR); // derrota o zumbi
        assertFalse(partida.acaoPermitida(Acao.ATACAR), "sem inimigo vivo não há combate");

        partida.proximoEncontro();

        assertEquals(2, partida.getEncontroAtual());
        assertTrue(partida.getInimigo() instanceof Esqueleto);
        assertSame(guerreiro, partida.getJogador());
        assertEquals(90, guerreiro.getVida());
        assertEquals(20, guerreiro.getRecurso());
        assertTrue(partida.acaoPermitida(Acao.ATACAR));
    }

    @Test
    @DisplayName("Extra (-) Não pode avançar de encontro com o inimigo ainda vivo")
    void naoAvancaComInimigoVivo() {
        Partida partida = new Partida(new Guerreiro("G"), new FabricaDeInimigos());

        assertThrows(IllegalArgumentException.class, partida::proximoEncontro);
        assertEquals(1, partida.getEncontroAtual());
    }

    @Test
    @DisplayName("Extra (-) Pontuação nunca é negativa")
    void pontuacaoNuncaNegativa() {
        // derrota sem vencer encontros e com muitos turnos: 0 - 100*5 seria negativo
        assertEquals(0, CalcularPontuacao.calcular(Resultado.DERROTA, 100, 0, 0));
        // vitória: 3*200 + 500 + 60*5 - 10*5 = 1350
        assertEquals(1350, CalcularPontuacao.calcular(Resultado.VITORIA, 10, 60, 3));
    }
}
