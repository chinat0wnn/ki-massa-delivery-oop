package dao;

import model.Entregador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntregadorDAO {

    // CREATE
    public boolean inserir(Entregador entregador) {
        String sql = "INSERT INTO entregador (nome, telefone, veiculo, disponivel, entregas_realizadas) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, entregador.getNome());
            stmt.setString(2, entregador.getTelefone());
            stmt.setString(3, entregador.getVeiculo());
            stmt.setBoolean(4, entregador.isDisponivel());
            stmt.setInt(5, entregador.getEntregasRealizadas());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        entregador.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Entregador inserido com sucesso! ID: " + entregador.getId());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir entregador: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }
}
