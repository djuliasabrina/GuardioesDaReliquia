package com.guardioes.view;

import com.guardioes.model.Partida;
import com.guardioes.model.Resultado;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/** Tela de vitória ou derrota, com a pontuação calculada pela Partida. */
public class TelaFimDeJogo extends FundoPanel {

    public final JButton btnJogarNovamente = EstiloBotao.criar("Jogar novamente", EstiloBotao.Tipo.DOURADO, 190, 40);
    public final JButton btnRanking = EstiloBotao.criar("Ver ranking", EstiloBotao.Tipo.ROXO, 160, 40);
    public final JButton btnMenu = EstiloBotao.criar("Menu", EstiloBotao.Tipo.VERMELHO, 120, 40);

    private final JLabel lblResultado = new JLabel(" ");
    private final JLabel lblMensagem = new JLabel(" ");
    private final JLabel lblPontos = new JLabel(" ");

    public TelaFimDeJogo() {
        super("/ImagemTelaFimJogo.png", 195);
        setLayout(new GridBagLayout());

        lblResultado.setFont(new Font("Serif", Font.BOLD, 64));
        lblMensagem.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblMensagem.setForeground(new Color(0xEE, 0xED, 0xFE));
        lblPontos.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblPontos.setForeground(new Color(0xFFD700));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        botoes.setOpaque(false);
        botoes.add(btnJogarNovamente);
        botoes.add(btnRanking);
        botoes.add(btnMenu);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(6, 0, 6, 0);
        c.gridy = 0;
        add(lblResultado, c);
        c.gridy = 1;
        add(lblMensagem, c);
        c.gridy = 2;
        add(lblPontos, c);
        c.gridy = 3;
        c.insets = new Insets(28, 0, 0, 0);
        add(botoes, c);
    }

    public void mostrar(Partida partida) {
        boolean vitoria = partida.getResultado() == Resultado.VITORIA;
        String nome = partida.getJogador().getNome();
        lblResultado.setText(vitoria ? "Vitória!" : "Derrota");
        lblResultado.setForeground(vitoria ? new Color(0xFFD700) : new Color(0xD6, 0x45, 0x45));
        lblMensagem.setText(vitoria ? nome + " protegeu a relíquia!" : nome + " caiu em combate...");
        lblPontos.setText("Pontuação: " + partida.calcularPontuacao() + "   |   Turnos: " + partida.getTurno());
    }
}
