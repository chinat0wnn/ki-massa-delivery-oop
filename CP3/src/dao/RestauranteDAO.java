package dao;

import model.Restaurante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestauranteDAO {

    // CREATE
    public boolean inserir(Restaurante restaurante) {
        String sql = "INSERT INTO restaurante (nome, telefone, tipo_comida) VALUES (?, ?, ?)";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, restaurante.getNome());
            stmt.setString(2, restaurante.getTelefone());
            stmt.setString(3, restaurante.getTipoComida());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        restaurante.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Restaurante inserido com sucesso! ID: " + restaurante.getId());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir restaurante: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }
}
