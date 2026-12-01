
package estruturas;

public class TestePilha {

    public static void main(String[] args) {

        Pilha<String> pilha = new Pilha<>();

        pilha.empilhar("Carta 1");
        pilha.empilhar("Carta 2");
        pilha.empilhar("Carta 3");

        System.out.println("Topo: " + pilha.consultarTopo());

        System.out.println("Removida: " + pilha.desempilhar());
        System.out.println("Removida: " + pilha.desempilhar());

        System.out.println("Novo topo: " + pilha.consultarTopo());

        System.out.println("Tamanho: " + pilha.getTamanho());
    }
}
