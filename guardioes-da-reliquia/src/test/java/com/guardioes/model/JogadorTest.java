package com.guardioes.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class JogadorTest {

    @Test
    void testarRetornoGuerreiro() {
        Guerreiro g = new Guerreiro("Dju");

        assertEquals("Dju", g.getNome());
        assertEquals(120, g.getVida());
        assertEquals(120, g.getVidaMaxima());
        assertEquals(15, g.getAtaque());
        assertEquals(30, g.getRecurso());
        assertEquals(30, g.getRecursoMaximo());
        assertFalse(g.isDefesaAtiva());
        assertEquals(2, g.getInventario().getPocoes());
    }

    @Test
    void testarRetornoArqueiro() {
        Arqueiro a = new Arqueiro("Dju");

        assertEquals(90, a.getVida());
        assertEquals(90, a.getVidaMaxima());
        assertEquals(18, a.getAtaque());
        assertEquals(30, a.getRecurso());
        assertEquals(30, a.getRecursoMaximo());
        assertFalse(a.isDefesaAtiva());
        assertEquals(2, a.getInventario().getPocoes());
    }

    @Test
    void testarRetornoMago() {
        Mago m = new Mago("Dju");

        assertEquals("Dju", m.getNome());
        assertEquals(70, m.getVida());
        assertEquals(70, m.getVidaMaxima());
        assertEquals(12, m.getAtaque());
        assertEquals(40, m.getRecurso());
        assertEquals(40, m.getRecursoMaximo());
        assertFalse(m.isDefesaAtiva());
        assertEquals(2, m.getInventario().getPocoes());
    }

}
