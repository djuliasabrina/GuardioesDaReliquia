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
 * registro por linha, no formato nome;pontuacao;resultado.
 * Usa PrintWriter para gravar e Scanner para ler.
 */
public class Ranking {

    private static final int MAX_ENTRADAS = 10;
    private static final String CODIFICACAO = "UTF-8";

    /** Uma Linha do ranking */
    public static class Entrada {
        private final String nome;
        private final int pontuacao;
        private final String resultado;

        public Entrada(String nome, int pontuacao, String resultado) {
            this.nome = nome;
            this.pontuacao = pontuacao;
            this.resultado = resultado;
        }

        public String getNome() {
            return nome;
        }

        public int getPontuacao() {
            return pontuacao;
        }

        public String getResultado() {
            return resultado;
        }
    }

    private final File arquivo;

    public Ranking() {
        this(new File(System.getProperty("user.home") + File.separator + ".guardioes"
                + File.separator + "ranking.txt"));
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
            while (sc.hasNext()) {
                String linha = sc.nextLine();
                String[] partes = linha.split(";");
                if (partes.length != 3) {
                    continue;
                }

                try {
                    lista.add(new Entrada(partes[0], Integer.parseInt(partes[1]), partes[2]));
                } catch (NumberFormatException e) {
                    // linha com pontuação inválida: ignora
                }
            }
        }

        return lista;
    }

    /**
     * Registra uma pontuação, mantendo a lista ordenada e só com as 10 melhores.
     */
    public void registrar(String nome, int pontuacao, Resultado resultado) throws IOException {
        List<Entrada> lista = listar();

        // acha a posição certa (empate fica depois de quem já estava)
        int posicao = 0;
        while (posicao < lista.size() && lista.get(posicao).getPontuacao() >= pontuacao) {
            posicao++;
        }
        lista.add(posicao, new Entrada(nome.replace(';', ' '), pontuacao, resultado.name()));
    
        while (lista.size() > MAX_ENTRADAS) {
            lista.remove(lista.size() - 1);
        }

        gravar(lista);
    }

    private void gravar(List<Entrada> lista) throws IOException{
        File pasta = arquivo.getParentFile();
        if (pasta != null && !pasta.exists()) {
            pasta.mkdirs();
        }

        try(PrintWriter out = new PrintWriter(arquivo, CODIFICACAO)){
            for(Entrada e : lista){
                out.println(e.getNome() + ";" + e.getPontuacao() + ";" + e.getResultado());
            }
        }
    }
}
