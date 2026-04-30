package model;

import java.util.ArrayList;

public class Restaurante extends Usuario {

    private String tipoComida;
    private ArrayList<Produto> cardapio;

    // ========== CONSTRUTORES ==========

    public Restaurante() {
        super("", "");
        this.cardapio = new ArrayList<>();
    }

    public Restaurante(String nome, String telefone, String tipoComida) {
        super(nome, telefone);
        setTipoComida(tipoComida);
        this.cardapio = new ArrayList<>();
    }
    
    public Restaurante(int id, String nome, String telefone, String tipoComida) {
        super(id, nome, telefone);
        setTipoComida(tipoComida);
        this.cardapio = new ArrayList<>();
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public String getTipo() {
        return "Restaurante";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Especialidade: " + tipoComida);
        System.out.println("Itens no cardápio: " + cardapio.size());
    }

    // ========== MÉTODOS ESPECÍFICOS ==========

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido!");
        }
        cardapio.add(produto);
    }

    public void exibirCardapio() {
        System.out.println("\n--- Cardápio: " + nome + " ---");
        if (cardapio.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            for (Produto p : cardapio) {
                System.out.println(p);
            }
        }
        System.out.println("-------------------------");
    }

    // ========== GETTERS E SETTERS ==========

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        if (tipoComida == null || tipoComida.isEmpty()) {
            throw new IllegalArgumentException("Tipo de comida não pode ser vazio!");
        }
        this.tipoComida = tipoComida;
    }

    public ArrayList<Produto> getCardapio() {
        return cardapio;
    }
}
