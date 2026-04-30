package model;

import java.util.ArrayList;

public class Cliente extends Usuario {

    private String endereco;
    private String cpf; // Adicionado para bater com o exemplo do professor
    private String email; // Adicionado para bater com o exemplo do professor
    private ArrayList<Pedido> historicoPedidos;

    // ========== CONSTRUTORES ==========

    public Cliente() {
        super("", "");
        this.historicoPedidos = new ArrayList<>();
    }

    public Cliente(String nome, String telefone, String endereco) {
        super(nome, telefone);
        setEndereco(endereco);
        this.historicoPedidos = new ArrayList<>();
    }
    
    public Cliente(int id, String nome, String telefone, String email, String cpf, String endereco) {
        super(id, nome, telefone);
        setEmail(email);
        setCpf(cpf);
        setEndereco(endereco);
        this.historicoPedidos = new ArrayList<>();
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public String getTipo() {
        return "Cliente";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("CPF: " + (cpf != null ? cpf : "Não informado"));
        System.out.println("Email: " + (email != null ? email : "Não informado"));
        System.out.println("Endereço: " + endereco);
        System.out.println("Total de pedidos: " + historicoPedidos.size());
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + " | Tel: " + telefone + " | End: " + endereco;
    }

    // ========== CÁLCULOS E DESCONTOS ==========

    public double calcularDesconto(double valor) {
        if (valor > 300) return valor * 0.15;
        if (valor > 200) return valor * 0.10;
        if (valor > 100) return valor * 0.05;
        return 0;
    }

    public double calcularDesconto(double valor, String cupom) {
        double desconto = calcularDesconto(valor);
        if (cupom != null && cupom.equalsIgnoreCase("KIMASSA10")) {
            desconto += valor * 0.10; // 10% extra
        }
        return desconto;
    }

    // ========== MÉTODOS ESPECÍFICOS ==========

    public void adicionarPedido(Pedido pedido) {
        historicoPedidos.add(pedido);
    }

    // ========== GETTERS E SETTERS ==========

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser vazio!");
        }
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Pedido> getHistoricoPedidos() {
        return historicoPedidos;
    }
}
