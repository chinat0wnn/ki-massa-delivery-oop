package dao;

import model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // CREATE
    public boolean inserir(Produto produto) {
        String sql = "INSERT INTO produto (nome, preco) VALUES (?, ?)";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        produto.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Produto inserido com sucesso! ID: " + produto.getId());
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir produto: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // READ
    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM produto WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return null;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extrairProdutoDoResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar produto: " + e.getMessage());
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }

        return null;
    }

    // READ - listar todos
    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produto ORDER BY nome";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return produtos;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                produtos.add(extrairProdutoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar produtos: " + e.getMessage());
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }

        return produtos;
    }

    // UPDATE
    public boolean atualizar(Produto produto) {
        String sql = "UPDATE produto SET nome = ?, preco = ? WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Produto atualizado com sucesso!");
                return true;
            } else {
                System.out.println("⚠ Nenhum produto encontrado com o ID: " + produto.getId());
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar produto: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    // DELETE
    public boolean excluir(int id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        
        Connection conn = ConexaoBD.getConexao();
        if (conn == null) return false;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("✅ Produto excluído com sucesso!");
                return true;
            } else {
                System.out.println("⚠ Nenhum produto encontrado com o ID: " + id);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao excluir produto: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) {}
        }
    }

    private Produto extrairProdutoDoResultSet(ResultSet rs) throws SQLException {
        return new Produto(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getDouble("preco")
        );
    }
}
