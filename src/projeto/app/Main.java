package projeto.app;

import projeto.annotation.InfoAutor;
import projeto.estruturas.Arvore;
import projeto.estruturas.ArvoreBinariaBusca;
import projeto.estruturas.MergeSort;
import projeto.estruturas.Ordenacao;
import projeto.exception.NegocioException;
import projeto.model.Produto;
import projeto.model.ProdutoEletronico;
import projeto.model.ProdutoPerecivel;
import projeto.repositorio.Repositorio;
import projeto.repositorio.RepositorioHash;

import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== INÍCIO DO PROGRAMA ===\n");

        lerInfoAutor(Produto.class);
        lerInfoAutor(ProdutoEletronico.class);

        Arvore<Produto, Produto> arvoreProdutos = new ArvoreBinariaBusca<>();
        Repositorio<Produto, Integer> repoHash = new RepositorioHash<>(Produto::getId);

        Produto p1 = new ProdutoEletronico(10, "Notebook Gamer", 4500.00, 220);
        Produto p2 = new ProdutoPerecivel(5, "Iogurte", 5.50, "20/12/2025");
        Produto p3 = new ProdutoEletronico(15, "Mouse Sem Fio", 150.00, 110);
        Produto p4 = new ProdutoPerecivel(2, "Queijo Minas", 25.00, "10/12/2025");
        Produto p5 = new ProdutoEletronico(8, "Teclado Mecânico", 350.00, 110);

        try {
            System.out.println("\n=== INSERINDO NA ÁRVORE (ABB) ===");
            
            inserirNaArvore(arvoreProdutos, p1);
            inserirNaArvore(arvoreProdutos, p2);
            inserirNaArvore(arvoreProdutos, p3);
            inserirNaArvore(arvoreProdutos, p4);
            inserirNaArvore(arvoreProdutos, p5);

            System.out.println("\n>> Tentando inserir ID duplicado (ID 10)...");
            Produto duplicado = new ProdutoEletronico(10, "Notebook Clone", 1000.00, 220);
            arvoreProdutos.inserir(duplicado, duplicado);

        } catch (NegocioException e) {
            System.out.println("ERRO DE NEGÓCIO CAPTURADO: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERRO GENÉRICO: " + e.getMessage());
        }

        System.out.println("\n=== LISTAGEM DA ÁRVORE (EM-ORDEM / PELO ID) [READ] ===");
        List<Produto> listaDaArvore = arvoreProdutos.emOrdem();
        listaDaArvore.forEach(p -> System.out.println(p.getDescricaoCompleta()));

        System.out.println("\n=== REMOÇÃO NA ÁRVORE (DELETE) ===");
        Produto chaveRemover = new ProdutoEletronico(5, "", 0.0, 0);
        arvoreProdutos.remover(chaveRemover);
        System.out.println("Árvore após remover produto de ID 5:");
        arvoreProdutos.emOrdem().forEach(p -> System.out.println(p.getDescricaoCompleta()));

        System.out.println("\n=== BUSCA NA ÁRVORE ===");
        Produto busca = new ProdutoEletronico(15, "", 0.0, 0);
        Produto encontrado = arvoreProdutos.buscar(busca);
        System.out.println("Buscando ID 15: " + (encontrado != null ? encontrado.getDescricaoCompleta() : "Não encontrado"));

        System.out.println("\n=== ORDENAÇÃO MERGESORT (POR PREÇO) ===");
        Ordenacao<Produto> mergeSort = new MergeSort<>();
        List<Produto> listaParaOrdenar = listaDaArvore; 
        Comparator<Produto> comparadorPreco = Comparator.comparing(Produto::getPreco);
        mergeSort.ordenar(listaParaOrdenar, comparadorPreco);
        listaParaOrdenar.forEach(p -> System.out.println(p.getDescricaoCompleta()));

        System.out.println("\n=== REPOSITÓRIO HASH (CRUD) ===");

        repoHash.adicionar(p1);
        repoHash.adicionar(p2);

        System.out.println("\nListando todos do repositório (READ):");
        repoHash.listarTodos().forEach(p -> System.out.println(p.getDescricaoCompleta()));

        System.out.println("\nAtualizando produto com ID 10 (UPDATE):");
        Produto p1Atualizado = new ProdutoEletronico(10, "Notebook Gamer (Atualizado)", 4300.00, 220);
        repoHash.adicionar(p1Atualizado);
        repoHash.listarTodos().forEach(p -> System.out.println(p.getDescricaoCompleta()));

        System.out.println("\nRemovendo produto com ID 5 (DELETE):");
        repoHash.remover(5);
        repoHash.listarTodos().forEach(p -> System.out.println(p.getDescricaoCompleta()));
        
        System.out.println("\n=== FIM DO PROGRAMA ===");
    }

    private static void inserirNaArvore(Arvore<Produto, Produto> arvore, Produto p) throws Exception {
        arvore.inserir(p, p);
        System.out.println("Inserido: " + p.getNome() + " (ID " + p.getId() + ")");
    }

    private static void lerInfoAutor(Class<?> clazz) {
        if (clazz.isAnnotationPresent(InfoAutor.class)) {
            InfoAutor info = clazz.getAnnotation(InfoAutor.class);
            System.out.println("Classe: " + clazz.getSimpleName() + " | Autor: " + info.nome() + " | Data: " + info.data());
        }
    }
}

