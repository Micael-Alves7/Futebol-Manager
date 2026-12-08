package jogo;

import modelo.Jogador;
import java.util.ArrayList;

public class CadastroJogadores {

    private ArrayList<Jogador> jogadores;
    private static final int LIMITE_JOGADORES = 6;

    public CadastroJogadores() {
        jogadores = new ArrayList<>();
    }

    public boolean cadastrar(Jogador jogador) {

        if (jogador == null) {
            return false;
        }

        if (jogadores.size() >= LIMITE_JOGADORES) {
            return false;
        }

        if (buscarPorNome(jogador.getNome()) != null) {
            return false;
        }

        jogadores.add(jogador);

        return true;
    }

    public void listar() {

        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        System.out.println("=== JOGADORES CADASTRADOS ===");

        for (Jogador jogador : jogadores) {

            System.out.println("Nome: " + jogador.getNome());
            System.out.println("Saldo: R$ " + jogador.getSaldo() / 100.0);
            System.out.println("Status: " + jogador.getStatus());
            System.out.println("----------------------------");
        }
    }

    public Jogador buscarPorNome(String nome) {

        for (Jogador jogador : jogadores) {

            if (jogador.getNome().equalsIgnoreCase(nome)) {
                return jogador;
            }
        }

        return null;
    }

    public boolean remover(String nome) {

        Jogador jogador = buscarPorNome(nome);

        if (jogador == null) {
            return false;
        }

        jogadores.remove(jogador);

        return true;
    }

    public int getQuantidade() {
        return jogadores.size();
    }

    public ArrayList<Jogador> getJogadores() {
        return new ArrayList<>(jogadores);
    }
}
