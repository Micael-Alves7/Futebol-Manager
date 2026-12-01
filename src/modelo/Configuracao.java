package modelo;

public class Configuracao {

    private long saldoInicial = 200000000L;
    private long patrocinio = 10000000L;
    private int maxRodadas = 60;
    private int capacidadeHistorico = 10;
    private boolean usarSemente = false;
    private long semente = 0;

    public long getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(long saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public long getPatrocinio() {
        return patrocinio;
    }

    public void setPatrocinio(long patrocinio) {
        this.patrocinio = patrocinio;
    }

    public int getMaxRodadas() {
        return maxRodadas;
    }

    public void setMaxRodadas(int maxRodadas) {
        this.maxRodadas = maxRodadas;
    }

    public int getCapacidadeHistorico() {
        return capacidadeHistorico;
    }

    public void setCapacidadeHistorico(int capacidadeHistorico) {
        this.capacidadeHistorico = capacidadeHistorico;
    }

    public boolean isUsarSemente() {
        return usarSemente;
    }

    public void setUsarSemente(boolean usarSemente) {
        this.usarSemente = usarSemente;
    }

    public long getSemente() {
        return semente;
    }

    public void setSemente(long semente) {
        this.semente = semente;
    }
}
