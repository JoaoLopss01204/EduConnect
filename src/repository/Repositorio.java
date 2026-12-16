package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Repositorio<T> {
    private final List<T> dados = new ArrayList<>();

    public void adicionar(T item) {
        if (item == null) throw new IllegalArgumentException("Não é possível armazenar item nulo.");
        dados.add(item);
    }

    public List<T> listar() { return new ArrayList<>(dados); }

    public T buscar(int indice) {
        if (indice < 0 || indice >= dados.size()) return null;
        return dados.get(indice);
    }

    public boolean remover(T item) { return dados.remove(item); }
    public void removerSe(Predicate<T> criterio) { dados.removeIf(criterio); }
    public int tamanho() { return dados.size(); }
}
