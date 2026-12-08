package jogo;

import estruturas.NoDuplo;
import modelo.Casa;
import modelo.Configuracao;
import modelo.Jogador;
import modelo.TipoCasa;
import modelo.StatusJogador;

public class Movimentacao {

    private EfeitosCasa efeitosCasa;

    public Movimentacao() {
        this(new Baralho(), new java.util.ArrayList<>());
    }

    public Movimentacao(Baralho baralho, java.util.ArrayList<Jogador> jogadores) {
        efeitosCasa = new EfeitosCasa(baralho, jogadores, this);
    }

    public void avancar(Jogador jogador, int quantidade) {
        moverParaFrente(jogador, quantidade, true);
    }

    public void avancarSemEfeito(Jogador jogador, int quantidade) {
        moverParaFrente(jogador, quantidade, false);
    }

    private void moverParaFrente(Jogador jogador, int quantidade, boolean aplicarCarta) {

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

    private void moverParaTras(Jogador jogador, int quantidade, boolean aplicarCarta) {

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

        if (jogador == null || jogador.getPosicao() == null) {
            return null;
        }

        return jogador.getPosicao().getElemento();
    }
}