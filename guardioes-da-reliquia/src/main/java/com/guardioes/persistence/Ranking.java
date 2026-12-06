package com.guardioes.persistence;

import com.guardioes.model.Resultado;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Ranking das melhores pontuações (top 10), salvo em arquivo texto com um
 * registro por linha, no formato nome;classe;pontuacao;resultado.
 * Linhas antigas, sem a classe (nome;pontuacao;resultado), ainda são lidas.
 * Usa PrintWriter para gravar e Scanner para ler.
 */
public class Ranking {

    private static final int MAX_ENTRADAS = 10;
    private static final String CODIFICACAO = "UTF-8";
    private static final String CLASSE_DESCONHECIDA = "Desconhecida";

    /** Uma Linha do ranking */
    public static class Entrada {
        private final String nome;
        private final String classe;
        private final int pontuacao;
        private final String resultado;

        public Entrada(String nome, String classe, int pontuacao, String resultado) {
            this.nome = nome;
            this.classe = classe;
            this.pontuacao = pontuacao;
            this.resultado = resultado;
        }

        public String getNome() {
            return nome;
        }

        /** Classe do personagem (Guerreiro, Arqueiro ou Mago). */
        public String getClasse() {
            return classe;
        }

        public int getPontuacao() {
            return pontuacao;
        }

        public String getResultado() {
            return resultado;
        }
    }

    private final File arquivo;

    /** Usa o arquivo ranking.txt na pasta de dados configurada. */
    public Ranking() {
        this(Configuracao.arquivoRanking());
    }

    public Ranking(File arquivo) {
        this.arquivo = arquivo;
    }

    /**
     * Lê o arquivo e devolve as entradas na ordem em que estão gravadas
     * (da maior para a menor pontuação). Linhas inválidas são ignoradas.
     */
    public List<Entrada> listar() throws IOException {
        List<Entrada> lista = new ArrayList<>();
        if (!arquivo.exists()) {
            return lista; // ainda n existe ranking
        }

        try (Scanner sc = new Scanner(arquivo, CODIFICACAO)) {
            while (sc.hasNextLine()) {
                String[] partes = sc.nextLine().split(";");
                try {
                    if (partes.length == 4) {
                        lista.add(new Entrada(partes[0], partes[1], Integer.parseInt(partes[2]), partes[3]));
                    } else if (partes.length == 3) {
                        // formato antigo, sem a classe
                        lista.add(new Entrada(partes[0], CLASSE_DESCONHECIDA, Integer.parseInt(partes[1]), partes[2]));
                    }
                } catch (NumberFormatException e) {
                    // linha com pontuação inválida: ignora
                }
            }
        }

        return lista;
    }

    /**
     * Registra uma pontuação (com a classe do personagem), mantendo a lista
     * ordenada e só com as 10 melhores.
     */
    public void registrar(String nome, String classe, int pontuacao, Resultado resultado) throws IOException {
        List<Entrada> lista = listar();

        // acha a posição certa (empate fica depois de quem já estava)
        int posicao = 0;
        while (posicao < lista.size() && lista.get(posicao).getPontuacao() >= pontuacao) {
            posicao++;
        }
        lista.add(posicao, new Entrada(nome.replace(';', ' '), classe.replace(';', ' '),
                pontuacao, resultado.name()));

        while (lista.size() > MAX_ENTRADAS) {
            lista.remove(lista.size() - 1);
        }

        gravar(lista);
    }

    // grava em arquivo temporário e só troca pelo ranking anterior se terminar sem erro
    private void gravar(List<Entrada> lista) throws IOException {
        ArquivoSeguro.gravar(arquivo, tmp -> {
            try (PrintWriter out = new PrintWriter(tmp, CODIFICACAO)) {
                for (Entrada e : lista) {
                    out.println(e.getNome() + ";" + e.getClasse() + ";" + e.getPontuacao() + ";" + e.getResultado());
                }
            }
        });
    }
}