package dao;

import model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // CREATE
    public boolean inserir(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, telefone, email, cpf, endereco) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getTelefone());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getCpf());
            stmt.setString(5, cliente.getEndereco());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        cliente.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Cliente inserido com sucesso! ID: " + cliente.getId());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir cliente: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // READ - buscar por ID
    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM cliente WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return null;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extrairClienteDoResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar cliente: " + e.getMessage());
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }

        return null;
    }

    // READ - listar todos
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY nome";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return clientes;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clientes.add(extrairClienteDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar clientes: " + e.getMessage());
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }

        return clientes;
    }

    // UPDATE
    public boolean atualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nome = ?, telefone = ?, email = ?, cpf = ?, endereco = ? WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getTelefone());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getCpf());
            stmt.setString(5, cliente.getEndereco());
            stmt.setInt(6, cliente.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Cliente atualizado com sucesso!");
                return true;
            } else {
                System.out.println("⚠ Nenhum cliente encontrado com o ID: " + cliente.getId());
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar cliente: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // DELETE
    public boolean excluir(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Cliente excluído com sucesso!");
                return true;
            } else {
                System.out.println("⚠ Nenhum cliente encontrado com o ID: " + id);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao excluir cliente: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // Método auxiliar
    private Cliente extrairClienteDoResultSet(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getString("telefone"),
            rs.getString("email"),
            rs.getString("cpf"),
            rs.getString("endereco")
        );
    }
}
