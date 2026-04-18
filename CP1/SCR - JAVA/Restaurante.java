public class Restaurante {
    private String nome;

    public Restaurante(String nome) {
        setNome(nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Nome inválido!");
        }
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Restaurante: " + nome;
    }
}