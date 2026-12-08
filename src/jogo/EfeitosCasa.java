package jogo;

import modelo.Casa;
import modelo.Clube;
import modelo.Jogador;
import modelo.TipoCasa;
import modelo.StatusJogador;
import modelo.Carta;
import estruturas.NoDuplo;

import java.util.ArrayList;

public class EfeitosCasa {

    private SistemaFinanceiro financeiro;
    private Baralho baralho;
    private ArrayList<Jogador> jogadores;
    private Movimentacao movimentacao;

    public EfeitosCasa(Baralho baralho, ArrayList<Jogador> jogadores,
                       Movimentacao movimentacao) {

        financeiro = new SistemaFinanceiro();
        this.baralho = baralho;
        this.jogadores = jogadores;
        this.movimentacao = movimentacao;
    }

    public void aplicarEfeito(Jogador jogador, Casa casa) {

        if (jogador == null || casa == null) return;
        if (jogador.getStatus() == StatusJogador.ELIMINADO) return;

        if (casa.getTipo() == TipoCasa.CLUBE) {
            aplicarEfeitoClube(jogador, casa.getClube());
        }

        if (casa.getTipo() == TipoCasa.FOLHA_SALARIAL) {
            cobrarFolhaSalarial(jogador);
        }

        if (casa.getTipo() == TipoCasa.PREMIACAO_TITULOS) {
            pagarPremiacao(jogador);
        }

        if (casa.getTipo() == TipoCasa.SORTE_REVES) {
            aplicarCarta(jogador);
        }
    }

    private void aplicarCarta(Jogador jogador) {

        Carta carta = baralho.retirarCarta();

        if (carta == null) return;

        System.out.println("\n=== CARTA SORTE/REVÉS ===");
        System.out.println(carta.getDescricao());

        int numero = carta.getNumero();

        if (numero == 1 || numero == 5 || numero == 6) {
            jogador.setSaldo(jogador.getSaldo() + carta.getValor());
            System.out.println("Você recebeu R$ " + carta.getValor() / 100.0);
        }

        if (numero == 2) {
            movimentacao.avancarSemEfeito(jogador, (int) carta.getValor());
        }

        if (numero == 3) {
            avancarAteInicio(jogador);
        }

        if (numero == 4) {
            cobrarDosOutros(jogador, carta.getValor());
        }

        if (numero == 7 || numero == 9 || numero == 11) {
            financeiro.cobrar(jogador, null, carta.getValor());
        }

        if (numero == 8) {
            pagarAosOutros(jogador, carta.getValor());
        }

        if (numero == 10) {
            movimentacao.retrocederSemEfeito(jogador, (int) carta.getValor());
        }

        if (numero == 12) {
            long patrimonio = jogador.calcularPatrimonio();
            long valor = patrimonio * carta.getValor() / 100;

            financeiro.cobrar(jogador, null, valor);
        }

        baralho.descartarCarta(carta);
    }

    private void avancarAteInicio(Jogador jogador) {

        NoDuplo<Casa> atual = jogador.getPosicao();
        int quantidade = 0;

        do {
            atual = atual.getProximo();
            quantidade++;
        } while (atual.getElemento().getTipo() != TipoCasa.INICIO);

        movimentacao.avancarSemEfeito(jogador, quantidade);
    }

    private void cobrarDosOutros(Jogador jogador, long valor) {

        for (Jogador outro : jogadores) {

            if (outro != jogador && outro.getStatus() == StatusJogador.ATIVO) {
                financeiro.cobrar(outro, jogador, valor);
            }
        }
    }

    private void pagarAosOutros(Jogador jogador, long valor) {

        for (Jogador outro : jogadores) {

            if (outro != jogador && outro.getStatus() == StatusJogador.ATIVO) {
                financeiro.cobrar(jogador, outro, valor);

                if (jogador.getStatus() == StatusJogador.ELIMINADO) {
                    break;
                }
            }
        }
    }

    private void aplicarEfeitoClube(Jogador jogador, Clube clube) {

        if (clube == null) return;

        if (clube.getProprietario() == null) {

            System.out.println("Clube disponível: " + clube.getNome());
            System.out.println("Valor: R$ " + clube.getValorOriginal() / 100.0);

            if (jogador.getSaldo() >= clube.getValorOriginal()) {

                jogador.setSaldo(jogador.getSaldo() - clube.getValorOriginal());
                jogador.adicionarClube(clube);
                clube.setProprietario(jogador);

                System.out.println(jogador.getNome() + " comprou " + clube.getNome());

            } else {
                System.out.println("Saldo insuficiente para comprar o clube.");
            }

        } else if (clube.getProprietario() != jogador) {

            clube.aumentarMultiplicador();

            long taxa = clube.calcularTaxaMando();

            System.out.println("Clube pertence a " + clube.getProprietario().getNome());
            System.out.println("Taxa de mando: R$ " + taxa / 100.0);

            boolean pagamento = financeiro.cobrar(jogador, clube.getProprietario(), taxa);

            if (pagamento) {
                clube.getProprietario().setTotalTaxasRecebidas(
                        clube.getProprietario().getTotalTaxasRecebidas() + taxa
                );
            }
        }
    }

    private void cobrarFolhaSalarial(Jogador jogador) {

        long total = 0;

        for (Clube clube : jogador.getClubes()) {
            total += clube.getValorOriginal();
        }

        long valor = total / 100;

        System.out.println("Folha salarial: R$ " + valor / 100.0);

        financeiro.cobrar(jogador, null, valor);
    }

    private void pagarPremiacao(Jogador jogador) {

        long total = 0;

        for (Clube clube : jogador.getClubes()) {
            total += clube.getValorOriginal();
        }

        long valor = total * 2 / 100;

        jogador.setSaldo(jogador.getSaldo() + valor);

        System.out.println("Premiação recebida: R$ " + valor / 100.0);
    }
}