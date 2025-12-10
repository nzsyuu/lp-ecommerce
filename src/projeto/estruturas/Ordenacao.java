package projeto.estruturas;

import java.util.Comparator;
import java.util.List;

/**
 * Interface para algoritmos de ordenação.
 * @param <T> Tipo dos elementos a serem ordenados
 */
public interface Ordenacao<T> {
    void ordenar(List<T> lista, Comparator<T> comparador);
}

