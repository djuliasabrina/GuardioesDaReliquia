package com.guardioes.persistence;

import com.guardioes.model.FabricaDeInimigos;
import com.guardioes.model.FabricaDeJogadores;
import com.guardioes.model.Inimigo;
import com.guardioes.model.Inventario;
import com.guardioes.model.Jogador;
import com.guardioes.model.Partida;
import com.guardioes.model.Resultado;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Salva e carrega a partida em arquivo binário, usando DataOutputStream e
 * DataInputStream. Os dados são lidos na mesma ordem em que foram gravados.
 *
 * Ordem dos dados no arquivo: versão (int), tipo do jogador (UTF), nome (UTF),
 * vida, recurso e poções do jogador (int), vida e ações do inimigo (int),
 * encontro e turno (int), resultado (UTF), quantidade de linhas do histórico
 * (int)
 * e as linhas do histórico (UTF).
 */

public class RepositorioPartida {

    private static final int VERSAO = 1;

    private final File arquivo;

    public RepositorioPartida() {
        this(new File(System.getProperty("user.home") + File.separator + ".guardioes"
                + File.separator + "partida.dat"));
    }

    public RepositorioPartida(File arquivo) {
        this.arquivo = arquivo;
    }

    public boolean existeSalvamento() {
        return arquivo.exists();
    }

    public void salvar(Partida partida) throws IOException {
        Jogador jogador = partida.getJogador();
        Inimigo inimigo = partida.getInimigo();

        File pasta = arquivo.getParentFile();
        if (pasta != null && !pasta.exists()) {
            pasta.mkdirs();
        }

        // só o stream mais externo precisa ser fechado
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(arquivo))) {
            dos.writeInt(VERSAO);
            dos.writeUTF(jogador.getClass().getSimpleName());
            dos.writeUTF(jogador.getNome());
            dos.writeInt(jogador.getVida());
            dos.writeInt(jogador.getRecurso());
            dos.writeInt(jogador.getInventario().getPocoes());
            dos.writeInt(inimigo.getVida());
            dos.writeInt(inimigo.getAcoesRealizadas());
            dos.writeInt(partida.getEncontroAtual());
            dos.writeInt(partida.getTurno());
            dos.writeUTF(partida.getResultado().name());

            List<String> historico = partida.getHistorico();
            dos.writeInt(historico.size());
            for (String linha : historico) {
                dos.writeUTF(linha);
            }
        }
    }

    public Partida carregar() throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(arquivo))) {
            int versao = dis.readInt();
            if (versao != VERSAO) {
                throw new IOException("Versão de salvamento incompatível: " + versao);
            }

            String tipo = dis.readUTF();
            String nome = dis.readUTF();
            int vida = dis.readInt();
            int recurso = dis.readInt();
            int pocoes = dis.readInt();
            int vidaInimigo = dis.readInt();
            int acoesInimigo = dis.readInt();
            int encontro = dis.readInt();
            int turno = dis.readInt();
            String resultado = dis.readUTF();

            int quantidade = dis.readInt();
            List<String> historico = new ArrayList<>();
            for (int k = 0; k < quantidade; k++) {
                historico.add(dis.readUTF());
            }

            return reconstruir(tipo, nome, vida, recurso, pocoes, vidaInimigo,
                    acoesInimigo, encontro, turno, resultado, historico);

        }
    }

    private Partida reconstruir(String tipo, String nome, int vida, int recurso, int pocoes,
            int vidaInimigo, int acoesInimigo, int encontro, int turno,
            String resultado, List<String> historico) throws IOException {
        try {
            Jogador jogador = FabricaDeJogadores.criar(tipo, nome);
            jogador.setVida(vida);
            jogador.setRecurso(recurso);
            jogador.setInventario(new Inventario(pocoes));

            FabricaDeInimigos fabrica = new FabricaDeInimigos();
            Inimigo inimigo = fabrica.criar(encontro);
            inimigo.setVida(vidaInimigo);
            inimigo.setAcoesRealizadas(acoesInimigo);

            return new Partida(jogador, inimigo, encontro, turno,
                    Resultado.valueOf(resultado), historico, fabrica);
        } catch (RuntimeException e) {
            throw new IOException("Arquivo de salvamento inválido ou corrompido", e);
        }
    }

    public void excluir() throws IOException {
        if (arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Não foi possível apagar o arquivo de salvamento");
        }
    }
}
