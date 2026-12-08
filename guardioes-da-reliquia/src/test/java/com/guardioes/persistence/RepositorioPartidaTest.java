package com.guardioes.persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.guardioes.model.Acao;
import com.guardioes.model.FabricaDeInimigos;
import com.guardioes.model.Guerreiro;
import com.guardioes.model.Partida;
import com.guardioes.model.Resultado;
import com.guardioes.model.Zumbi;

/**
 * Testes de arquivos. Todos usam {@link TempDir}: o JUnit cria uma pasta
 * temporária e apaga no final, então os dados reais do usuário
 * (pasta .guardioes) nunca são tocados.
 */
public class RepositorioPartidaTest {

    @TempDir
    Path pastaTemporaria;

    /** Pasta com espaço e acento, como pede o enunciado. */
    private File arquivoDeTeste(String nome) {
        return pastaTemporaria.resolve("Meus Jogos").resolve("salvações").resolve(nome).toFile();
    }

    // ===================== CASO 5 (positivo) =====================

    @Test
    @DisplayName("Caso 5 (+) Salvar e carregar preserva o estado completo da partida em andamento")
    void salvarECarregarPreservaEstado() throws IOException {
        // preparação: uma partida no meio do 1º encontro
        Partida original = new Partida(new Guerreiro("Djúlia"), new FabricaDeInimigos());
        original.executarAcao(Acao.ATACAR); // zumbi 70, jogador 110
        original.executarAcao(Acao.HABILIDADE); // zumbi 40, jogador 100, recurso 20
        original.executarAcao(Acao.POCAO); // jogador 130 -> limitado a 120, depois 110; 1 poção
        RepositorioPartida repo = new RepositorioPartida(arquivoDeTeste("partida.dat"));

        // execução
        repo.salvar(original);
        Partida carregada = repo.carregar();

        // asserções: tudo que é necessário para continuar do mesmo ponto
        assertEquals(Guerreiro.class, carregada.getJogador().getClass());
        assertEquals("Djúlia", carregada.getJogador().getNome());
        assertEquals(original.getJogador().getVida(), carregada.getJogador().getVida());
        assertEquals(20, carregada.getJogador().getRecurso());
        assertEquals(1, carregada.getJogador().getInventario().getPocoes());
        assertEquals(original.getJogador().isDefesaAtiva(), carregada.getJogador().isDefesaAtiva());

        assertEquals(Zumbi.class, carregada.getInimigo().getClass());
        assertEquals(40, carregada.getInimigo().getVida());
        assertEquals(original.getInimigo().getAcoesRealizadas(), carregada.getInimigo().getAcoesRealizadas());

        assertEquals(1, carregada.getEncontroAtual());
        assertEquals(4, carregada.getTurno());
        assertEquals(Resultado.EM_ANDAMENTO, carregada.getResultado());
        assertEquals(original.getHistorico(), carregada.getHistorico());
        assertEquals(original.calcularPontuacao(), carregada.calcularPontuacao());
    }

    // ===================== CASO 9 (negativo) =====================

    @Test
    @DisplayName("Caso 9 (-) Arquivo corrompido é recusado e a partida atual continua intacta")
    void arquivoCorrompidoPreservaPartidaAtual() throws IOException {
        Partida atual = new Partida(new Guerreiro("G"), new FabricaDeInimigos());
        atual.executarAcao(Acao.ATACAR);

        File arquivo = arquivoDeTeste("partida.dat");
        arquivo.getParentFile().mkdirs();
        Files.writeString(arquivo.toPath(), "isto não é um salvamento válido");
        RepositorioPartida repo = new RepositorioPartida(arquivo);

        Partida emUso = atual;
        assertThrows(IOException.class, () -> {
            Partida nova = repo.carregar();
            // esta linha só rodaria se o carregamento desse certo
            throw new AssertionError("não deveria carregar: " + nova);
        });

        // a referência em uso e todos os seus valores continuam iguais
        assertSame(atual, emUso);
        assertEquals(2, atual.getTurno());
        assertEquals(110, atual.getJogador().getVida());
        assertEquals(70, atual.getInimigo().getVida());
        assertEquals(Resultado.EM_ANDAMENTO, atual.getResultado());
    }

    @Test
    @DisplayName("Extra (-) Arquivo com dados inconsistentes (vida acima do máximo) é recusado")
    void dadosInconsistentesRecusados() throws IOException {
        Partida partida = new Partida(new Guerreiro("G"), new FabricaDeInimigos());
        File arquivo = arquivoDeTeste("partida.dat");
        RepositorioPartida repo = new RepositorioPartida(arquivo);
        repo.salvar(partida);

        // altera a vida do jogador no arquivo para 999 (máximo do guerreiro é 120)
        byte[] bytes = Files.readAllBytes(arquivo.toPath());
        int posicaoVida = 4 + (2 + "Guerreiro".length()) + (2 + "G".length());
        bytes[posicaoVida] = 0;
        bytes[posicaoVida + 1] = 0;
        bytes[posicaoVida + 2] = 0x03;
        bytes[posicaoVida + 3] = (byte) 0xE7; // 999
        Files.write(arquivo.toPath(), bytes);

        IOException erro = assertThrows(IOException.class, repo::carregar);
        assertTrue(erro.getMessage().contains("inválido"));
    }

    @Test
    @DisplayName("Extra (-) Carregar sem salvamento existente gera IOException tratável")
    void arquivoInexistente() {
        RepositorioPartida repo = new RepositorioPartida(arquivoDeTeste("nao-existe.dat"));

        assertFalse(repo.existeSalvamento());
        assertThrows(IOException.class, repo::carregar);
    }

    // ===================== RANKING =====================

    @Test
    @DisplayName("Extra (+) Ranking fica ordenado por pontuação decrescente e persiste em arquivo")
    void rankingOrdenadoEPersistente() throws IOException {
        File arquivo = arquivoDeTeste("ranking.txt");
        Ranking ranking = new Ranking(arquivo);

        ranking.registrar("Ana", "Mago", 300, Resultado.DERROTA);
        ranking.registrar("Bia", "Guerreiro", 900, Resultado.VITORIA);
        ranking.registrar("Caio", "Arqueiro", 300, Resultado.DERROTA); // empate com Ana: entra depois dela

        // um novo objeto simula fechar e reabrir o jogo
        List<Ranking.Entrada> lista = new Ranking(arquivo).listar();

        assertEquals(3, lista.size());
        assertEquals("Bia", lista.get(0).getNome());
        assertEquals("Ana", lista.get(1).getNome());
        assertEquals("Caio", lista.get(2).getNome());
        assertEquals(900, lista.get(0).getPontuacao());
        assertEquals("VITORIA", lista.get(0).getResultado());
        assertEquals("Guerreiro", lista.get(0).getClasse());
    }
}
