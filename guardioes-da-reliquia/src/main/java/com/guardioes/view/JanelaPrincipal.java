package com.guardioes.view;

import com.guardioes.model.FabricaDeInimigos;
import com.guardioes.model.Partida;
import com.guardioes.persistence.Configuracao;
import com.guardioes.persistence.Ranking;
import com.guardioes.persistence.RepositorioPartida;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.io.File;
import java.io.IOException;

/**
 * Janela única do jogo: troca de tela com CardLayout e liga as telas ao model
 * (Partida) e à persistência (RepositorioPartida, Ranking, Configuracao).
 * Para rodar o jogo, execute o main desta classe.
 */
public class JanelaPrincipal extends JFrame {

    private static final String INICIAL = "inicial";
    private static final String ESCOLHA = "escolha";
    private static final String BATALHA = "batalha";
    private static final String RANKING = "ranking";
    private static final String FIM = "fim";

    private final CardLayout cartas = new CardLayout();
    private final JPanel raiz = new JPanel(cartas);

    private final TelaInicial inicial = new TelaInicial();
    private final TelaEscolhaGuardiao escolha = new TelaEscolhaGuardiao();
    private final TelaBatalha batalha = new TelaBatalha();
    private final TelaRanking ranking = new TelaRanking();
    private final TelaFimDeJogo fim = new TelaFimDeJogo();

    public JanelaPrincipal() {
        super("Guardiões da Relíquia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        raiz.add(inicial, INICIAL);
        raiz.add(escolha, ESCOLHA);
        raiz.add(batalha, BATALHA);
        raiz.add(ranking, RANKING);
        raiz.add(fim, FIM);
        raiz.setPreferredSize(new Dimension(1024, 576)); // 16:9, igual às imagens
        setContentPane(raiz);

        ligarTelas();

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void ligarTelas() {
        // menu
        inicial.btnNovoJogo.addActionListener(e -> mostrar(ESCOLHA));
        inicial.btnCarregar.addActionListener(e -> carregarJogo());
        inicial.btnRanking.addActionListener(e -> abrirRanking());
        inicial.btnPasta.addActionListener(e -> escolherPastaDeDados());
        inicial.btnSair.addActionListener(e -> sair());

        // escolha do guardião -> nova partida
        escolha.btnVoltar.addActionListener(e -> mostrar(INICIAL));
        escolha.setOnEscolher(jogador -> {
            batalha.setPartida(new Partida(jogador, new FabricaDeInimigos()));
            mostrar(BATALHA);
        });

        // batalha
        batalha.btnSalvar.addActionListener(e -> salvarJogo());
        batalha.btnMenu.addActionListener(e -> {
            if (confirmar("Voltar ao menu? O progresso não salvo será perdido.")) {
                mostrar(INICIAL);
            }
        });
        batalha.setOnFim(this::finalizarPartida);

        // ranking e fim de jogo
        ranking.btnVoltar.addActionListener(e -> mostrar(INICIAL));
        fim.btnJogarNovamente.addActionListener(e -> mostrar(ESCOLHA));
        fim.btnRanking.addActionListener(e -> abrirRanking());
        fim.btnMenu.addActionListener(e -> mostrar(INICIAL));
    }

    private void mostrar(String tela) {
        cartas.show(raiz, tela);
    }

    private void abrirRanking() {
        ranking.atualizar();
        mostrar(RANKING);
    }

    private void finalizarPartida(Partida partida) {
        try {
            new Ranking().registrar(partida.getJogador().getNome(),
                    partida.getJogador().getClass().getSimpleName(),
                    partida.calcularPontuacao(), partida.getResultado());
        } catch (IOException e) {
            erro("Não foi possível gravar no ranking: " + e.getMessage());
        }
        fim.mostrar(partida);
        mostrar(FIM);
    }

    private void salvarJogo() {
        try {
            new RepositorioPartida().salvar(batalha.getPartida());
            JOptionPane.showMessageDialog(this, "Jogo salvo!", "Guardiões da Relíquia", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            erro("Não foi possível salvar o jogo: " + e.getMessage());
        }
    }

    private void carregarJogo() {
        RepositorioPartida repositorio = new RepositorioPartida();
        if (!repositorio.existeSalvamento()) {
            JOptionPane.showMessageDialog(this, "Não há nenhum jogo salvo.", "Carregar Jogo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            Partida partida = repositorio.carregar();
            batalha.setPartida(partida);
            mostrar(BATALHA);
        } catch (IOException e) {
            erro("Não foi possível carregar o jogo: " + e.getMessage());
        }
    }

    private void escolherPastaDeDados() {
        JFileChooser seletor = new JFileChooser(Configuracao.getPastaDados());
        seletor.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        seletor.setDialogTitle("Pasta onde ficam o save e o ranking");
        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File pasta = seletor.getSelectedFile();
        try {
            Configuracao.setPastaDados(pasta);
            JOptionPane.showMessageDialog(this, "Pasta de dados:\n" + pasta.getAbsolutePath(),
                    "Pasta de dados", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            erro(e.getMessage());
        }
    }

    private void sair() {
        if (confirmar("Deseja realmente sair?")) {
            System.exit(0);
        }
    }

    private boolean confirmar(String mensagem) {
        return JOptionPane.showConfirmDialog(this, mensagem, "Confirmar", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignorada) {
            // usa o visual padrão
        }
        SwingUtilities.invokeLater(() -> new JanelaPrincipal().setVisible(true));
    }
}
