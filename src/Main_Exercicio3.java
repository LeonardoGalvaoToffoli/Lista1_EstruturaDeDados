import java.util.Scanner;

public class Main_Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.println("Digite um número decimal inteiro positivo: ");
        int numero = sc.nextInt();

        System.err.print("Representação binária: ");
        Lista1.converterDecimalParaBinario(numero);

        sc.close();
    }
}
