package modelo;

public class Clube {

    private static final int MULT_INICIAL = 10;
    private static final int MULT_MAXIMO = 20;

    private String nome;
    private long valorOriginal;
    private long taxaBase;
    private Jogador proprietario;
    private int multiplicador = MULT_INICIAL;
    private long maiorTaxaCobrada;

    public Clube(String nome, long valorOriginal, long taxaBase) {
        this.nome = nome;
        this.valorOriginal = valorOriginal;
        this.taxaBase = taxaBase;
        this.proprietario = null;
        this.maiorTaxaCobrada = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getValorOriginal() {
        return valorOriginal;
    }

    public void setValorOriginal(long valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    public long getTaxaBase() {
        return taxaBase;
    }

    public void setTaxaBase(long taxaBase) {
        this.taxaBase = taxaBase;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    public int getMultiplicador() {
        return multiplicador;
    }

    public void aumentarMultiplicador() {
        if (multiplicador < MULT_MAXIMO) {
            multiplicador++;
        }
    }

    public void resetarMultiplicador() {
        multiplicador = MULT_INICIAL;
    }

    public long calcularTaxaMando() {
        return Math.round(taxaBase * multiplicador / 10.0);
    }

    public void registrarTaxaCobrada(long taxa) {
        if (taxa > maiorTaxaCobrada) {
            maiorTaxaCobrada = taxa;
        }
    }

    public long getMaiorTaxaCobrada() {
        return maiorTaxaCobrada;
    }
}