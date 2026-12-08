package com.guardioes.persistence;

import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * Grava arquivos de forma segura: escreve primeiro em um arquivo temporário
 * (.tmp) na mesma pasta e só substitui o arquivo original quando a gravação
 * terminou sem erro. Assim, se algo falhar no meio, o arquivo anterior
 * continua intacto.
 */
public final class ArquivoSeguro {

    /** Código que escreve o conteúdo no arquivo temporário. */
    @FunctionalInterface
    public interface Escritor {
        void escrever(File temporario) throws IOException;
    }

    private ArquivoSeguro() {
    }

    /**
     * Grava o conteúdo em {@code destino} usando um arquivo temporário.
     *
     * @param destino arquivo final
     * @param escritor escreve o conteúdo no arquivo temporário recebido
     * @throws IOException se a gravação ou a troca de arquivos falhar
     */
    public static void gravar(File destino, Escritor escritor) throws IOException {
        File pasta = destino.getAbsoluteFile().getParentFile();
        if (pasta != null && !pasta.exists() && !pasta.mkdirs()) {
            throw new IOException("Não foi possível criar a pasta: " + pasta);
        }

        File temporario = new File(pasta, destino.getName() + ".tmp");
        try {
            escritor.escrever(temporario);
            try {
                Files.move(temporario.toPath(), destino.toPath(),
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                // sistema de arquivos sem move atômico: substitui sem ele
                Files.move(temporario.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException e) {
            temporario.delete(); // não deixa lixo; o save anterior fica como estava
            throw e;
        }
    }
}