package model;

public class Produto {

    private int id;
    private String nome;
    private double preco;

    // ========== CONSTRUTORES ==========

    public Produto() {
    }

    public Produto(String nome, double preco) {
        setNome(nome);
        setPreco(preco);
    }
    
    public Produto(int id, String nome, double preco) {
        this.id = id;
        setNome(nome);
        setPreco(preco);
    }

    // ========== GETTERS ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
