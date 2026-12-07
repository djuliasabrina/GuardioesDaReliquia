package com.guardioes.model;

import java.util.List;

/**
 * Cria o herói a partir do nome da classe (usado na tela de novo jogo
 * e ao carregar um salvamento).
 */
public final class FabricaDeJogadores {

    public static final List<String> TIPOS = List.of("Guerreiro", "Arqueiro", "Mago");

    private FabricaDeJogadores() {
    }

    /**
     * Cria um botão estilizado com o texto, tipo e dimensões informados.
     * 
     * @param tipo tipo de personagem a ser criado
     * @param nome nome utilizado para identificar o elemento
     * @return jogador associado à operação.
     */
    public static Jogador criar(String tipo, String nome) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de jogador não pode ser nulo");
        }
        // ATENÇÃO: ajuste se seus construtores tiverem outros parâmetros
        return switch (tipo) {
            case "Guerreiro" -> new Guerreiro(nome);
            case "Arqueiro" -> new Arqueiro(nome);
            case "Mago" -> new Mago(nome);
            default -> throw new IllegalArgumentException("Tipo de jogador desconhecido: " + tipo);
        };
    }
}