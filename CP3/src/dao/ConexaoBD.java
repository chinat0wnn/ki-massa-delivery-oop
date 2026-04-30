package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    // Configurações padrão do PostgreSQL
    private static final String URL = System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:postgresql://localhost:5432/kimassa";
    private static final String USER = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "postgres";
    // A senha agora é puxada do Sistema Operacional. 
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConexao() {
        try {
            // Tenta obter a conexão (O driver PostgreSQL deve estar no classpath do projeto)
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("❌ Erro ao conectar ao banco de dados: " + e.getMessage());
            System.err.println("⚠ O PostgreSQL não parece estar rodando no momento. As consultas falharão graciosamente.");
            return null;
        }
    }
}
