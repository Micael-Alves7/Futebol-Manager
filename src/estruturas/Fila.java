package estruturas;

public class Fila<T> {

    private NoDuplo<T> inicio;
    private NoDuplo<T> fim;
    private int tamanho;

    public Fila() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void enfileirar(T elemento) {

        NoDuplo<T> novo = new NoDuplo<>(elemento);

        if (estaVazia()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }

        tamanho++;
    }

    public T desenfileirar() {

        if (estaVazia()) {
            return null;
        }

        T elemento = inicio.getElemento();

        inicio = inicio.getProximo();

        tamanho--;

        if (inicio == null) {
            fim = null;
        }

        return elemento;
    }

    public T consultarInicio() {

        if (estaVazia()) {
            return null;
        }

        return inicio.getElemento();
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int getTamanho() {
        return tamanho;
    }
}
