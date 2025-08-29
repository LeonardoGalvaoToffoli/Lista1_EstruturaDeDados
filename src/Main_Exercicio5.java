import java.util.Scanner;

public class Main_Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha<String> pilha = new PilhaVetor<>(50); // Pilha com até 50 operações

        int opcao;
        do {
            System.out.println("\n=== Editor de Texto ===");
            System.out.println("1 - Digitar texto");
            System.out.println("2 - Desfazer última operação");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Digite o texto: ");
                    String texto = sc.nextLine();
                    Lista1.adicionarOperacao(pilha, texto);
                    System.out.println("Texto salvo!");
                    break;

                case 2:
                    Lista1.desfazerOperacao(pilha);
                    break;

                case 3:
                    System.out.println("Saindo do editor...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 3);

        sc.close();
    }
}
