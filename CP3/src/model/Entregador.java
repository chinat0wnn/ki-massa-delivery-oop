package model;

public class Entregador extends Usuario {

    private String veiculo;
    private boolean disponivel;
    private int entregasRealizadas;

    // ========== CONSTRUTORES ==========

    public Entregador() {
        super("", "");
    }

    public Entregador(String nome, String telefone, String veiculo) {
        super(nome, telefone);
        setVeiculo(veiculo);
        this.disponivel = true;
        this.entregasRealizadas = 0;
    }

    public Entregador(int id, String nome, String telefone, String veiculo) {
        super(id, nome, telefone);
        setVeiculo(veiculo);
        this.disponivel = true;
        this.entregasRealizadas = 0;
    }

    // ========== SOBRESCRITA DE MÉTODOS (@Override) ==========

    @Override
    public String getTipo() {
        return "Entregador";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Veículo: " + veiculo);
        System.out.println("Status: " + (disponivel ? "Disponível" : "Em entrega"));
        System.out.println("Total de entregas: " + entregasRealizadas);
    }

    // ========== MÉTODOS ESPECÍFICOS ==========

    public void realizarEntrega() {
        if (!disponivel) {
            throw new RuntimeException("Entregador já está em uma entrega!");
        }
        this.disponivel = false;
    }

    public void finalizarEntrega() {
        this.disponivel = true;
        this.entregasRealizadas++;
        System.out.println("✅ Entrega finalizada por " + nome + ". Total de entregas: " + entregasRealizadas);
    }

    // ========== GETTERS E SETTERS ==========

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        if (veiculo == null || veiculo.isEmpty()) {
            throw new IllegalArgumentException("Veículo não pode ser vazio!");
        }
        this.veiculo = veiculo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public int getEntregasRealizadas() {
        return entregasRealizadas;
    }
}
