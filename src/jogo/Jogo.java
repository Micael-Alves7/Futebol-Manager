package jogo;

import modelo.Jogador;
import modelo.StatusJogador;
import modelo.Clube;
import modelo.Configuracao;

import java.util.ArrayList;
import java.util.Scanner;

public class Jogo {

    private PreparacaoPartida preparacao;
    private Historico historico;
    private Rodada rodada;
    private int numeroRodada;
    private int limiteRodadas;

    public Jogo(PreparacaoPartida preparacao) {
        this(preparacao, new Scanner(System.in));
    }

    public Jogo(PreparacaoPartida preparacao, Scanner scanner) {

        this.preparacao = preparacao;

        historico = new Historico(new Configuracao());

        rodada = new Rodada(
                historico,
                preparacao.getCadastroJogadores().getJogadores(),
                scanner
        );

        numeroRodada = 1;
        limiteRodadas = new Configuracao().getMaxRodadas();
    }

    public void iniciar() {

        if (preparacao.getCadastroJogadores().getQuantidade() < 2) {
            System.out.println("Cadastre pelo menos 2 jogadores.");
            return;
        }

        if (preparacao.getCadastroClubes().getQuantidade() < 10) {
            System.out.println("É necessário ter pelo menos 10 clubes.");
            return;
        }

        if (!preparacao.iniciarPartida()) {
            return;
        }

        System.out.println("\n=== INÍCIO DA PARTIDA ===");

        while (numeroRodada <= limiteRodadas
                && contarJogadoresAtivos() > 1) {

            System.out.println("\n========== RODADA "
                    + numeroRodada + " ==========");

            for (Jogador jogador : preparacao.getCadastroJogadores().getJogadores()) {

                if (jogador.getStatus() == StatusJogador.ATIVO) {
                    rodada.executarJogada(jogador, numeroRodada);
                }
            }

            numeroRodada++;
        }

        System.out.println("\n=== FIM DA PARTIDA ===");

        historico.exibir();

        exibirRelatorioFinal();
    }

    private int contarJogadoresAtivos() {

        int quantidade = 0;

        for (Jogador jogador : preparacao.getCadastroJogadores().getJogadores()) {

            if (jogador.getStatus() == StatusJogador.ATIVO) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public void exibirRelatorioFinal() {

        ArrayList<Jogador> jogadores =
                preparacao.getCadastroJogadores().getJogadores();

        // Ordenação manual por patrimônio
        for (int i = 0; i < jogadores.size() - 1; i++) {

            for (int j = 0; j < jogadores.size() - 1 - i; j++) {

                Jogador atual = jogadores.get(j);
                Jogador proximo = jogadores.get(j + 1);

                boolean trocar = false;

                if (atual.getStatus() == StatusJogador.ELIMINADO
                        && proximo.getStatus() == StatusJogador.ATIVO) {
                    trocar = true;
                }

                if (atual.getStatus() == proximo.getStatus()) {

                    if (atual.getStatus() == StatusJogador.ATIVO) {

                        if (atual.calcularPatrimonio()
                                < proximo.calcularPatrimonio()) {
                            trocar = true;
                        }

                        if (atual.calcularPatrimonio()
                                == proximo.calcularPatrimonio()
                                && atual.getSaldo() < proximo.getSaldo()) {
                            trocar = true;
                        }

                    } else {

                        if (atual.getOrdemEliminacao()
                                < proximo.getOrdemEliminacao()) {
                            trocar = true;
                        }
                    }
                }

                if (trocar) {
                    jogadores.set(j, proximo);
                    jogadores.set(j + 1, atual);
                }
            }
        }

        System.out.println("\n========== RELATÓRIO FINAL ==========");

        System.out.println("\n--- CLASSIFICAÇÃO ---");

        for (int i = 0; i < jogadores.size(); i++) {

            Jogador jogador = jogadores.get(i);

            System.out.println((i + 1) + "º lugar: " + jogador.getNome());
            System.out.println("Status: " + jogador.getStatus());
            System.out.println("Saldo: R$ " + jogador.getSaldo() / 100.0);
            System.out.println("Clubes: " + jogador.getClubes().size());
            System.out.println("Temporadas: " + jogador.getTemporadasCompletas());
            System.out.println("Patrimônio: R$ "
                    + jogador.calcularPatrimonio() / 100.0);
            System.out.println();
        }

        System.out.println("--- CLUBE COM MAIOR TAXA DE MANDO ---");

        Clube maiorClube = null;

        for (Clube clube : preparacao.getCadastroClubes().getClubes()) {

            if (maiorClube == null
                    || clube.getMaiorTaxaCobrada()
                    > maiorClube.getMaiorTaxaCobrada()) {
                maiorClube = clube;
            }
        }

        if (maiorClube != null) {
            System.out.println(maiorClube.getNome()
                    + " - R$ " + maiorClube.getMaiorTaxaCobrada() / 100.0);
        }

        System.out.println("\n--- JOGADOR QUE MAIS RECEBEU TAXAS ---");

        Jogador maiorRecebedor = null;

        for (Jogador jogador : jogadores) {

            if (maiorRecebedor == null
                    || jogador.getTotalTaxasRecebidas()
                    > maiorRecebedor.getTotalTaxasRecebidas()) {
                maiorRecebedor = jogador;
            }
        }

        if (maiorRecebedor != null) {
            System.out.println(maiorRecebedor.getNome()
                    + " - R$ "
                    + maiorRecebedor.getTotalTaxasRecebidas() / 100.0);
        }

        System.out.println("\n--- CAMPEÃO ---");

        Jogador campeao = null;

        for (Jogador jogador : jogadores) {

            if (jogador.getStatus() == StatusJogador.ATIVO) {

                if (campeao == null
                        || jogador.calcularPatrimonio()
                        > campeao.calcularPatrimonio()) {
                    campeao = jogador;
                }

                if (campeao != null
                        && jogador.calcularPatrimonio()
                        == campeao.calcularPatrimonio()
                        && jogador.getSaldo() > campeao.getSaldo()) {
                    campeao = jogador;
                }
            }
        }

        if (campeao != null) {
            System.out.println("Campeão: " + campeao.getNome());
            System.out.println("Patrimônio: R$ "
                    + campeao.calcularPatrimonio() / 100.0);
        } else {
            System.out.println("Não houve campeão.");
        }
    }

    public Historico getHistorico() {
        return historico;
    }

    public int getNumeroRodada() {
        return numeroRodada;
    }
}