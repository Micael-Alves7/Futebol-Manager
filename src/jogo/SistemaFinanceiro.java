package jogo;

import modelo.Clube;
import modelo.Jogador;
import modelo.StatusJogador;

import java.util.ArrayList;

public class SistemaFinanceiro {

    private static int contadorEliminacoes = 0;

    public boolean cobrar(Jogador devedor, Jogador credor, long valor) {

        if (devedor == null || valor < 0) {
            return false;
        }

        if (devedor.getStatus() == StatusJogador.ELIMINADO) {
            return false;
        }

        if (valor == 0) {
            return true;
        }

        if (devedor.getSaldo() >= valor) {

            devedor.setSaldo(devedor.getSaldo() - valor);

            if (credor != null) {
                credor.setSaldo(credor.getSaldo() + valor);
            }

            return true;
        }

        venderClubes(devedor, valor);

        if (devedor.getSaldo() >= valor) {

            devedor.setSaldo(devedor.getSaldo() - valor);

            if (credor != null) {
                credor.setSaldo(credor.getSaldo() + valor);
            }

            return true;
        }

        long restante = devedor.getSaldo();

        if (credor != null) {
            credor.setSaldo(credor.getSaldo() + restante);
        }

        devedor.setSaldo(0);

        transferirClubesRestantes(devedor, credor);

        devedor.setStatus(StatusJogador.ELIMINADO);

        contadorEliminacoes++;

        devedor.setOrdemEliminacao(contadorEliminacoes);

        System.out.println(devedor.getNome()
                + " foi eliminado por falência!");

        return false;
    }

    private void venderClubes(Jogador jogador, long divida) {

        ArrayList<Clube> clubes = jogador.getClubes();

        while (jogador.getSaldo() < divida && !clubes.isEmpty()) {

            Clube menorClube = clubes.get(0);

            for (Clube clube : clubes) {

                if (clube.getValorOriginal()
                        < menorClube.getValorOriginal()) {
                    menorClube = clube;
                }
            }

            long valorVenda = menorClube.getValorOriginal() / 2;

            jogador.setSaldo(jogador.getSaldo() + valorVenda);

            jogador.getClubes().remove(menorClube);

            menorClube.setProprietario(null);
            menorClube.resetarMultiplicador();

            System.out.println("Clube vendido ao banco: "
                    + menorClube.getNome());

            System.out.println("Valor recebido: R$ "
                    + valorVenda / 100.0);
        }
    }

    private void transferirClubesRestantes(Jogador devedor, Jogador credor) {

        ArrayList<Clube> clubes = devedor.getClubes();

        while (!clubes.isEmpty()) {

            Clube clube = clubes.get(0);

            devedor.getClubes().remove(clube);

            if (credor != null) {

                clube.setProprietario(credor);
                credor.adicionarClube(clube);

                System.out.println("Clube transferido ao credor: "
                        + clube.getNome());

            } else {

                clube.setProprietario(null);
                clube.resetarMultiplicador();

                System.out.println("Clube retornou ao banco: "
                        + clube.getNome());
            }
        }
    }
}