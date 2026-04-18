import java.util.ArrayList;

public class Restaurante extends Usuario {

    private String categoria;
    private ArrayList<Produto> cardapio;

    // ========== CONSTRUTOR ==========

    public Restaurante(String nome, String telefone, String categoria) {
        super(nome, telefone); // Chama construtor da superclasse
        setCategoria(categoria);
        this.cardapio = new ArrayList<>();
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public void exibirInfo() {
        super.exibirInfo(); // Chama método da superclasse
        System.out.println("Categoria: " + categoria);
        System.out.println("Produtos no cardápio: " + cardapio.size());
    }

    @Override
    public String getTipo() {
        return "Restaurante";
    }

    @Override
    public String toString() {
        return "Restaurante: " + nome + " | " + categoria + " | Tel: " + telefone;
    }

    // ========== SOBRECARGA DE MÉTODOS (OVERLOADING) ==========

    // Adicionar produto por objeto
    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido!");
        }
        cardapio.add(produto);
    }

    // Adicionar produto por nome e preço (sobrecarga — mesmo nome, parâmetros diferentes)
    public void adicionarProduto(String nome, double preco) {
        cardapio.add(new Produto(nome, preco));
    }

    // ========== MÉTODOS ESPECÍFICOS ==========

    public void exibirCardapio() {
        if (cardapio.isEmpty()) {
            System.out.println("Cardápio vazio.");
            return;
        }

        System.out.println("\n--- Cardápio: " + nome + " ---");
        for (int i = 0; i < cardapio.size(); i++) {
            System.out.println((i + 1) + ". " + cardapio.get(i));
        }
    }

    // ========== GETTERS E SETTERS ==========

    public ArrayList<Produto> getCardapio() {
        return cardapio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isEmpty()) {
            throw new IllegalArgumentException("Categoria não pode ser vazia!");
        }
        this.categoria = categoria;
    }
}
