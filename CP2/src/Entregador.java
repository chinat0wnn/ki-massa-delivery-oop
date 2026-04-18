public class Entregador extends Usuario {

    private boolean disponivel;
    private String veiculo;
    private int totalEntregas;

    // ========== CONSTRUTOR ==========

    public Entregador(String nome, String telefone, String veiculo) {
        super(nome, telefone); // Chama construtor da superclasse
        setVeiculo(veiculo);
        this.disponivel = true;
        this.totalEntregas = 0;
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public void exibirInfo() {
        super.exibirInfo(); // Chama método da superclasse
        System.out.println("Veículo: " + veiculo);
        System.out.println("Status: " + (disponivel ? "Disponível" : "Em entrega"));
        System.out.println("Total de entregas: " + totalEntregas);
    }

    @Override
    public String getTipo() {
        return "Entregador";
    }

    @Override
    public String toString() {
        return "Entregador: " + nome + " | " + veiculo + " | " + (disponivel ? "Disponível" : "Em entrega");
    }

    // ========== MÉTODOS ESPECÍFICOS ==========

    public void realizarEntrega() {
        if (!disponivel) {
            throw new RuntimeException("Entregador já está em entrega!");
        }
        this.disponivel = false;
    }

    public void finalizarEntrega() {
        this.disponivel = true;
        this.totalEntregas++;
    }

    // ========== GETTERS E SETTERS ==========

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        if (veiculo == null || veiculo.isEmpty()) {
            throw new IllegalArgumentException("Veículo não pode ser vazio!");
        }
        this.veiculo = veiculo;
    }

    public int getTotalEntregas() {
        return totalEntregas;
    }
}
