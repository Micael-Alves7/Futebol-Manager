package modelo;
import estruturas.NoDuplo;
import java.util.ArrayList;

public class Jogador {

    private String nome;
    private long saldo;
    private NoDuplo<Casa> posicao;
    private ArrayList<Clube> clubes;
    private int temporadasCompletas;
    private int voltasPendentes;
    private StatusJogador status;
    private long totalTaxasRecebidas;
    private int ordemEliminacao;

    public Jogador() {

        clubes = new ArrayList<>();
        status = StatusJogador.ATIVO;
        saldo = new Configuracao().getSaldoInicial();
        temporadasCompletas = 0;
        voltasPendentes = 0;
        totalTaxasRecebidas = 0;
        ordemEliminacao = 0;
    }

    public Jogador(String nome) {

        this();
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

    public ArrayList<Clube> getClubes() {
        return clubes;
    }

    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }

    public int getTemporadasCompletas() {
        return temporadasCompletas;
    }

    public void setTemporadasCompletas(int temporadasCompletas) {
        this.temporadasCompletas = temporadasCompletas;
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

    public long calcularPatrimonio() {

        long patrimonio = saldo;

        for (Clube clube : clubes) {
            patrimonio += clube.getValorOriginal();
        }

        return patrimonio;
    }
}
