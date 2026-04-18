import java.util.ArrayList;

public class Cliente extends Usuario {

    private String endereco;
    private ArrayList<Pedido> historicoPedidos;

    // ========== CONSTRUTOR ==========

    public Cliente(String nome, String telefone, String endereco) {
        super(nome, telefone); // Chama construtor da superclasse
        setEndereco(endereco);
        this.historicoPedidos = new ArrayList<>();
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public void exibirInfo() {
        super.exibirInfo(); // Chama método da superclasse
        System.out.println("Endereço: " + endereco);
        System.out.println("Total de pedidos: " + historicoPedidos.size());
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + " | Tel: " + telefone + " | End: " + endereco;
    }

    // ========== SOBRECARGA DE MÉTODOS (OVERLOADING) ==========

    // Calcular desconto progressivo (versão base)
    public double calcularDesconto(double valor) {
        if (valor > 300) return valor * 0.15;
        if (valor > 200) return valor * 0.10;
        if (valor > 100) return valor * 0.05;
        return 0;
    }

    // Calcular desconto com cupom (sobrecarga — mesmo nome, parâmetros diferentes)
    public double calcularDesconto(double valor, String cupom) {
        double desconto = calcularDesconto(valor);

        if (cupom != null && cupom.equalsIgnoreCase("KIMASSA10")) {
            desconto += valor * 0.10; // 10% extra com cupom válido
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

    public ArrayList<Pedido> getHistoricoPedidos() {
        return historicoPedidos;
    }
}
