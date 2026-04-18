import java.util.ArrayList;

public class Usuario {

    private static int contador = 0;
    protected int id;
    protected String nome;
    protected String telefone;

    // ========== CONSTRUTORES ==========

    // Construtor principal
    public Usuario(String nome, String telefone) {
        contador++;
        this.id = contador;
        setNome(nome);
        setTelefone(telefone);
    }

    // Construtor sobrecarregado (com ID manual)
    public Usuario(int id, String nome, String telefone) {
        this.id = id;
        setNome(nome);
        setTelefone(telefone);
        if (id > contador) {
            contador = id;
        }
    }

    // ========== MÉTODOS PARA SOBRESCRITA ==========

    // Método que será sobrescrito nas subclasses
    public void exibirInfo() {
        System.out.println("=== Informações do Usuário ===");
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
    }

    // Retorna o tipo do usuário — sobrescrito nas subclasses
    public String getTipo() {
        return "Usuário";
    }

    // ========== SOBRECARGA DE MÉTODOS (OVERLOADING) ==========

    // Buscar usuário por nome
    public static Usuario buscar(ArrayList<Usuario> lista, String nome) {
        for (Usuario u : lista) {
            if (u.getNome().equalsIgnoreCase(nome)) {
                return u;
            }
        }
        return null;
    }

    // Buscar usuário por ID (sobrecarga — mesmo nome, parâmetro diferente)
    public static Usuario buscar(ArrayList<Usuario> lista, int id) {
        for (Usuario u : lista) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    // ========== GETTERS ==========

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    // ========== SETTERS COM VALIDAÇÃO ==========

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.length() < 8) {
            throw new IllegalArgumentException("Telefone deve ter pelo menos 8 caracteres!");
        }
        this.telefone = telefone;
    }

    // ========== TO STRING ==========

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nome + " (ID: " + id + ")";
    }
}
