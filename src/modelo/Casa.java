package modelo;

public class Casa {

    private TipoCasa tipo;
    private String nome;
    private Clube clube;

    public Casa(TipoCasa tipo, String nome) {
        this.tipo = tipo;
        this.nome = nome;
        this.clube = null;
    }

    public Casa(Clube clube) {
        this.tipo = TipoCasa.CLUBE;
        this.nome = clube.getNome();
        this.clube = clube;
    }

    public TipoCasa getTipo() {
        return tipo;
    }

    public void setTipo(TipoCasa tipo) {
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Clube getClube() {
        return clube;
    }

    public void setClube(Clube clube) {
        this.clube = clube;
    }
}
