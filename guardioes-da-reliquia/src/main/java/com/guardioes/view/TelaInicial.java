package com.guardioes.view;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

/**
 * Tela inicial do jogo "Guardiões da Relíquia" (fundo: ImagemTelaInicial.png).
 * Os botões são públicos; quem liga a navegação é a {@link JanelaPrincipal}.
 */
public class TelaInicial extends FundoPanel {

    public final JButton btnNovoJogo = EstiloBotao.criar("Novo Jogo", EstiloBotao.Tipo.DOURADO, 260, 40);
    public final JButton btnCarregar = EstiloBotao.criar("Carregar Jogo", EstiloBotao.Tipo.ROXO, 260, 40);
    public final JButton btnRanking = EstiloBotao.criar("Ranking", EstiloBotao.Tipo.ROXO, 260, 40);
    public final JButton btnPasta = EstiloBotao.criar("Pasta de dados", EstiloBotao.Tipo.ROXO, 260, 40);
    public final JButton btnSair = EstiloBotao.criar("Sair", EstiloBotao.Tipo.VERMELHO, 260, 40);

    public TelaInicial() {
        super("/ImagemTelaInicial.png", 60);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        // espaço no topo para não cobrir o título que já vem na imagem
        setBorder(new EmptyBorder(255, 20, 15, 20));

        JButton[] botoes = {btnNovoJogo, btnCarregar, btnRanking, btnPasta, btnSair};
        for (int i = 0; i < botoes.length; i++) {
            botoes[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            add(botoes[i]);
            if (i < botoes.length - 1) {
                add(Box.createVerticalStrut(8));
            }
        }

        add(Box.createVerticalGlue());

        JLabel versao = new JLabel("v1.0 · Trabalho de POO · Java Swing");
        versao.setFont(new Font("SansSerif", Font.PLAIN, 12));
        versao.setForeground(new Color(0xDDDDDD));
        versao.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(versao);
    }
}
