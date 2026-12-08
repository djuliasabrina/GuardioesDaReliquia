package com.guardioes.view;

import com.guardioes.exception.AcaoInvalidaException;
import com.guardioes.model.Acao;
import com.guardioes.model.Inimigo;
import com.guardioes.model.Jogador;
import com.guardioes.model.Partida;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.util.List;
import java.util.function.Consumer;

/**
 * Batalha por turnos. Trabalha direto com a {@link Partida}: chama executarAcao(),
 * proximoEncontro() e lê vida, recurso, poções e histórico dela.
 */
public class TelaBatalha extends FundoPanel {

    private static final Color DOURADO = new Color(0xEF, 0x9F, 0x27);

    static {
        // texto das barras legível sobre fundo escuro
        UIManager.put("ProgressBar.selectionForeground", Color.WHITE);
        UIManager.put("ProgressBar.selectionBackground", Color.WHITE);
    }

    private Partida partida;
    private int linhasMostradas;
    private Consumer<Partida> onFim = p -> { };

    private final JLabel lblEncontro = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblTurno = new JLabel("", SwingConstants.CENTER);

    private final JLabel lblNomeJogador = titulo();
    private final JLabel lblClasseJogador = subtitulo();
    private final JProgressBar vidaJogador = barra(new Color(0x4C, 0xAF, 0x50));
    private final JProgressBar recursoJogador = barra(new Color(0x3F, 0x6F, 0xD6));
    private final JLabel lblPocoes = subtitulo();

    private final JLabel lblNomeInimigo = titulo();
    private final JLabel lblTipoInimigo = subtitulo();
    private final JProgressBar vidaInimigo = barra(new Color(0xD6, 0x45, 0x45));

    private final JTextArea log = new JTextArea(5, 40);

    public final JButton btnAtacar = EstiloBotao.criar("Atacar", EstiloBotao.Tipo.DOURADO, 130, 38);
    public final JButton btnDefender = EstiloBotao.criar("Defender", EstiloBotao.Tipo.ROXO, 130, 38);
    public final JButton btnHabilidade = EstiloBotao.criar("Habilidade", EstiloBotao.Tipo.ROXO, 170, 38);
    public final JButton btnPocao = EstiloBotao.criar("Poção", EstiloBotao.Tipo.ROXO, 120, 38);
    public final JButton btnProximo = EstiloBotao.criar("Próximo encontro", EstiloBotao.Tipo.DOURADO, 190, 38);
    public final JButton btnSalvar = EstiloBotao.criar("Salvar", EstiloBotao.Tipo.ROXO, 100, 38);
    public final JButton btnMenu = EstiloBotao.criar("Menu", EstiloBotao.Tipo.VERMELHO, 90, 38);

    public TelaBatalha() {
        super("/ImagemTelaInicial.png", 195);
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(14, 40, 14, 40));

        // topo: encontro e turno
        lblEncontro.setFont(new Font("Serif", Font.BOLD, 28));
        lblEncontro.setForeground(new Color(0xFFD700));
        lblTurno.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTurno.setForeground(new Color(0xEE, 0xED, 0xFE));
        JPanel topo = new JPanel(new GridLayout(2, 1));
        topo.setOpaque(false);
        topo.add(lblEncontro);
        topo.add(lblTurno);
        add(topo, BorderLayout.NORTH);

        // centro: jogador x inimigo
        JPanel centro = new JPanel(new GridLayout(1, 2, 50, 0));
        centro.setOpaque(false);
        centro.add(cartao(lblNomeJogador, lblClasseJogador, vidaJogador, recursoJogador, lblPocoes));
        centro.add(cartao(lblNomeInimigo, lblTipoInimigo, vidaInimigo));
        add(centro, BorderLayout.CENTER);

        // rodapé: log e botões
        log.setEditable(false);
        log.setLineWrap(true);
        log.setWrapStyleWord(true);
        log.setFont(new Font("SansSerif", Font.PLAIN, 13));
        log.setForeground(new Color(0xEE, 0xED, 0xFE));
        log.setBackground(new Color(0x1C, 0x1A, 0x2E));
        JScrollPane scroll = new JScrollPane(log);
        scroll.setBorder(BorderFactory.createLineBorder(DOURADO, 1));
        scroll.setPreferredSize(new Dimension(100, 110));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        botoes.setOpaque(false);
        botoes.add(btnAtacar);
        botoes.add(btnDefender);
        botoes.add(btnHabilidade);
        botoes.add(btnPocao);
        botoes.add(btnProximo);
        botoes.add(btnSalvar);
        botoes.add(btnMenu);

        JPanel sul = new JPanel(new BorderLayout(0, 8));
        sul.setOpaque(false);
        sul.add(scroll, BorderLayout.CENTER);
        sul.add(botoes, BorderLayout.SOUTH);
        add(sul, BorderLayout.SOUTH);

