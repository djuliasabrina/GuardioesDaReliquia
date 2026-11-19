package com.guardioes.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * Tela inicial do jogo "Guardiões da Relíquia".
 * Layout adaptado para destacar a arte de fundo temática.
 */
public class TelaInicial extends JFrame {

    // Paleta de cores imersivas com transparência (RGBA) para os botões combinarem com o ambiente
    private static final Color ROXO_BOTAO = new Color(0x2A, 0x24, 0x4E, 220); 
    private static final Color ROXO_HOVER = new Color(0x3B, 0x32, 0x6B, 240);
    private static final Color ROXO_BORDA = new Color(0x7F, 0x77, 0xDD);
    private static final Color ROXO_TEXTO = new Color(0xEE, 0xED, 0xFE);
    
    private static final Color DOURADO_BOTAO = new Color(0x4A, 0x38, 0x10, 220);
    private static final Color DOURADO_HOVER = new Color(0x66, 0x4E, 0x16, 240);
    private static final Color DOURADO = new Color(0xEF, 0x9F, 0x27);
    
    private static final Color VERMELHO_BG = new Color(0x3A, 0x17, 0x17, 220);
    private static final Color VERMELHO_HOVER = new Color(0x52, 0x21, 0x21, 240);
    private static final Color VERMELHO_BORDA = new Color(0xA3, 0x2D, 0x2D);

    private Image imagemFundo;

    public TelaInicial() {
        setTitle("Guardiões da Relíquia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        carregarImagemFundo();
        setContentPane(criarPainelPrincipal());
    }

    private void carregarImagemFundo() {
        try {
            var inputStream = getClass().getResourceAsStream("/ImagemTelaInicial.png");
            if (inputStream != null) {
                imagemFundo = ImageIO.read(inputStream);
            } else {
                System.err.println("Aviso: Imagem não encontrada no classpath.");
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar a imagem de fundo: " + e.getMessage());
        }
    }

    private JPanel criarPainelPrincipal() {
        JPanel painel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

                if (imagemFundo != null) {
                    // Desenha a imagem cobrindo toda a janela proporcionalmente
                    g2d.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
                    
                    // Camada escura suave (opacidade 60) para realçar os botões em relação à arte
                    g2d.setColor(new Color(0, 0, 0, 60));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                } else {
                    g2d.setColor(new Color(0x1C, 0x1A, 0x2E));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
                g2d.dispose();
            }
        };
        
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        
        // Espaçamento superior de 210 pixels empurra os botões para a área inferior/central,
        // garantindo que fiquem abaixo do título artístico da imagem de fundo.
        painel.setBorder(new EmptyBorder(280, 20, 25, 20));

        // Botões do Menu Principal
        painel.add(criarBotao("Novo Jogo", DOURADO_BOTAO, DOURADO_HOVER, DOURADO, e -> novoJogo()));
        painel.add(Box.createVerticalStrut(12));
        painel.add(criarBotao("Carregar Jogo", ROXO_BOTAO, ROXO_HOVER, ROXO_BORDA, ROXO_TEXTO, e -> carregarJogo()));
        painel.add(Box.createVerticalStrut(12));
        painel.add(criarBotao("Ranking", ROXO_BOTAO, ROXO_HOVER, ROXO_BORDA, ROXO_TEXTO, e -> abrirRanking()));
        painel.add(Box.createVerticalStrut(12));
        painel.add(criarBotao("Sair", VERMELHO_BG, VERMELHO_HOVER, VERMELHO_BORDA, ROXO_TEXTO, e -> sair()));

        painel.add(Box.createVerticalGlue());

        // Rodapé com texto claro para contraste limpo
        JLabel versao = new JLabel("v1.0 · Trabalho de POO · Java Swing");
        versao.setFont(new Font("SansSerif", Font.PLAIN, 12));
        versao.setForeground(new Color(0xDDDDDD));
        versao.setAlignmentX(Component.CENTER_ALIGNMENT);
        painel.add(versao);

        return painel;
    }

    // Sobrecarga para botões padrão (Roxo/Vermelho)
    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corBorda, Color corTexto,
            java.awt.event.ActionListener acao) {
        return criarBotaoPersonalizado(texto, corFundo, corHover, corBorda, corTexto, acao);
    }

    // Sobrecarga específica para o botão de Destaque/Novo Jogo
    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corBorda,
            java.awt.event.ActionListener acao) {
        return criarBotaoPersonalizado(texto, corFundo, corHover, corBorda, new Color(0xFFD700), acao);
    }

    private JButton criarBotaoPersonalizado(String texto, Color corFundoNormal, Color corHover, Color corBorda, Color corTexto,
            java.awt.event.ActionListener acao) {
        
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Altera para cor de Hover quando o mouse estiver em cima
                if (getModel().isRollover()) {
                    g2.setColor(corHover);
                } else {
                    g2.setColor(corFundoNormal);
                }
                // Cantos arredondados elegantes (10px)
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                g2.setColor(corBorda);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                
                g2.dispose();
                super.paintComponent(g);
            }
        };

        botao.setText(texto);
        botao.setFont(new Font("SansSerif", Font.BOLD, 16));
        botao.setForeground(corTexto);
        botao.setContentAreaFilled(false);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        Dimension tamanho = new Dimension(280, 44);
        botao.setPreferredSize(tamanho);
        botao.setMinimumSize(tamanho);
        botao.setMaximumSize(tamanho);
        
        botao.addActionListener(acao);
        return botao;
    }

    private void novoJogo() {
        JOptionPane.showMessageDialog(this, "Abrir escolha de personagem");
    }

    private void carregarJogo() {
        JOptionPane.showMessageDialog(this, "Carregar jogo salvo");
    }

    private void abrirRanking() {
        JOptionPane.showMessageDialog(this, "Abrir ranking");
    }

    private void sair() {
        int opcao = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?",
                "Sair", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignorada) {}
        SwingUtilities.invokeLater(() -> new TelaInicial().setVisible(true));
    }
}