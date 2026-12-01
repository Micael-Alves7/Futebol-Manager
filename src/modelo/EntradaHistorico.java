package modelo;

public class EntradaHistorico {

    private int rodada;
    private String nomeJogador;
    private int dado1;
    private int dado2;
    private String casaDestino;
    private String efeito;

    public EntradaHistorico(int rodada, String nomeJogador, int dado1, int dado2, String casaDestino, String efeito) {

        this.rodada = rodada;
        this.nomeJogador = nomeJogador;
        this.dado1 = dado1;
        this.dado2 = dado2;
        this.casaDestino = casaDestino;
        this.efeito = efeito;
    }

    public int getRodada() {
        return rodada;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public int getDado1() {
        return dado1;
    }

    public int getDado2() {
        return dado2;
    }

    public String getCasaDestino() {
        return casaDestino;
    }

    public String getEfeito() {
        return efeito;
    }
}
