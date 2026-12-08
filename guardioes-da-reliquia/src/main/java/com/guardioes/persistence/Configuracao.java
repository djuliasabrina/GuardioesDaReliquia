package com.guardioes.persistence;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuração do jogo: guarda a pasta onde ficam o save e o ranking.
 * O valor fica em {@code config.properties}, dentro da pasta padrão
 * ({@code <home do usuário>/.guardioes}), na chave {@value #CHAVE_PASTA}.
 */
public final class Configuracao {

    private static final String CHAVE_PASTA = "pasta.dados";

    private static final File PASTA_PADRAO = new File(
            System.getProperty("user.home") + File.separator + ".guardioes");

    private static final File ARQUIVO_CONFIG = new File(PASTA_PADRAO, "config.properties");

    private Configuracao() {
    }

    /** Pasta escolhida pelo usuário, ou a pasta padrão se não houver config válida. */
    public static File getPastaDados() {
        if (ARQUIVO_CONFIG.exists()) {
            Properties p = new Properties();
            try (FileInputStream in = new FileInputStream(ARQUIVO_CONFIG)) {
                p.load(in);
                String caminho = p.getProperty(CHAVE_PASTA);
                if (caminho != null && !caminho.isBlank()) {
                    return new File(caminho);
                }
            } catch (IOException e) {
                // config ilegível: usa a pasta padrão
            }
        }
        return PASTA_PADRAO;
    }

    /**
     * Define a pasta de dados e grava a escolha no config.properties.
     *
     * @throws IOException se a pasta for inválida ou a config não puder ser gravada
     */
    public static void setPastaDados(File pasta) throws IOException {
        if (pasta == null) {
            throw new IOException("Pasta não pode ser nula.");
        }
        if (!pasta.exists() && !pasta.mkdirs()) {
            throw new IOException("Não foi possível criar a pasta: " + pasta);
        }
        if (!pasta.isDirectory() || !pasta.canWrite()) {
            throw new IOException("A pasta não existe ou não tem permissão de escrita: " + pasta);
        }

        Properties p = new Properties();
        p.setProperty(CHAVE_PASTA, pasta.getAbsolutePath());
        ArquivoSeguro.gravar(ARQUIVO_CONFIG, tmp -> {
            try (FileOutputStream out = new FileOutputStream(tmp)) {
                p.store(out, "Configuração - Guardiões da Relíquia");
            }
        });
    }

    /** Arquivo do ranking dentro da pasta de dados atual. */
    public static File arquivoRanking() {
        return new File(getPastaDados(), "ranking.txt");
    }

    /** Arquivo do salvamento dentro da pasta de dados atual. */
    public static File arquivoPartida() {
        return new File(getPastaDados(), "partida.dat");
    }
}