package projeto.model;

import projeto.annotation.InfoAutor;

/**
 * Classe base abstrata para o domínio de produtos.
 * Implementa Comparable para permitir ordenação natural (pelo ID).
 */
@InfoAutor(nome = "Yuri", data = "05/12/2025")
public abstract class Produto implements Comparable<Produto> {
    private Integer id;
    private String nome;
    private Double preco;

    public Produto(Integer id, String nome, Double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public abstract String getDescricaoCompleta();

    @Override
    public int compareTo(Produto outro) {
        return this.id.compareTo(outro.id);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Preço: R$ %.2f", id, nome, preco);
    }
}
