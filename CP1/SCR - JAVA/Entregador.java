public class Entregador {
    private String nome;
    private boolean disponivel;

    public Entregador(String nome) {
        this.nome = nome;
        this.disponivel = true;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " - " + (disponivel ? "Disponível" : "Em entrega");
    }
}