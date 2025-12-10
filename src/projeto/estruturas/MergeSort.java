package projeto.estruturas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Implementação do algoritmo MergeSort para listas genéricas.
 */
public class MergeSort<T> implements Ordenacao<T> {

    @Override
    public void ordenar(List<T> lista, Comparator<T> comparador) {
        if (lista == null || lista.size() <= 1) {
            return;
        }
        
        List<T> ordenada = mergeSort(lista, comparador);
        lista.clear();
        lista.addAll(ordenada);
    }

    private List<T> mergeSort(List<T> lista, Comparator<T> comparador) {
        if (lista.size() <= 1) {
            return lista;
        }

        int meio = lista.size() / 2;
        
        List<T> esquerda = new ArrayList<>(lista.subList(0, meio));
        List<T> direita = new ArrayList<>(lista.subList(meio, lista.size()));

        return merge(
            mergeSort(esquerda, comparador), 
            mergeSort(direita, comparador), 
            comparador
        );
    }

    private List<T> merge(List<T> esquerda, List<T> direita, Comparator<T> comparador) {
        List<T> resultado = new ArrayList<>();
        int i = 0, j = 0;

        while (i < esquerda.size() && j < direita.size()) {
            if (comparador.compare(esquerda.get(i), direita.get(j)) <= 0) {
                resultado.add(esquerda.get(i));
                i++;
            } else {
                resultado.add(direita.get(j));
                j++;
            }
        }

        while (i < esquerda.size()) {
            resultado.add(esquerda.get(i));
            i++;
        }
        while (j < direita.size()) {
            resultado.add(direita.get(j));
            j++;
        }

        return resultado;
    }
}

