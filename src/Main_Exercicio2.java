import java.util.Scanner;

public class Main_Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.println("Digite uma palavra: ");
        String palavra = sc.nextLine();

        System.out.println("Palavra invertida: ");
        Lista1.imprimirPalavraInvertida(palavra);

        sc.close();
    }
}