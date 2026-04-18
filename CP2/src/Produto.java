public class Produto {

    private static int contador = 0;
    private int id;
    private String nome;
    private double preco;

    // ========== CONSTRUTOR ==========

    public Produto(String nome, double preco) {
        contador++;
        this.id = contador;
        setNome(nome);
        setPreco(preco);
    }

    // ========== GETTERS ==========

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // ========== SETTERS COM VALIDAÇÃO ==========

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio!");
        }
        this.nome = nome;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero!");
        }
        this.preco = preco;
    }

    // ========== TO STRING ==========

    @Override
    public String toString() {
        return nome + " - R$ " + String.format("%.2f", preco);
    }
}
