package com.guardioes.model;

public class CalcularPontuacao {

    private static final int PONTOS_POR_ENCONTRO = 200;
    private static final int BONUS_VITORIA = 500;
    private static final int PONTOS_POR_VIDA_RESTANTE = 5;
    private static final int PENALIDADE_POR_TURNO = 5;

    public static int calcular(Resultado resultado, int turnos, int vidaRestante, int encontrosVencidos) {
        if (resultado == null) {
            throw new IllegalArgumentException("Resultado não pode ser nulo.");
        }
        if (turnos < 0 || vidaRestante < 0 || encontrosVencidos < 0) {
            throw new IllegalArgumentException("Turnos, vida restante e encontros vencidos não podem ser negativos.");
        }

        int pontos = encontrosVencidos * PONTOS_POR_ENCONTRO;

        if (resultado == Resultado.VITORIA) {
            pontos += BONUS_VITORIA + vidaRestante * PONTOS_POR_VIDA_RESTANTE;
        }

        pontos -= turnos * PENALIDADE_POR_TURNO;

        if (pontos < 0) {
            pontos = 0; // nunca pode ser negativa
        }

        return pontos;

    }
}
