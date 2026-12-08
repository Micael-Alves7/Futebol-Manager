package jogo;

import modelo.Jogador;
import modelo.StatusJogador;

public class Jogo {

    private PreparacaoPartida preparacao;
    private Historico historico;
    private Rodada rodada;
    private int numeroRodada;
    private int limiteRodadas;

    public Jogo(PreparacaoPartida preparacao) {

        this.preparacao = preparacao;

        historico = new Historico(new modelo.Configuracao());

        rodada = new Rodada(
                historico,
                preparacao.getCadastroJogadores().getJogadores()
        );

        numeroRodada = 1;
        limiteRodadas = new modelo.Configuracao().getMaxRodadas();
    }

    public void iniciar() {

        if (preparacao == null) {
            System.out.println("Partida não preparada.");
            return;
        }

        if (preparacao.getCadastroJogadores().getQuantidade() < 2) {
            System.out.println("São necessários pelo menos 2 jogadores.");
            return;
        }

        if (preparacao.getCadastroClubes().getQuantidade() < 10) {
            System.out.println("São necessários pelo menos 10 clubes.");
            return;
        }

        preparacao.iniciarPartida();

        boolean partidaAtiva = true;

        while (partidaAtiva && numeroRodada <= limiteRodadas) {

            System.out.println("\n========== RODADA " + numeroRodada + " ==========");

            for (Jogador jogador : preparacao.getCadastroJogadores().getJogadores()) {

                if (jogador.getStatus() == StatusJogador.ATIVO) {
                    rodada.executarJogada(jogador, numeroRodada);
                }
            }

            numeroRodada++;

            int jogadoresAtivos = contarJogadoresAtivos();

            if (jogadoresAtivos <= 1) {
                partidaAtiva = false;
            }
        }

        System.out.println("\n========== FIM DA PARTIDA ==========");

        if (numeroRodada > limiteRodadas) {
            System.out.println("Limite de rodadas atingido.");
        }

        historico.exibir();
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

    public Historico getHistorico() {
        return historico;
    }

    public int getNumeroRodada() {
        return numeroRodada;
    }
}