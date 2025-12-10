package projeto.estruturas;

import java.util.List;

/**
 * Interface genérica para estrutura de dados Árvore.
 * @param <K> Tipo da chave (deve ser comparável)
 * @param <V> Tipo do valor armazenado
 */
public interface Arvore<K extends Comparable<K>, V> {
    void inserir(K chave, V valor) throws Exception;
    V buscar(K chave);
    void remover(K chave);
    List<V> emOrdem(); // Retorna lista ordenada pela chave
}

