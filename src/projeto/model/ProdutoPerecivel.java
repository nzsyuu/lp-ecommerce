package projeto.model;

/**
 * Subclasse representando produtos perecíveis.
 */
public class ProdutoPerecivel extends Produto {
    private String dataValidade;

    public ProdutoPerecivel(Integer id, String nome, Double preco, String dataValidade) {
        super(id, nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    @Override
    public String getDescricaoCompleta() {
        return String.format("[PERECÍVEL] %s - Validade: %s", super.toString(), dataValidade);
    }
}

