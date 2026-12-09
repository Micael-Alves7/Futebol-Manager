import jogo.Jogo;
import jogo.PreparacaoPartida;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PreparacaoPartida preparacao = new PreparacaoPartida();

        System.out.println("================================");
        System.out.println("       FUTEBOL MANAGER");
        System.out.println("================================");

        int quantidade;

        do {
            System.out.print("Quantos jogadores participarão? ");
            quantidade = scanner.nextInt();
            scanner.nextLine();

            if (quantidade < 2 || quantidade > 6) {
                System.out.println("Cadastre entre 2 e 6 jogadores.");
            }

        } while (quantidade < 2 || quantidade > 6);

        for (int i = 0; i < quantidade; i++) {

            System.out.print("Nome do jogador " + (i + 1) + ": ");
            String nome = scanner.nextLine();

            if (!preparacao.adicionarJogador(nome)) {
                System.out.println("Nome inválido ou limite de jogadores atingido.");
                i--;
            }
        }

        Jogo jogo = new Jogo(preparacao, scanner);

        jogo.iniciar();

        scanner.close();
    }
}