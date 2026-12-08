package com.guardioes.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Polimorfismo: a mesma chamada em {@link Jogador} executa o comportamento de cada subclasse. */
public class HabilidadePolimorficaTest {

    @Test
    @DisplayName("Caso 4 (+) Habilidade via referência abstrata aplica o comportamento da subclasse e consome recurso")
    void habilidadeViaReferenciaAbstrata() {
        Jogador[] jogadores = { new Guerreiro("G"), new Arqueiro("A"), new Mago("M") };
        int[] danoEsperado = { 30, 36, 36 }; // 2x15, 2x18 (tiro duplo), 3x12
        int[] recursoEsperado = { 20, 20, 25 }; // 30-10, 30-10, 40-15

        for (int i = 0; i < jogadores.length; i++) {
            Jogador jogador = jogadores[i]; // referência do tipo abstrato
            Inimigo alvo = new Zumbi(500, 10);

            String texto = jogador.usarHabilidade(alvo);

            assertEquals(500 - danoEsperado[i], alvo.getVida(), jogador.getClass().getSimpleName());
            assertEquals(recursoEsperado[i], jogador.getRecurso(), jogador.getClass().getSimpleName());
            assertTrue(texto.contains(String.valueOf(danoEsperado[i])));
        }
    }

    @Test
    @DisplayName("Extra (+) Cada inimigo decide de um jeito: zumbi ataca, esqueleto defende com pouca vida, pirata golpeia forte a cada 3 ações")
    void inimigosComComportamentosDiferentes() {
        // Zumbi: sempre o ataque base (10)
        Guerreiro alvo = new Guerreiro("G");
        Inimigo zumbi = new Zumbi();
        zumbi.agir(alvo);
        assertEquals(110, alvo.getVida());

        // Esqueleto com vida abaixo da metade: defende e não ataca
        Guerreiro alvo2 = new Guerreiro("G");
        Inimigo esqueleto = new Esqueleto();
        esqueleto.setVida(10);
        esqueleto.agir(alvo2);
        assertEquals(120, alvo2.getVida());
        assertTrue(esqueleto.isDefesaAtiva());

        // Pirata: 14, 14, 28 (3ª ação)
        Guerreiro alvo3 = new Guerreiro("G");
        Inimigo pirata = new Pirata();
        pirata.agir(alvo3);
        pirata.agir(alvo3);
        assertEquals(120 - 28, alvo3.getVida());
        pirata.agir(alvo3);
        assertEquals(120 - 28 - 28, alvo3.getVida());
    }
}
