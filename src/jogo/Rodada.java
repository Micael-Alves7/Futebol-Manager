package jogo;

import modelo.Casa;
import modelo.Jogador;
import modelo.StatusJogador;
import modelo.EntradaHistorico;

import java.util.ArrayList;

public class Rodada {

    private Dados dados;
    private Movimentacao movimentacao;
    private Historico historico;

    public Rodada(Historico historico) {
        this(historico, new ArrayList<>());
    }

    public Rodada(Historico historico, ArrayList<Jogador> jogadores) {

        dados = new Dados();
        historico = historico;

        this.historico = historico;

        Baralho baralho = new Baralho();

        movimentacao = new Movimentacao(baralho, jogadores);
    }

    public void executarJogada(Jogador jogador, int numeroRodada) {

        if (jogador == null || jogador.getStatus() == StatusJogador.ELIMINADO) {
            return;
        }

        int[] resultadoDados = dados.lancarDoisDados();

        int dado1 = resultadoDados[0];
        int dado2 = resultadoDados[1];

        int total = dados.calcularResultado(resultadoDados);

        System.out.println("\n=== JOGADA DE " + jogador.getNome() + " ===");
        System.out.println("Dado 1: " + dado1);
        System.out.println("Dado 2: " + dado2);
        System.out.println("Total: " + total);

        movimentacao.avancar(jogador, total);

        Casa destino = movimentacao.consultarCasaAtual(jogador);

        if (historico != null && destino != null) {

            EntradaHistorico entrada = new EntradaHistorico(
                    numeroRodada,
                    jogador.getNome(),
                    dado1,
                    dado2,
                    destino.getNome(),
                    "Movimentação e efeito da casa"
            );

            historico.adicionar(entrada);
        }

        System.out.println("Saldo atual: R$ " + jogador.getSaldo() / 100.0);
    }
}