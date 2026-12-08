package jogo;

import estruturas.ListaDuplaCircular;
import modelo.Casa;
import modelo.Clube;
import modelo.TipoCasa;

import java.util.ArrayList;

public class Tabuleiro {

    private ListaDuplaCircular<Casa> casas;

    public Tabuleiro() {
        CadastroClubes cadastro = new CadastroClubes();
        cadastro.carregarClubesIniciais();
        montarTabuleiro(cadastro);
    }

    public Tabuleiro(CadastroClubes cadastro) {
        montarTabuleiro(cadastro);
    }

    private void montarTabuleiro(CadastroClubes cadastro) {

        if (cadastro == null || cadastro.getQuantidade() < 10) {
            throw new IllegalArgumentException(
                    "É necessário cadastrar pelo menos 10 clubes."
            );
        }

        casas = new ListaDuplaCircular<>();

        ArrayList<Clube> clubes = cadastro.getClubes();

        int totalCasas = clubes.size() + 4;

        boolean[] posicoesEspeciais = new boolean[totalCasas];

        for (int i = 0; i < 4; i++) {
            int posicao = (int) Math.round((double) i * totalCasas / 4);
            posicoesEspeciais[posicao] = true;
        }

        int indiceClube = 0;

        for (int i = 0; i < totalCasas; i++) {

            if (posicoesEspeciais[i]) {

                if (i == 0) {
                    casas.inserirFim(new Casa(TipoCasa.INICIO, "Início"));
                }

                if (i == Math.round((double) totalCasas / 4)) {
                    casas.inserirFim(new Casa(TipoCasa.SORTE_REVES, "Sorte/Revés"));
                }

                if (i == Math.round((double) totalCasas / 2)) {
                    casas.inserirFim(new Casa(TipoCasa.FOLHA_SALARIAL, "Folha Salarial"));
                }

                if (i == Math.round((double) 3 * totalCasas / 4)) {
                    casas.inserirFim(new Casa(TipoCasa.PREMIACAO_TITULOS, "Premiação de Títulos"));
                }

            } else {

                casas.inserirFim(new Casa(clubes.get(indiceClube)));
                indiceClube++;
            }
        }
    }

    public ListaDuplaCircular<Casa> getCasas() {
        return casas;
    }

    public int getQuantidadeCasas() {
        return casas.getTamanho();
    }
}