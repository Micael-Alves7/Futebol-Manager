package jogo;

import estruturas.NoDuplo;
import modelo.Casa;
import modelo.Jogador;

public class PreparacaoPartida {

    private CadastroClubes cadastroClubes;
    private CadastroJogadores cadastroJogadores;
    private Tabuleiro tabuleiro;

    public PreparacaoPartida() {

        cadastroClubes = new CadastroClubes();
        cadastroClubes.carregarClubesIniciais();

        cadastroJogadores = new CadastroJogadores();

        tabuleiro = null;
    }

    public boolean adicionarJogador(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        Jogador jogador = new Jogador(nome);

        return cadastroJogadores.cadastrar(jogador);
    }

    public boolean iniciarPartida() {

        if (cadastroClubes.getQuantidade() < 10) {
            System.out.println("É necessário ter pelo menos 10 clubes.");
            return false;
        }

        if (cadastroJogadores.getQuantidade() < 2) {
            System.out.println("É necessário cadastrar pelo menos 2 jogadores.");
            return false;
        }

        tabuleiro = new Tabuleiro(cadastroClubes);

        NoDuplo<Casa> inicio = tabuleiro.getCasas().getInicio();

        for (Jogador jogador : cadastroJogadores.getJogadores()) {
            jogador.setPosicao(inicio);
        }

        System.out.println("Partida preparada com sucesso!");

        return true;
    }

    public CadastroClubes getCadastroClubes() {
        return cadastroClubes;
    }

    public CadastroJogadores getCadastroJogadores() {
        return cadastroJogadores;
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }
}
