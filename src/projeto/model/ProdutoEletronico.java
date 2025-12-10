package projeto.model;

import projeto.annotation.InfoAutor;

/**
 * Subclasse representando produtos eletrônicos.
 */
@InfoAutor(nome = "Yuri", data = "05/12/2025")
public class ProdutoEletronico extends Produto {
    private Integer voltagem; // ex: 110, 220

    public ProdutoEletronico(Integer id, String nome, Double preco, Integer voltagem) {
        super(id, nome, preco);
        this.voltagem = voltagem;
    }

    public Integer getVoltagem() {
        return voltagem;
    }

    @Override
    public String getDescricaoCompleta() {
        return String.format("[ELETRÔNICO] %s - Voltagem: %dV", super.toString(), voltagem);
    }
}