        btnAtacar.addActionListener(e -> executar(Acao.ATACAR));
        btnDefender.addActionListener(e -> executar(Acao.DEFENDER));
        btnHabilidade.addActionListener(e -> executar(Acao.HABILIDADE));
        btnPocao.addActionListener(e -> executar(Acao.POCAO));
        btnProximo.addActionListener(e -> proximoEncontro());
    }

    /** Começa (ou continua, se veio de um salvamento) a batalha dessa partida. */
    public void setPartida(Partida partida) {
        this.partida = partida;
        this.linhasMostradas = 0;
        log.setText("");
        if (partida.getHistorico().isEmpty()) {
            log.append("Encontro " + partida.getEncontroAtual() + ": " + partida.getInimigo().getNome() + " apareceu!\n");
        }
        atualizar();
    }

    public Partida getPartida() {
        return partida;
    }

    /** Chamado quando a partida termina (vitória ou derrota). */
    public void setOnFim(Consumer<Partida> onFim) {
        this.onFim = onFim;
    }

    private void executar(Acao acao) {
        try {
            partida.executarAcao(acao);
        } catch (AcaoInvalidaException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Ação inválida", JOptionPane.WARNING_MESSAGE);
        }
        atualizar();
        if (partida.terminou()) {
            onFim.accept(partida);
        }
    }

    private void proximoEncontro() {
        try {
            partida.proximoEncontro();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
        atualizar();
    }

    /** Redesenha tudo a partir do estado atual da partida. */
    private void atualizar() {
        Jogador jogador = partida.getJogador();
        Inimigo inimigo = partida.getInimigo();

        lblEncontro.setText("Encontro " + partida.getEncontroAtual() + "/3 - " + inimigo.getNome());
        lblTurno.setText("Turno " + partida.getTurno());

        lblNomeJogador.setText(jogador.getNome());
        lblClasseJogador.setText(jogador.getClass().getSimpleName());
        definir(vidaJogador, "Vida", jogador.getVida(), jogador.getVidaMaxima());
        String rotulo = jogador.getClass().getSimpleName().equals("Mago") ? "Mana" : "Energia";
        definir(recursoJogador, rotulo, jogador.getRecurso(), jogador.getRecursoMaximo());
        lblPocoes.setText("Poções: " + jogador.getInventario().getPocoes());

        lblNomeInimigo.setText(inimigo.getNome());
        lblTipoInimigo.setText("Inimigo");
        definir(vidaInimigo, "Vida", inimigo.getVida(), inimigo.getVidaMaxima());

        // só acrescenta as linhas novas do histórico
        List<String> historico = partida.getHistorico();
        for (int i = linhasMostradas; i < historico.size(); i++) {
            log.append(historico.get(i) + "\n");
        }
        linhasMostradas = historico.size();
        log.setCaretPosition(log.getDocument().getLength());

        btnAtacar.setEnabled(partida.acaoPermitida(Acao.ATACAR));
        btnDefender.setEnabled(partida.acaoPermitida(Acao.DEFENDER));
        btnHabilidade.setEnabled(partida.acaoPermitida(Acao.HABILIDADE));
        btnHabilidade.setText("Habilidade (" + jogador.custoHabilidade() + ")");
        btnPocao.setEnabled(partida.acaoPermitida(Acao.POCAO));
        btnProximo.setVisible(!partida.terminou() && !inimigo.estaVivo());
        btnSalvar.setEnabled(!partida.terminou());
    }

    private static void definir(JProgressBar barra, String rotulo, int atual, int maximo) {
        barra.setMaximum(maximo);
        barra.setValue(atual);
        barra.setString(rotulo + " " + atual + "/" + maximo);
    }

    // ---------- componentes auxiliares ----------

    private static JLabel titulo() {
        JLabel l = new JLabel(" ");
        l.setFont(new Font("Serif", Font.BOLD, 26));
        l.setForeground(new Color(0xFFD700));
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private static JLabel subtitulo() {
        JLabel l = new JLabel(" ");
        l.setFont(new Font("SansSerif", Font.PLAIN, 15));
        l.setForeground(new Color(0xEE, 0xED, 0xFE));
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private static JProgressBar barra(Color cor) {
        JProgressBar b = new JProgressBar();
        b.setStringPainted(true);
        b.setForeground(cor);
        b.setBackground(new Color(0x14, 0x10, 0x1E));
        b.setBorder(BorderFactory.createLineBorder(DOURADO, 1));
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        Dimension d = new Dimension(300, 24);
        b.setPreferredSize(d);
        b.setMaximumSize(d);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        return b;
    }

    private static JPanel cartao(Component... itens) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0x1C, 0x1A, 0x2E, 200));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g2.setColor(DOURADO);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        for (Component c : itens) {
            p.add(c);
            p.add(Box.createVerticalStrut(8));
        }
        return p;
    }
}
