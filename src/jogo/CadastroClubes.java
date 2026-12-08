package jogo;

import modelo.Clube;
import java.util.ArrayList;

public class CadastroClubes {

    private ArrayList<Clube> clubes;
    private static final int LIMITE_CLUBES = 40;

    public CadastroClubes() {
        clubes = new ArrayList<>();
    }

    public void carregarClubesIniciais() {

        cadastrar(new Clube("Santos", 20000000L, 2000000L));
        cadastrar(new Clube("Bahia", 28000000L, 2800000L));
        cadastrar(new Clube("Fortaleza", 31000000L, 3100000L));
        cadastrar(new Clube("Vasco da Gama", 35000000L, 3500000L));
        cadastrar(new Clube("Fluminense", 40000000L, 4000000L));
        cadastrar(new Clube("Botafogo", 45000000L, 4500000L));
        cadastrar(new Clube("Cruzeiro", 50000000L, 5000000L));
        cadastrar(new Clube("Atlético Mineiro", 55000000L, 5500000L));
        cadastrar(new Clube("Grêmio", 60000000L, 6000000L));
        cadastrar(new Clube("Internacional", 65000000L, 6500000L));
        cadastrar(new Clube("Corinthians", 85000000L, 8500000L));
        cadastrar(new Clube("São Paulo", 90000000L, 9000000L));
        cadastrar(new Clube("Palmeiras", 95000000L, 9500000L));
        cadastrar(new Clube("Flamengo", 100000000L, 10000000L));
    }

    public boolean cadastrar(Clube clube) {

        if (clube == null) {
            return false;
        }

        if (clubes.size() >= LIMITE_CLUBES) {
            return false;
        }

        if (buscarPorNome(clube.getNome()) != null) {
            return false;
        }

        clubes.add(clube);

        return true;
    }

    public void listar() {

        if (clubes.isEmpty()) {
            System.out.println("Nenhum clube cadastrado.");
            return;
        }

        System.out.println("=== CLUBES CADASTRADOS ===");

        for (Clube clube : clubes) {

            System.out.println("Nome: " + clube.getNome());
            System.out.println("Valor: R$ " + clube.getValorOriginal() / 100.0);
            System.out.println("Taxa base: R$ " + clube.getTaxaBase() / 100.0);
            System.out.println("-------------------------");
        }
    }

    public Clube buscarPorNome(String nome) {

        for (Clube clube : clubes) {

            if (clube.getNome().equalsIgnoreCase(nome)) {
                return clube;
            }
        }

        return null;
    }

    public boolean atualizar(String nomeAtual, String novoNome,
                             long novoValor, long novaTaxa) {

        Clube clube = buscarPorNome(nomeAtual);

        if (clube == null || novoNome == null || novoNome.trim().isEmpty()) {
            return false;
        }

        Clube clubeExistente = buscarPorNome(novoNome);

        if (clubeExistente != null && clubeExistente != clube) {
            return false;
        }

        clube.setNome(novoNome);
        clube.setValorOriginal(novoValor);
        clube.setTaxaBase(novaTaxa);

        return true;
    }

    public boolean remover(String nome) {

        Clube clube = buscarPorNome(nome);

        if (clube == null) {
            return false;
        }

        clubes.remove(clube);

        return true;
    }

    public int getQuantidade() {
        return clubes.size();
    }

    public ArrayList<Clube> getClubes() {
        return new ArrayList<>(clubes);
    }
}
