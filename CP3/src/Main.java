import dao.*;
import model.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      KI-MASSA DELIVERY - CP3 (JDBC)     ");
        System.out.println("=========================================\n");

        System.out.println("⚠️ Nota: Certifique-se de que o banco PostgreSQL está rodando");
        System.out.println("   e que as tabelas foram criadas com o script 'schema.sql'.\n");

        // 1. Instanciando os DAOs
        ClienteDAO clienteDAO = new ClienteDAO();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();
        RestauranteDAO restauranteDAO = new RestauranteDAO();
        EntregadorDAO entregadorDAO = new EntregadorDAO();

        // 2. Testando DAO do Cliente (CRUD completo)
        System.out.println("--- TESTE CRUD CLIENTE ---");
        
        // CREATE
        Cliente novoCliente = new Cliente("João Silva", "1199999999", "Rua das Massas, 123");
        novoCliente.setCpf("12345678901");
        novoCliente.setEmail("joao@email.com");
        clienteDAO.inserir(novoCliente);

        // READ - listar todos
        List<Cliente> listaClientes = clienteDAO.listarTodos();
        for (Cliente c : listaClientes) {
            System.out.println("Listando Cliente: " + c.getNome() + " - " + c.getEndereco());
        }

        // UPDATE
        if (novoCliente.getId() > 0) {
            novoCliente.setEndereco("Rua das Pizzas, 456");
            clienteDAO.atualizar(novoCliente);
            
            // READ - buscar por ID
            Cliente clienteBuscado = clienteDAO.buscarPorId(novoCliente.getId());
            if (clienteBuscado != null) {
                System.out.println("Cliente Atualizado e Buscado: " + clienteBuscado.getNome() + " - " + clienteBuscado.getEndereco());
            }
        }

        System.out.println("\n--- TESTE OUTROS DAOs ---");
        
        // CREATE Produto
        Produto p1 = new Produto("Macarrão Bolonhesa", 45.90);
        produtoDAO.inserir(p1);

        // CREATE Restaurante
        Restaurante r1 = new Restaurante("Ki-Massa Oficial", "1133334444", "Italiana");
        restauranteDAO.inserir(r1);

        // CREATE Entregador
        Entregador e1 = new Entregador("Carlos", "1188888888", "Moto Honda");
        entregadorDAO.inserir(e1);

        // CREATE Pedido
        if (novoCliente.getId() > 0) {
            Pedido pedido = new Pedido(novoCliente, r1);
            pedidoDAO.inserir(pedido);
            
            if (pedido.getId() > 0) {
                pedidoDAO.atualizarStatus(pedido.getId(), "PREPARANDO");
            }
        }

        // DELETE
        if (novoCliente.getId() > 0) {
            System.out.println("\n--- TESTE DELETE ---");
            clienteDAO.excluir(novoCliente.getId());
        }

        System.out.println("\n✅ Testes finalizados. (Verifique o console para eventuais mensagens de erro de conexão)");
    }
}
