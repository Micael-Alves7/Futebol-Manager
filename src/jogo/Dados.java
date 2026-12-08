package jogo;

import java.util.Random;

public class Dados {

    private Random random;

    public Dados() {
        random = new Random();
    }

    public int lancarDado() {
        return random.nextInt(6) + 1;
    }

    public int[] lancarDoisDados() {

        int dado1 = lancarDado();
        int dado2 = lancarDado();

        return new int[]{dado1, dado2};
    }

    public int calcularResultado(int[] dados) {
        return dados[0] + dados[1];
    }
}
