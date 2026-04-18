import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🍔 KI MASSA!");

        // Criar cliente
        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();

        Cliente cliente = new Cliente(nome, "12345678");

        Pedido pedido = new Pedido(cliente);

        // Produtos fixos para teste
        Produto hamburguer = new Produto("Hamburguer", 25);
        Produto pizza = new Produto("Pizza", 50);

        int op;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar Hamburguer");
            System.out.println("2 - Adicionar Pizza");
            System.out.println("3 - Ver resumo do pedido");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            op = sc.nextInt();

            switch (op) {

                case 1 -> {
                    pedido.adicionarItem(new ItemPedido(hamburguer, 1));
                    System.out.println("✅ Hamburguer adicionado!");
                }

                case 2 -> {
                    pedido.adicionarItem(new ItemPedido(pizza, 1));
                    System.out.println("✅ Pizza adicionada!");
                }

                case 3 -> {
                    System.out.println("\n📊 RESUMO DO PEDIDO:");
                    pedido.exibirResumo();
                }

                case 0 -> System.out.println("👋 Saindo...");

                default -> System.out.println("❌ Opção inválida!");
            }

        } while (op != 0);

        sc.close();
    }
}