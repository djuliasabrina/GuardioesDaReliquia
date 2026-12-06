package com.guardioes.view;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Botões no mesmo estilo da TelaInicial original (3 cores: dourado, roxo, vermelho). */
public final class EstiloBotao {

    public enum Tipo {
        DOURADO(new Color(0x4A, 0x38, 0x10, 220), new Color(0x66, 0x4E, 0x16, 240), new Color(0xEF, 0x9F, 0x27), new Color(0xFFD700)),
        ROXO(new Color(0x2A, 0x24, 0x4E, 220), new Color(0x3B, 0x32, 0x6B, 240), new Color(0x7F, 0x77, 0xDD), new Color(0xEE, 0xED, 0xFE)),
        VERMELHO(new Color(0x3A, 0x17, 0x17, 220), new Color(0x52, 0x21, 0x21, 240), new Color(0xA3, 0x2D, 0x2D), new Color(0xEE, 0xED, 0xFE));

        final Color fundo;
        final Color hover;
        final Color borda;
        final Color texto;

        Tipo(Color fundo, Color hover, Color borda, Color texto) {
            this.fundo = fundo;
            this.hover = hover;
            this.borda = borda;
            this.texto = texto;
        }
    }

    private EstiloBotao() {
    }

    public static JButton criar(String texto, Tipo tipo, int largura, int altura) {
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (!isEnabled()) {
                    g2.setColor(new Color(40, 40, 40, 200));
                } else {
                    g2.setColor(getModel().isRollover() ? tipo.hover : tipo.fundo);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(isEnabled() ? tipo.borda : Color.GRAY);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        botao.setFont(new Font("SansSerif", Font.BOLD, 15));
        botao.setForeground(tipo.texto);
        botao.setContentAreaFilled(false);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Dimension d = new Dimension(largura, altura);
        botao.setPreferredSize(d);
        botao.setMinimumSize(d);
        botao.setMaximumSize(d);
        return botao;
    }
}
