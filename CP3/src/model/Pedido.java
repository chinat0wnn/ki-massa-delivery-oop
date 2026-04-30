package model;

import java.util.ArrayList;

public class Pedido {

    private int id;
    private Cliente cliente;
    private Restaurante restaurante;
    private ArrayList<ItemPedido> itens;
    private Entregador entregador;
    private String status;
    private String cupom;

    // ========== CONSTRUTORES ==========

    public Pedido() {
        this.itens = new ArrayList<>();
        this.status = "CRIADO";
    }

    public Pedido(Cliente cliente, Restaurante restaurante) {
        setCliente(cliente);
        this.restaurante = restaurante;
        this.itens = new ArrayList<>();
        this.status = "CRIADO";
        this.cupom = null;
    }
    
    public Pedido(int id, Cliente cliente, Restaurante restaurante) {
        this.id = id;
        setCliente(cliente);
        this.restaurante = restaurante;
        this.itens = new ArrayList<>();
        this.status = "CRIADO";
        this.cupom = null;
    }

    // ========== ITENS ==========

    public void adicionarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("Item inválido!");
        }
        itens.add(item);
    }

    // ========== CÁLCULOS ==========

    public double calcularSubtotal() {
        double subtotal = 0;
        for (ItemPedido i : itens) {
            subtotal += i.getSubtotal();
        }
        return subtotal;
    }

    // Calcular total sem cupom
    public double calcularTotal() {
        double subtotal = calcularSubtotal();
        double desconto = cliente.calcularDesconto(subtotal);
        return subtotal - desconto + 8.00; // taxa fixa de entrega
    }

    // Calcular total com cupom (sobrecarga)
    public double calcularTotal(String cupom) {
        double subtotal = calcularSubtotal();
        double desconto = cliente.calcularDesconto(subtotal, cupom);
        return subtotal - desconto + 8.00;
    }

    // ========== ENTREGADOR ==========

    public void atribuirEntregador(Entregador entregador) {
        if (entregador == null) {
            throw new IllegalArgumentException("Entregador inválido!");
        }
        if (!entregador.isDisponivel()) {
            throw new RuntimeException("Entregador indisponível!");
        }

        this.entregador = entregador;
        entregador.realizarEntrega();
        this.status = "EM ENTREGA";
        System.out.println("🚚 Entregador " + entregador.getNome() + " atribuído ao pedido #" + id + "!");
    }

    // ========== FINALIZAÇÃO ==========

    public void finalizarPedido() {
        if (entregador != null) {
            entregador.finalizarEntrega();
        }
        this.status = "FINALIZADO";
        if(cliente != null) {
            cliente.adicionarPedido(this);
        }
    }

    // ========== CUPOM ==========

    public void setCupom(String cupom) {
        this.cupom = cupom;
    }

    public String getCupom() {
        return cupom;
    }

    // ========== GETTERS E SETTERS ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido!");
        }
        this.cliente = cliente;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public Entregador getEntregador() {
        return entregador;
    }

    public void setEntregador(Entregador entregador) {
        this.entregador = entregador;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    // ========== TO STRING ==========

    @Override
    public String toString() {
        double total;
        if (cupom != null && !cupom.isEmpty()) {
            total = calcularTotal(cupom);
        } else {
            total = calcularTotal();
        }
        return "Pedido #" + id + " | " + (cliente != null ? cliente.getNome() : "Sem cliente") + " | " + status + " | R$ " + String.format("%.2f", total);
    }
}
