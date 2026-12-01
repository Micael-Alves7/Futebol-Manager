package estruturas;

public class Pilha<T> {

    private NoDuplo<T> topo;
    private int tamanho;

    public Pilha() {
        topo = null;
        tamanho = 0;
    }

    public void empilhar(T elemento) {

        NoDuplo<T> novo = new NoDuplo<>(elemento);

        novo.setProximo(topo);
        topo = novo;

        tamanho++;
    }

    public T desempilhar() {

        if (estaVazia()) {
            return null;
        }

        T elemento = topo.getElemento();

        topo = topo.getProximo();

        tamanho--;

        return elemento;
    }

    public T consultarTopo() {

        if (estaVazia()) {
            return null;
        }

        return topo.getElemento();
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int getTamanho() {
        return tamanho;
    }
}
