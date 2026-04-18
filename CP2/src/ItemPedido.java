public class ItemPedido {

    private Produto produto;
    private int quantidade;

    // ========== CONSTRUTOR ==========

    public ItemPedido(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido!");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero!");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    // ========== MÉTODOS ==========

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    // ========== GETTERS ==========

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // ========== TO STRING ==========

    @Override
    public String toString() {
        return produto.getNome() + " x" + quantidade + " = R$ " + String.format("%.2f", getSubtotal());
    }
}
