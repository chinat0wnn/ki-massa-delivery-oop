import java.util.ArrayList;

public class Pedido {

    private static int contador = 0;
    private int id;
    private Cliente cliente;
    private Restaurante restaurante;
    private ArrayList<ItemPedido> itens;
    private Entregador entregador;
    private String status;
    private String cupom;

    // ========== CONSTRUTOR ==========

    public Pedido(Cliente cliente, Restaurante restaurante) {
        contador++;
        this.id = contador;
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
        cliente.adicionarPedido(this);
    }

    // ========== CUPOM ==========

    public void setCupom(String cupom) {
        this.cupom = cupom;
    }

    public String getCupom() {
        return cupom;
    }

    // ========== EXIBIÇÃO ==========

    public void exibirResumo() {
        double subtotal = calcularSubtotal();

        // Usa sobrecarga do calcularDesconto dependendo se tem cupom
        double desconto;
        double total;

        if (cupom != null && !cupom.isEmpty()) {
            desconto = cliente.calcularDesconto(subtotal, cupom);
            total = calcularTotal(cupom);
        } else {
            desconto = cliente.calcularDesconto(subtotal);
            total = calcularTotal();
        }

        System.out.println("\n========================================");
        System.out.println("         RESUMO DO PEDIDO #" + id);
        System.out.println("========================================");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Endereço: " + cliente.getEndereco());

        if (restaurante != null) {
            System.out.println("Restaurante: " + restaurante.getNome());
        }

        System.out.println("Status: " + status);

        System.out.println("\n--- ITENS DO PEDIDO ---");
        if (itens.isEmpty()) {
            System.out.println("  Nenhum item no pedido.");
        } else {
            for (ItemPedido i : itens) {
                System.out.println("  " + i);
            }
        }

        System.out.println("\n--- VALORES ---");
        System.out.printf("  Subtotal:      R$ %.2f\n", subtotal);
        System.out.printf("  Desconto:      R$ %.2f", desconto);

        if (cupom != null && !cupom.isEmpty()) {
            System.out.println(" (cupom: " + cupom + ")");
        } else {
            System.out.println();
        }

        System.out.println("  Taxa entrega:  R$ 8.00");
        System.out.printf("  TOTAL:         R$ %.2f\n", total);
        System.out.println("========================================");

        if (entregador != null) {
            System.out.println("Entregador: " + entregador.getNome() + " (" + entregador.getVeiculo() + ")");
        }
    }

    // ========== GETTERS E SETTERS ==========

    public int getId() {
        return id;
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

    public String getStatus() {
        return status;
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
        return "Pedido #" + id + " | " + cliente.getNome() + " | " + status + " | R$ " + String.format("%.2f", total);
    }
}
