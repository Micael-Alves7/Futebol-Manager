package jogo;

import estruturas.Fila;
import modelo.Configuracao;
import modelo.EntradaHistorico;

public class Historico {

    private Fila<EntradaHistorico> fila;
    private int capacidade;

    public Historico(Configuracao configuracao) {
        fila = new Fila<>();
        capacidade = configuracao.getCapacidadeHistorico();
    }

    public void adicionar(EntradaHistorico entrada) {

        if (fila.getTamanho() == capacidade) {
            fila.desenfileirar();
        }

        fila.enfileirar(entrada);
    }

    public void exibir() {

        System.out.println("===== HISTÓRICO =====");

        Fila<EntradaHistorico> auxiliar = new Fila<>();

        while (!fila.estaVazia()) {

            EntradaHistorico entrada = fila.desenfileirar();

            System.out.println("Rodada: " + entrada.getRodada());
            System.out.println("Jogador: " + entrada.getNomeJogador());
            System.out.println("Dados: " + entrada.getDado1() + " e " + entrada.getDado2());
            System.out.println("Destino: " + entrada.getCasaDestino());
            System.out.println("Efeito: " + entrada.getEfeito());
            System.out.println("----------------------");

            auxiliar.enfileirar(entrada);
        }

        while (!auxiliar.estaVazia()) {
            fila.enfileirar(auxiliar.desenfileirar());
        }
    }
}
