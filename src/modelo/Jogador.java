package modelo;

import estruturas.NoDuplo;
import java.util.ArrayList;
import java.util.List;
public class Jogador {

    private String nome;
    private long saldo;
    private NoDuplo<Casa> posicao;
    private final List<Clube> clubes = new ArrayList<>();
    private int temporadas;
    private int voltasPendentes;
    private StatusJogador status = StatusJogador.ATIVO;
    private long totalTaxasRecebidas;
    private int ordemEliminacao;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getSaldo() {
        return saldo;
    }

    public void setSaldo(long saldo) {
        this.saldo = saldo;
    }

    public NoDuplo<Casa> getPosicao() {
        return posicao;
    }

    public void setPosicao(NoDuplo<Casa> posicao) {
        this.posicao = posicao;
    }

    public List<Clube> getClubes() {
        return clubes;
    }

    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }

    public void removerClube(Clube clube) {
        clubes.remove(clube);
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    public void setVoltasPendentes(int voltasPendentes) {
        this.voltasPendentes = voltasPendentes;
    }

    public StatusJogador getStatus() {
        return status;
    }

    public void setStatus(StatusJogador status) {
        this.status = status;
    }

    public long getTotalTaxasRecebidas() {
        return totalTaxasRecebidas;
    }

    public void setTotalTaxasRecebidas(long totalTaxasRecebidas) {
        this.totalTaxasRecebidas = totalTaxasRecebidas;
    }

    public int getOrdemEliminacao() {
        return ordemEliminacao;
    }

    public void setOrdemEliminacao(int ordemEliminacao) {
        this.ordemEliminacao = ordemEliminacao;
    }

    public long calcularPatrimonioTotal() {
        long patrimonio = saldo;

        for (Clube clube : clubes) {
            patrimonio += clube.getValorOriginal();
        }

        return patrimonio;
    }
}
