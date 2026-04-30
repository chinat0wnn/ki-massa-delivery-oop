package model;

import java.util.ArrayList;

public abstract class Usuario {

    protected int id;
    protected String nome;
    protected String telefone;

    // ========== CONSTRUTORES ==========

    public Usuario(String nome, String telefone) {
        setNome(nome);
        setTelefone(telefone);
    }

    public Usuario(int id, String nome, String telefone) {
        this.id = id;
        setNome(nome);
        setTelefone(telefone);
    }

    // ========== MÉTODOS ABSTRATOS ==========
    
    // Todas as subclasses devem implementar este método
    public abstract String getTipo();

    // ========== MÉTODOS PARA SOBRESCRITA ==========

    public void exibirInfo() {
        System.out.println("=== Informações do Usuário ===");
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
    }

    // ========== GETTERS ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
