package jogo;

import estruturas.Pilha;
import modelo.Carta;
import modelo.Configuracao;
import modelo.TipoCarta;

import java.util.ArrayList;
import java.util.Random;

public class Baralho {

    private Pilha<Carta> cartas;
    private Pilha<Carta> descarte;
    private Random random;

    public Baralho() {
        cartas = new Pilha<>();
        descarte = new Pilha<>();
        random = new Random();

        montarBaralho();
    }

    public Baralho(Configuracao configuracao) {

        cartas = new Pilha<>();
        descarte = new Pilha<>();

        if (configuracao.isUsarSemente()) {
            random = new Random(configuracao.getSemente());
        } else {
            random = new Random();
        }

        montarBaralho();
    }

    private void montarBaralho() {

        ArrayList<Carta> lista = new ArrayList<>();

        lista.add(new Carta(1, "Receba R$ 50.000 de patrocínio",
                TipoCarta.GANHO, 5000000L));

        lista.add(new Carta(2, "Avance 3 casas",
                TipoCarta.GANHO, 3));

        lista.add(new Carta(3, "Avance até o Início e receba patrocínio",
                TipoCarta.GANHO, 0));

        lista.add(new Carta(4, "Todos os outros jogadores pagam R$ 10.000",
                TipoCarta.GANHO, 1000000L));

        lista.add(new Carta(5, "Receba R$ 75.000 de bônus",
                TipoCarta.GANHO, 7500000L));

        lista.add(new Carta(6, "Receba R$ 30.000 de transmissão",
                TipoCarta.GANHO, 3000000L));

        lista.add(new Carta(7, "Pague R$ 30.000 ao banco",
                TipoCarta.PERDA, 3000000L));

        lista.add(new Carta(8, "Pague R$ 10.000 aos outros jogadores",
                TipoCarta.PERDA, 1000000L));

        lista.add(new Carta(9, "Pague R$ 20.000 por despesas administrativas",
                TipoCarta.PERDA, 2000000L));

        lista.add(new Carta(10, "Volte 3 casas",
                TipoCarta.PERDA, 3));

        lista.add(new Carta(11, "Pague R$ 40.000 por uma contratação",
                TipoCarta.PERDA, 4000000L));

        lista.add(new Carta(12, "Perca 5% do seu patrimônio",
                TipoCarta.PERDA, 5));

        embaralhar(lista);

        for (int i = lista.size() - 1; i >= 0; i--) {
            cartas.empilhar(lista.get(i));
        }
    }

    private void embaralhar(ArrayList<Carta> lista) {

        for (int i = lista.size() - 1; i > 0; i--) {

            int j = random.nextInt(i + 1);

            Carta aux = lista.get(i);
            lista.set(i, lista.get(j));
            lista.set(j, aux);
        }
    }

    public Carta retirarCarta() {

        if (cartas.estaVazia()) {
            reabastecer();
        }

        return cartas.desempilhar();
    }

    public void descartarCarta(Carta carta) {

        if (carta != null) {
            descarte.empilhar(carta);
        }
    }

    private void reabastecer() {

        if (descarte.estaVazia()) {
            return;
        }

        ArrayList<Carta> lista = new ArrayList<>();

        while (!descarte.estaVazia()) {
            lista.add(descarte.desempilhar());
        }

        embaralhar(lista);

        for (int i = lista.size() - 1; i >= 0; i--) {
            cartas.empilhar(lista.get(i));
        }

        System.out.println("Baralho reabastecido e embaralhado!");
    }

    public Carta consultarTopo() {
        return cartas.consultarTopo();
    }

    public boolean estaVazia() {
        return cartas.estaVazia() && descarte.estaVazia();
    }
}