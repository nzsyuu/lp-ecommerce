package projeto.estruturas;

import projeto.exception.NegocioException;
import java.util.ArrayList;
import java.util.List;

public class ArvoreBinariaBusca<K extends Comparable<K>, V> implements Arvore<K, V> {

    private class No {
        K chave;
        V valor;
        No esquerda, direita;

        public No(K chave, V valor) {
            this.chave = chave;
            this.valor = valor;
        }
    }

    private No raiz;

    @Override
    public void inserir(K chave, V valor) throws NegocioException {
        raiz = inserirRecursivo(raiz, chave, valor);
    }

    private No inserirRecursivo(No atual, K chave, V valor) throws NegocioException {
        if (atual == null) {
            return new No(chave, valor);
        }

        int comparacao = chave.compareTo(atual.chave);

        if (comparacao < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, chave, valor);
        } else if (comparacao > 0) {
            atual.direita = inserirRecursivo(atual.direita, chave, valor);
        } else {
            throw new NegocioException("Erro: Chave duplicada na árvore: " + chave);
        }

        return atual;
    }

    @Override
    public V buscar(K chave) {
        return buscarRecursivo(raiz, chave);
    }

    private V buscarRecursivo(No atual, K chave) {
        if (atual == null) {
            return null;
        }

        int comparacao = chave.compareTo(atual.chave);

        if (comparacao == 0) {
            return atual.valor;
        } else if (comparacao < 0) {
            return buscarRecursivo(atual.esquerda, chave);
        } else {
            return buscarRecursivo(atual.direita, chave);
        }
    }

    @Override
    public void remover(K chave) {
        raiz = removerRecursivo(raiz, chave);
    }

    private No removerRecursivo(No atual, K chave) {
        if (atual == null) {
            return null;
        }

        int comparacao = chave.compareTo(atual.chave);

        if (comparacao < 0) {
            atual.esquerda = removerRecursivo(atual.esquerda, chave);
        } else if (comparacao > 0) {
            atual.direita = removerRecursivo(atual.direita, chave);
        } else {
            if (atual.esquerda == null) return atual.direita;
            if (atual.direita == null) return atual.esquerda;

            No menorSucessor = encontrarMenor(atual.direita);
            atual.chave = menorSucessor.chave;
            atual.valor = menorSucessor.valor;
            atual.direita = removerRecursivo(atual.direita, menorSucessor.chave);
        }
        return atual;
    }

    private No encontrarMenor(No no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }

    @Override
    public List<V> emOrdem() {
        List<V> lista = new ArrayList<>();
        percorrerEmOrdem(raiz, lista);
        return lista;
    }

    private void percorrerEmOrdem(No no, List<V> lista) {
        if (no != null) {
            percorrerEmOrdem(no.esquerda, lista);
            lista.add(no.valor);
            percorrerEmOrdem(no.direita, lista);
        }
    }
}

