import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Lista polimórfica — armazena Cliente, Entregador e Restaurante na mesma lista
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Pedido> pedidos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // ========== MAIN ==========

    public static void main(String[] args) {

        System.out.println("🍔 KI MASSA! - Sistema de Delivery (CP2)");
        System.out.println("=========================================");

        int op;

        do {
            exibirMenuPrincipal();
            op = lerInteiro("Escolha: ");

            switch (op) {
                case 1 -> cadastrarCliente();
                case 2 -> cadastrarEntregador();
                case 3 -> cadastrarRestaurante();
                case 4 -> adicionarProdutoRestaurante();
                case 5 -> fazerPedido();
                case 6 -> listarUsuarios();
                case 7 -> buscarPorNome();
                case 8 -> buscarPorId();
                case 9 -> listarPedidos();
                case 0 -> System.out.println("\n👋 Obrigado por usar o KI MASSA! Até a próxima!");
                default -> System.out.println("❌ Opção inválida!");
            }

        } while (op != 0);

        sc.close();
    }

    // ========== MENU ==========

    private static void exibirMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Entregador");
        System.out.println("3 - Cadastrar Restaurante");
        System.out.println("4 - Adicionar Produto ao Restaurante");
        System.out.println("5 - Fazer Pedido");
        System.out.println("6 - Listar Todos os Usuários");
        System.out.println("7 - Buscar Usuário por Nome");
        System.out.println("8 - Buscar Usuário por ID");
        System.out.println("9 - Listar Pedidos");
        System.out.println("0 - Sair");
    }

    // ========== CADASTROS ==========

    private static void cadastrarCliente() {
        System.out.println("\n--- Cadastrar Cliente ---");

        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            System.out.print("Endereço: ");
            String endereco = sc.nextLine();

            Cliente cliente = new Cliente(nome, telefone, endereco);
            usuarios.add(cliente);

            System.out.println("✅ Cliente cadastrado com sucesso! (ID: " + cliente.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private static void cadastrarEntregador() {
        System.out.println("\n--- Cadastrar Entregador ---");

        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            System.out.print("Veículo (Moto/Bicicleta/Carro): ");
            String veiculo = sc.nextLine();

            Entregador entregador = new Entregador(nome, telefone, veiculo);
            usuarios.add(entregador);

            System.out.println("✅ Entregador cadastrado com sucesso! (ID: " + entregador.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private static void cadastrarRestaurante() {
        System.out.println("\n--- Cadastrar Restaurante ---");

        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            System.out.print("Categoria (Lanches/Pizzaria/Japonesa/etc): ");
            String categoria = sc.nextLine();

            Restaurante restaurante = new Restaurante(nome, telefone, categoria);
            usuarios.add(restaurante);

            System.out.println("✅ Restaurante cadastrado com sucesso! (ID: " + restaurante.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    // ========== PRODUTOS ==========

    private static void adicionarProdutoRestaurante() {
        System.out.println("\n--- Adicionar Produto ao Restaurante ---");

        ArrayList<Restaurante> restaurantes = filtrarRestaurantes();

        if (restaurantes.isEmpty()) {
            System.out.println("❌ Nenhum restaurante cadastrado! Cadastre um restaurante primeiro.");
            return;
        }

        System.out.println("Restaurantes disponíveis:");
        for (int i = 0; i < restaurantes.size(); i++) {
            System.out.println((i + 1) + ". " + restaurantes.get(i).getNome() + " (" + restaurantes.get(i).getCategoria() + ")");
        }

        int escolha = lerInteiro("Escolha o restaurante: ") - 1;

        if (escolha < 0 || escolha >= restaurantes.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        Restaurante rest = restaurantes.get(escolha);

        try {
            System.out.print("Nome do produto: ");
            String nome = sc.nextLine();

            double preco = lerDouble("Preço: R$ ");

            // DEMONSTRA SOBRECARGA: adicionarProduto(String, double)
            rest.adicionarProduto(nome, preco);

            System.out.println("✅ Produto '" + nome + "' adicionado ao cardápio de " + rest.getNome() + "!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    // ========== FAZER PEDIDO ==========

    private static void fazerPedido() {
        System.out.println("\n--- Fazer Pedido ---");

        ArrayList<Cliente> clientes = filtrarClientes();
        ArrayList<Restaurante> restaurantes = filtrarRestaurantes();
        ArrayList<Entregador> entregadores = filtrarEntregadores();

        if (clientes.isEmpty()) {
            System.out.println("❌ Cadastre pelo menos um cliente primeiro!");
            return;
        }

        if (restaurantes.isEmpty()) {
            System.out.println("❌ Cadastre pelo menos um restaurante primeiro!");
            return;
        }

        // Selecionar cliente
        System.out.println("\nClientes:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNome() + " - " + clientes.get(i).getEndereco());
        }

        int cEscolha = lerInteiro("Escolha o cliente: ") - 1;
        if (cEscolha < 0 || cEscolha >= clientes.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }
        Cliente cliente = clientes.get(cEscolha);

        // Selecionar restaurante
        System.out.println("\nRestaurantes:");
        for (int i = 0; i < restaurantes.size(); i++) {
            Restaurante r = restaurantes.get(i);
            System.out.println((i + 1) + ". " + r.getNome() + " (" + r.getCategoria() + ") - " + r.getCardapio().size() + " produto(s)");
        }

        int rEscolha = lerInteiro("Escolha o restaurante: ") - 1;
        if (rEscolha < 0 || rEscolha >= restaurantes.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }
        Restaurante restaurante = restaurantes.get(rEscolha);

        if (restaurante.getCardapio().isEmpty()) {
            System.out.println("❌ Este restaurante não tem produtos no cardápio! Adicione produtos primeiro.");
            return;
        }

        // Criar pedido
        Pedido pedido = new Pedido(cliente, restaurante);

        // Adicionar itens
        int itemOp;
        do {
            restaurante.exibirCardapio();
            System.out.println("0 - Finalizar seleção de itens");

            itemOp = lerInteiro("\nEscolha um produto: ");

            if (itemOp > 0 && itemOp <= restaurante.getCardapio().size()) {
                int qtd = lerInteiro("Quantidade: ");
                try {
                    Produto prod = restaurante.getCardapio().get(itemOp - 1);
                    pedido.adicionarItem(new ItemPedido(prod, qtd));
                    System.out.println("✅ " + prod.getNome() + " x" + qtd + " adicionado!");
                } catch (IllegalArgumentException e) {
                    System.out.println("❌ Erro: " + e.getMessage());
                }
            } else if (itemOp != 0) {
                System.out.println("❌ Opção inválida!");
            }

        } while (itemOp != 0);

        if (pedido.getItens().isEmpty()) {
            System.out.println("❌ Pedido cancelado — nenhum item adicionado.");
            return;
        }

        // Cupom de desconto — demonstra SOBRECARGA de calcularDesconto
        System.out.print("Possui cupom de desconto? (S/N): ");
        String temCupom = sc.nextLine();

        if (temCupom.equalsIgnoreCase("S")) {
            System.out.print("Digite o cupom: ");
            String cupom = sc.nextLine();

            double subtotal = pedido.calcularSubtotal();
            double descontoSemCupom = cliente.calcularDesconto(subtotal);
            double descontoComCupom = cliente.calcularDesconto(subtotal, cupom); // SOBRECARGA

            if (descontoComCupom > descontoSemCupom) {
                pedido.setCupom(cupom);
                System.out.println("✅ Cupom '" + cupom + "' aplicado com sucesso!");
            } else {
                System.out.println("❌ Cupom inválido. Desconto padrão será aplicado.");
            }
        }

        // Atribuir entregador
        ArrayList<Entregador> disponiveis = new ArrayList<>();
        for (Entregador e : entregadores) {
            if (e.isDisponivel()) {
                disponiveis.add(e);
            }
        }

        if (!disponiveis.isEmpty()) {
            System.out.println("\nEntregadores disponíveis:");
            for (int i = 0; i < disponiveis.size(); i++) {
                System.out.println((i + 1) + ". " + disponiveis.get(i));
            }

            int eEscolha = lerInteiro("Escolha o entregador (0 para pular): ");

            if (eEscolha > 0 && eEscolha <= disponiveis.size()) {
                pedido.atribuirEntregador(disponiveis.get(eEscolha - 1));
            }
        } else if (!entregadores.isEmpty()) {
            System.out.println("⚠️ Todos os entregadores estão em entrega no momento.");
        } else {
            System.out.println("⚠️ Nenhum entregador cadastrado.");
        }

        // Finalizar e exibir
        pedido.finalizarPedido();
        pedidos.add(pedido);
        pedido.exibirResumo();
    }

    // ========== LISTAGEM — POLIMORFISMO ==========

    private static void listarUsuarios() {
        System.out.println("\n========================================");
        System.out.println("   TODOS OS USUÁRIOS (POLIMORFISMO)");
        System.out.println("========================================");

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        // POLIMORFISMO: mesma chamada exibirInfo(), comportamento diferente por subclasse
        for (Usuario u : usuarios) {
            System.out.println();
            u.exibirInfo(); // Chama a versão correta de cada subclasse
            System.out.println("----------------------------------------");
        }

        System.out.println("\nTotal: " + usuarios.size() + " usuário(s)");
    }

    // ========== BUSCA — SOBRECARGA (OVERLOADING) ==========

    private static void buscarPorNome() {
        System.out.print("\nDigite o nome para buscar: ");
        String nome = sc.nextLine();

        // SOBRECARGA: Usuario.buscar(ArrayList<Usuario>, String)
        Usuario encontrado = Usuario.buscar(usuarios, nome);

        if (encontrado != null) {
            System.out.println("\n✅ Usuário encontrado:");
            encontrado.exibirInfo(); // POLIMORFISMO
        } else {
            System.out.println("❌ Nenhum usuário encontrado com o nome \"" + nome + "\"");
        }
    }

    private static void buscarPorId() {
        int id = lerInteiro("\nDigite o ID para buscar: ");

        // SOBRECARGA: Usuario.buscar(ArrayList<Usuario>, int)
        Usuario encontrado = Usuario.buscar(usuarios, id);

        if (encontrado != null) {
            System.out.println("\n✅ Usuário encontrado:");
            encontrado.exibirInfo(); // POLIMORFISMO
        } else {
            System.out.println("❌ Nenhum usuário encontrado com ID " + id);
        }
    }

    // ========== LISTAGEM DE PEDIDOS ==========

    private static void listarPedidos() {
        System.out.println("\n--- Histórico de Pedidos ---");

        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido realizado.");
            return;
        }

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        System.out.println("\nTotal: " + pedidos.size() + " pedido(s)");
    }

    // ========== FILTROS (helpers com instanceof) ==========

    private static ArrayList<Cliente> filtrarClientes() {
        ArrayList<Cliente> lista = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u instanceof Cliente) {
                lista.add((Cliente) u);
            }
        }
        return lista;
    }

    private static ArrayList<Entregador> filtrarEntregadores() {
        ArrayList<Entregador> lista = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u instanceof Entregador) {
                lista.add((Entregador) u);
            }
        }
        return lista;
    }

    private static ArrayList<Restaurante> filtrarRestaurantes() {
        ArrayList<Restaurante> lista = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u instanceof Restaurante) {
                lista.add((Restaurante) u);
            }
        }
        return lista;
    }

    // ========== UTILITÁRIOS ==========

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!sc.hasNextInt()) {
            System.out.println("❌ Digite um número válido!");
            sc.next();
            System.out.print(mensagem);
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpar buffer
        return valor;
    }

    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!sc.hasNextDouble()) {
            System.out.println("❌ Digite um valor válido!");
            sc.next();
            System.out.print(mensagem);
        }
        double valor = sc.nextDouble();
        sc.nextLine(); // limpar buffer
        return valor;
    }
}
