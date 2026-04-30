package model;

public class ItemPedido {

    private int id;
    private Produto produto;
    private int quantidade;

    // ========== CONSTRUTORES ==========

    public ItemPedido() {
    }

    public ItemPedido(Produto produto, int quantidade) {
        setProduto(produto);
        setQuantidade(quantidade);
    }

    // ========== CÁLCULO ==========

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    // ========== GETTERS E SETTERS ==========
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido!");
        }
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero!");
        }
        this.quantidade = quantidade;
    }

    // ========== TO STRING ==========

    @Override
    public String toString() {
        return quantidade + "x " + produto.getNome() + " - R$ " + String.format("%.2f", getSubtotal());
    }
}
