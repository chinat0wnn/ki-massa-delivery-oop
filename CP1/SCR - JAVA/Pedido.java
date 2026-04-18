import java.util.ArrayList;

public class Pedido {

    private Cliente cliente;
    private ArrayList<ItemPedido> itens;
    private Entregador entregador;

    public Pedido(Cliente cliente) {
        setCliente(cliente);
        this.itens = new ArrayList<>();
    }

    // GETTERS E SETTERS
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido!");
        }
        this.cliente = cliente;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    // ADICIONAR ITEM
    public void adicionarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("Item inválido!");
        }
        itens.add(item);
    }

    // CALCULAR SUBTOTAL
    public double calcularSubtotal() {
        double subtotal = 0;

        for (ItemPedido i : itens) {
            subtotal += i.getSubtotal();
        }

        return subtotal;
    }

    // CALCULAR DESCONTO
    public double calcularDesconto(double subtotal) {
        if (subtotal > 300) return subtotal * 0.15;
        if (subtotal > 200) return subtotal * 0.10;
        if (subtotal > 100) return subtotal * 0.05;

        return 0;
    }

    // CALCULAR TOTAL FINAL
    public double calcularTotal() {
        double subtotal = calcularSubtotal();
        double desconto = calcularDesconto(subtotal);

        return subtotal - desconto + 8; // taxa fixa
    }

    // EXIBIR RESUMO COMPLETO
    public void exibirResumo() {

        double subtotal = calcularSubtotal();
        double desconto = calcularDesconto(subtotal);
        double total = calcularTotal();

        System.out.println("\n--- ITENS DO PEDIDO ---");
        if (itens.isEmpty()) {
            System.out.println("Nenhum item no pedido.");
        } else {
            for (ItemPedido i : itens) {
                System.out.println(i);
            }
        }

        System.out.println("\n--- RESUMO ---");
        System.out.printf("Subtotal: R$ %.2f\n", subtotal);
        System.out.printf("Desconto: R$ %.2f\n", desconto);
        System.out.println("Taxa entrega: R$ 8.00");
        System.out.printf("Total: R$ %.2f\n", total);
    }

    // ATRIBUIR ENTREGADOR
    public void atribuirEntregador(Entregador entregador) {
        if (entregador == null) {
            throw new IllegalArgumentException("Entregador inválido!");
        }

        if (!entregador.isDisponivel()) {
            throw new RuntimeException("Entregador indisponível!");
        }

        this.entregador = entregador;
        entregador.setDisponivel(false);

        System.out.println("🚚 Entregador " + entregador.getNome() + " atribuído ao pedido!");
    }

    @Override
    public String toString() {
        return "Pedido do cliente: " + cliente.getNome();
    }
}