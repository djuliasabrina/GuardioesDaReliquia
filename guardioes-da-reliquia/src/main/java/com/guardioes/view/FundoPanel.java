package com.guardioes.view;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;

/**
 * Painel com imagem de fundo esticada no tamanho da tela.
 * A imagem vem de src/main/resources (ex.: "/ImagemTelaInicial.png").
 */
public class FundoPanel extends JPanel {

    private final BufferedImage imagem;
    private final int escurecer;

    /**
     * @param caminho   caminho da imagem no classpath
     * @param escurecer 0 a 255: quanto escurecer a imagem (ajuda a ler o texto por cima)
     */
    public FundoPanel(String caminho, int escurecer) {
        this.imagem = carregar(caminho);
        this.escurecer = escurecer;
    }

    private static BufferedImage carregar(String caminho) {
        try (InputStream in = FundoPanel.class.getResourceAsStream(caminho)) {
            return in == null ? null : ImageIO.read(in);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a imagem " + caminho + ": " + e.getMessage());
            return null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        if (imagem != null) {
            g2.drawImage(imagem, 0, 0, getWidth(), getHeight(), this);
        } else {
            g2.setPaint(new GradientPaint(0, 0, new Color(0x2A, 0x24, 0x4E), 0, getHeight(), new Color(0x1C, 0x1A, 0x2E)));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
        if (escurecer > 0) {
            g2.setColor(new Color(0, 0, 0, escurecer));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
        g2.dispose();
    }
}
