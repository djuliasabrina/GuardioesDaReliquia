package com.guardioes.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.exception.CampoDeveSerPreenchidoException;
import com.guardioes.exception.ValorDeveSerPositivoException;

/** Regras básicas de dano, defesa, cura e validação de construtores. */
public class PersonagemTest {

    @Test
    @DisplayName("Caso 2 (+) Ataque calcula o dano e atualiza a vida conforme a regra")
    void ataqueCalculaDanoEAtualizaVida() {
        Guerreiro guerreiro = new Guerreiro("G"); // ataque 15
        Zumbi zumbi = new Zumbi(); // vida 85

        int dano = guerreiro.atacar(zumbi);

        assertEquals(15, dano);
        assertEquals(70, zumbi.getVida());
        assertTrue(zumbi.estaVivo());
    }

    @Test
    @DisplayName("Caso 3 (+) Defesa reduz o próximo dano pela metade e depois expira")
    void defesaReduzProximoDanoEExpira() {
        Guerreiro guerreiro = new Guerreiro("G"); // vida 120

        guerreiro.defender();
        assertTrue(guerreiro.isDefesaAtiva());
        int primeiro = guerreiro.receberDano(20);
        int segundo = guerreiro.receberDano(20);

        assertEquals(10, primeiro);
        assertEquals(20, segundo);
        assertFalse(guerreiro.isDefesaAtiva());
        assertEquals(90, guerreiro.getVida());
    }

    @Test
    @DisplayName("Caso 6 (-) Construtor rejeita atributo obrigatório inválido")
    void construtorRejeitaDadosInvalidos() {
        assertThrows(CampoDeveSerPreenchidoException.class, () -> new Guerreiro("  "));
        assertThrows(CampoDeveSerPreenchidoException.class, () -> new Mago(null));
        assertThrows(ValorDeveSerPositivoException.class, () -> new Zumbi(0, 10));
        assertThrows(ValorDeveSerPositivoException.class, () -> new Pirata(50, -1));
        assertThrows(IllegalArgumentException.class, () -> new Inventario(-1));
    }

    @Test
    @DisplayName("Extra (+) Cura nunca ultrapassa a vida máxima")
    void curaRespeitaVidaMaxima() {
        Guerreiro guerreiro = new Guerreiro("G");
        guerreiro.setVida(110);

        int curado = guerreiro.usarPocao();

        assertEquals(10, curado);
        assertEquals(120, guerreiro.getVida());
        assertEquals(1, guerreiro.getInventario().getPocoes());
    }

    @Test
    @DisplayName("Extra (+) Vida chega a zero sem ficar negativa e personagem derrotado não sofre mais dano")
    void vidaNaoFicaNegativa() {
        Mago mago = new Mago("M"); // vida 70

        int dano = mago.receberDano(500);

        assertEquals(70, dano);
        assertEquals(0, mago.getVida());
        assertFalse(mago.estaVivo());
        assertEquals(0, mago.receberDano(10));
        assertEquals(0, mago.curar(10), "derrotado não é curado");
    }

    @Test
    @DisplayName("Extra (-) Valores fora dos limites são rejeitados")
    void limitesRejeitados() {
        Guerreiro guerreiro = new Guerreiro("G");

        assertThrows(IllegalArgumentException.class, () -> guerreiro.setVida(121));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.setVida(-1));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.setRecurso(31));
        assertThrows(ValorDeveSerPositivoException.class, () -> guerreiro.receberDano(-5));
        assertEquals(120, guerreiro.getVida());
    }

    @Test
    @DisplayName("Extra (-) Gastar mais recurso do que há é recusado sem alterar o recurso")
    void gastarRecursoInsuficiente() {
        Mago mago = new Mago("M");
        mago.setRecurso(5);

        assertThrows(AcaoInvalidaException.class, () -> mago.gastarRecurso(15));

        assertEquals(5, mago.getRecurso());
    }
}
