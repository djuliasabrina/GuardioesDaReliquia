package com.guardioes.view;

import com.guardioes.persistence.Ranking;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.IOException;

/** Top 10 do ranking, lido do arquivo pela classe {@link Ranking}. */
public class TelaRanking extends FundoPanel {

    public final JButton btnVoltar = EstiloBotao.criar("Voltar", EstiloBotao.Tipo.ROXO, 160, 40);

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[] {"#", "Jogador", "Classe", "Pontuação", "Resultado"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    public TelaRanking() {
        super("/ImagemTelaInicial.png", 195);
        setLayout(new BorderLayout(0, 14));
        setBorder(BorderFactory.createEmptyBorder(24, 120, 24, 120));

        JLabel titulo = new JLabel("Ranking dos Guardiões", SwingConstants.CENTER);
        titulo.setFont(new Font("Serif", Font.BOLD, 34));
        titulo.setForeground(new Color(0xFFD700));
        add(titulo, BorderLayout.NORTH);

        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(32);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tabela.setShowVerticalLines(false);
        tabela.setGridColor(new Color(0xEF, 0x9F, 0x27, 70));
        tabela.setFocusable(false);
        tabela.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 15));
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getTableHeader().setBackground(new Color(0x4A, 0x38, 0x10));
        tabela.getTableHeader().setForeground(new Color(0xFFD700));

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean sel, boolean foco,
                    int linha, int coluna) {
                Component c = super.getTableCellRendererComponent(t, valor, false, false, linha, coluna);
                setHorizontalAlignment(SwingConstants.CENTER);
                c.setBackground(new Color(0x1C, 0x1A, 0x2E));
                c.setForeground(linha == 0 ? new Color(0xFFD700) : new Color(0xEE, 0xED, 0xFE));
                return c;
            }
        };
        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(centro);
        }
        tabela.getColumnModel().getColumn(0).setMaxWidth(50);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0xEF, 0x9F, 0x27), 1));
        scroll.getViewport().setBackground(new Color(0x1C, 0x1A, 0x2E));
        add(scroll, BorderLayout.CENTER);

        JPanel sul = new JPanel(new FlowLayout(FlowLayout.CENTER));
        sul.setOpaque(false);
        sul.add(btnVoltar);
        add(sul, BorderLayout.SOUTH);
    }

    /** Relê o ranking do arquivo. Chame sempre antes de mostrar a tela. */
    public void atualizar() {
        modelo.setRowCount(0);
        try {
            int posicao = 1;
            for (Ranking.Entrada e : new Ranking().listar()) {
                String resultado = "VITORIA".equals(e.getResultado()) ? "Vitória"
                        : "DERROTA".equals(e.getResultado()) ? "Derrota" : e.getResultado();
                modelo.addRow(new Object[] {posicao++, e.getNome(), e.getClasse(), e.getPontuacao(), resultado});
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Não foi possível ler o ranking: " + ex.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
