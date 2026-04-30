package dao;

import model.Pedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    // CREATE
    public boolean inserir(Pedido pedido) {
        String sql = "INSERT INTO pedido (id_cliente, status, cupom) VALUES (?, ?, ?)";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (pedido.getCliente() != null) {
                stmt.setInt(1, pedido.getCliente().getId());
            } else {
                stmt.setNull(1, Types.INTEGER);
            }
            
            stmt.setString(2, pedido.getStatus());
            stmt.setString(3, pedido.getCupom());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        pedido.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Pedido inserido com sucesso! ID: " + pedido.getId());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir pedido: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // UPDATE - Status
    public boolean atualizarStatus(int id, String novoStatus) {
        String sql = "UPDATE pedido SET status = ? WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoStatus);
            stmt.setInt(2, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Status do pedido atualizado para: " + novoStatus);
                return true;
            } else {
                System.out.println("⚠ Nenhum pedido encontrado com o ID: " + id);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar pedido: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // DELETE
    public boolean excluir(int id) {
        String sql = "DELETE FROM pedido WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Pedido excluído com sucesso!");
                return true;
            } else {
                System.out.println("⚠ Nenhum pedido encontrado com o ID: " + id);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao excluir pedido: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }
}
