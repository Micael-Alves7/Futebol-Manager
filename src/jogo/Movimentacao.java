package jogo;

import estruturas.NoDuplo;
import modelo.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Movimentacao {

    private EfeitosCasa efeitosCasa;

    public Movimentacao() {
        this(new Baralho(), new ArrayList<>(), new Scanner(System.in));
    }

    public Movimentacao(Baralho baralho, ArrayList<Jogador> jogadores) {
        this(baralho, jogadores, new Scanner(System.in));
    }

    public Movimentacao(Baralho baralho, ArrayList<Jogador> jogadores,
                        Scanner scanner) {

        efeitosCasa = new EfeitosCasa(baralho, jogadores, this, scanner);
    }

    public void avancar(Jogador jogador, int quantidade) {
        moverParaFrente(jogador, quantidade, true);
    }

    public void avancarSemEfeito(Jogador jogador, int quantidade) {
        moverParaFrente(jogador, quantidade, false);
    }

    private void moverParaFrente(Jogador jogador, int quantidade,
                                 boolean aplicarCarta) {

        if (jogador == null || jogador.getPosicao() == null) return;
        if (jogador.getStatus() == StatusJogador.ELIMINADO) return;

        NoDuplo<Casa> atual = jogador.getPosicao();

        for (int i = 0; i < quantidade; i++) {

            atual = atual.getProximo();

            if (atual.getElemento().getTipo() == TipoCasa.INICIO) {

                jogador.setTemporadasCompletas(
                        jogador.getTemporadasCompletas() + 1
                );

                if (jogador.getVoltasPendentes() > 0) {

                    jogador.setVoltasPendentes(
                            jogador.getVoltasPendentes() - 1
                    );

                    System.out.println("Volta pendente quitada. Sem patrocínio.");

                } else {

                    Configuracao configuracao = new Configuracao();

                    jogador.setSaldo(
                            jogador.getSaldo() + configuracao.getPatrocinio()
                    );

                    System.out.println("Patrocínio recebido!");
                }
            }
        }

        jogador.setPosicao(atual);

        Casa destino = atual.getElemento();

        System.out.println("Jogador chegou em: " + destino.getNome());

        if (aplicarCarta || destino.getTipo() != TipoCasa.SORTE_REVES) {
            efeitosCasa.aplicarEfeito(jogador, destino);
        }
    }

    public void retroceder(Jogador jogador, int quantidade) {
        moverParaTras(jogador, quantidade, true);
    }

    public void retrocederSemEfeito(Jogador jogador, int quantidade) {
        moverParaTras(jogador, quantidade, false);
    }

    private void moverParaTras(Jogador jogador, int quantidade,
                               boolean aplicarCarta) {

        if (jogador == null || jogador.getPosicao() == null) return;
        if (jogador.getStatus() == StatusJogador.ELIMINADO) return;

        NoDuplo<Casa> atual = jogador.getPosicao();

        for (int i = 0; i < quantidade; i++) {

            if (atual.getElemento().getTipo() == TipoCasa.INICIO) {
                jogador.setVoltasPendentes(
                        jogador.getVoltasPendentes() + 1
                );
            }

            atual = atual.getAnterior();
        }

        jogador.setPosicao(atual);

        Casa destino = atual.getElemento();

        System.out.println("Jogador retrocedeu para: " + destino.getNome());

        if (aplicarCarta || destino.getTipo() != TipoCasa.SORTE_REVES) {
            efeitosCasa.aplicarEfeito(jogador, destino);
        }
    }

    public Casa consultarCasaAtual(Jogador jogador) {

        if (jogador == null || jogador.getPosicao() == null) return null;

        return jogador.getPosicao().getElemento();
    }

    public static class EfeitosCasa {

        private SistemaFinanceiro financeiro;
        private Baralho baralho;
        private ArrayList<Jogador> jogadores;
        private Movimentacao movimentacao;
        private Scanner scanner;

        public EfeitosCasa(Baralho baralho, ArrayList<Jogador> jogadores,
                           Movimentacao movimentacao, Scanner scanner) {

            financeiro = new SistemaFinanceiro();
            this.baralho = baralho;
            this.jogadores = jogadores;
            this.movimentacao = movimentacao;
            this.scanner = scanner;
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

                    String resposta;

                    do {
                        System.out.print("Deseja comprar este clube? (S/N): ");
                        resposta = scanner.nextLine().trim();

                        if (!resposta.equalsIgnoreCase("S")
                                && !resposta.equalsIgnoreCase("N")) {
                            System.out.println("Digite S para sim ou N para não.");
                        }

                    } while (!resposta.equalsIgnoreCase("S")
                            && !resposta.equalsIgnoreCase("N"));

                    if (resposta.equalsIgnoreCase("S")) {

                        jogador.setSaldo(jogador.getSaldo() - clube.getValorOriginal());
                        jogador.adicionarClube(clube);
                        clube.setProprietario(jogador);

                        System.out.println(jogador.getNome()
                                + " comprou " + clube.getNome());

                    } else {
                        System.out.println("O jogador decidiu não comprar o clube.");
                    }

                } else {
                    System.out.println("Saldo insuficiente para comprar o clube.");
                }

            } else if (clube.getProprietario() != jogador) {

                clube.aumentarMultiplicador();

                long taxa = clube.calcularTaxaMando();

                clube.registrarTaxaCobrada(taxa);

                Jogador proprietario = clube.getProprietario();
                long saldoAntes = proprietario.getSaldo();

                System.out.println("Clube pertence a " + proprietario.getNome());
                System.out.println("Taxa de mando: R$ " + taxa / 100.0);

                financeiro.cobrar(jogador, proprietario, taxa);

                long valorRecebido = proprietario.getSaldo() - saldoAntes;

                if (valorRecebido > 0) {
                    proprietario.setTotalTaxasRecebidas(
                            proprietario.getTotalTaxasRecebidas() + valorRecebido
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
}