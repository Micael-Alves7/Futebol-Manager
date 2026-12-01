
package estruturas;

public class ListaDuplaCircular<T> {

    private NoDuplo<T> inicio;
    private int tamanho;

    public ListaDuplaCircular() {
        inicio = null;
        tamanho = 0;
    }

    public void inserirFim(T elemento) {

        NoDuplo<T> novo = new NoDuplo<>(elemento);

        if (inicio == null) {

            inicio = novo;

            novo.setProximo(novo);
            novo.setAnterior(novo);

        } else {

            NoDuplo<T> ultimo = inicio.getAnterior();

            novo.setProximo(inicio);
            novo.setAnterior(ultimo);

            ultimo.setProximo(novo);
            inicio.setAnterior(novo);
        }

        tamanho++;
    }

    public NoDuplo<T> getInicio() {
        return inicio;
    }

    public int getTamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }
}
