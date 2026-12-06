package com.guardioes.view;

import com.guardioes.model.FabricaDeJogadores;
import com.guardioes.model.Jogador;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Escolha do guardião (fundo: ImagemEscolhaGuardiao.jpg).
 * A imagem já traz o título e os 3 personagens; as áreas clicáveis ficam por cima deles
 * na ordem Mago, Guerreiro, Arqueiro. Os números mostrados vêm das próprias classes do model.
 */
public class TelaEscolhaGuardiao extends FundoPanel {

    private static final String DICA = "Passe o mouse sobre um guardião e clique para escolher";

    private static final Map<String, String> HABILIDADES = Map.of(
            "Mago", "Bola de Fogo",
            "Guerreiro", "Golpe Poderoso",
            "Arqueiro", "Tiro Duplo");

    private Consumer<Jogador> onEscolher = jogador -> { };

    public final JButton btnVoltar = EstiloBotao.criar("Voltar", EstiloBotao.Tipo.ROXO, 130, 38);
    private final JLabel info = new JLabel(DICA, SwingConstants.CENTER);
    private final AreaGuardiao mago = new AreaGuardiao("Mago");
    private final AreaGuardiao guerreiro = new AreaGuardiao("Guerreiro");
    private final AreaGuardiao arqueiro = new AreaGuardiao("Arqueiro");

    public TelaEscolhaGuardiao() {
        super("/ImagemEscolhaGuardiao.png", 0);
        setLayout(null);

        info.setFont(new Font("SansSerif", Font.BOLD, 15));
        info.setForeground(new Color(0xFFD700));
        info.setOpaque(true);
        info.setBackground(new Color(0x1C, 0x1A, 0x2E, 225));
        info.setBorder(BorderFactory.createLineBorder(new Color(0xEF, 0x9F, 0x27), 2));

        add(mago);
        add(guerreiro);
        add(arqueiro);
        add(info);
        add(btnVoltar);
    }

    /** Recebe o jogador já criado (FabricaDeJogadores) com o nome digitado. */
    public void setOnEscolher(Consumer<Jogador> onEscolher) {
        this.onEscolher = onEscolher;
    }

    /** Posições em proporção da tela, casando com os personagens da imagem. */
    @Override
    public void doLayout() {
        int w = getWidth();
        int h = getHeight();
        mago.setBounds((int) (w * 0.12), (int) (h * 0.27), (int) (w * 0.22), (int) (h * 0.55));
        guerreiro.setBounds((int) (w * 0.39), (int) (h * 0.27), (int) (w * 0.22), (int) (h * 0.55));
        arqueiro.setBounds((int) (w * 0.67), (int) (h * 0.27), (int) (w * 0.22), (int) (h * 0.55));
        info.setBounds((int) (w * 0.14), (int) (h * 0.86), (int) (w * 0.72), 38);
        btnVoltar.setBounds(w - 150, h - 52, 130, 38);
    }

    private static String descricao(String tipo) {
        Jogador j = FabricaDeJogadores.criar(tipo, tipo);
        String recurso = tipo.equals("Mago") ? "Mana" : "Energia";
        return tipo + "  |  Vida " + j.getVidaMaxima() + "  |  Ataque " + j.getAtaque()
                + "  |  " + recurso + " " + j.getRecursoMaximo()
                + "  |  " + HABILIDADES.get(tipo) + " (custa " + j.custoHabilidade() + ")";
    }

    private void escolher(String tipo) {
        String nome = JOptionPane.showInputDialog(this, "Nome do seu " + tipo + ":",
                "Escolha seu Guardião", JOptionPane.PLAIN_MESSAGE);
        if (nome == null) {
            return; // cancelou
        }
        try {
            onEscolher.accept(FabricaDeJogadores.criar(tipo, nome.trim()));
        } catch (IllegalArgumentException e) { // CampoDeveSerPreenchidoException
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Botão transparente por cima de um personagem, com brilho dourado ao passar o mouse. */
    private class AreaGuardiao extends JButton {
        AreaGuardiao(String tipo) {
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addActionListener(e -> escolher(tipo));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    info.setText(descricao(tipo));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    info.setText(DICA);
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            if (!getModel().isRollover()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0xEF, 0x9F, 0x27, 45));
            g2.fillRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 24, 24);
            g2.setColor(new Color(0xFFD700));
            g2.setStroke(new BasicStroke(3f));
            g2.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 24, 24);
            g2.dispose();
        }
    }
}
