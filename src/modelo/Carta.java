package modelo;

public class Carta {

    private final int numero;
    private final String descricao;
    private final TipoCarta tipo;
    private final long valor;

    public Carta(int numero, String descricao, TipoCarta tipo, long valor) {
        this.numero = numero;
        this.descricao = descricao;
        this.tipo = tipo;
        this.valor = valor;
    }

    public int getNumero() {
        return numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoCarta getTipo() {
        return tipo;
    }

    public long getValor() {
        return valor;
    }
}
