import java.util.Scanner;

public class Main_Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.println("Digite a expressão em notação pós-fixa (ex: 5 3 + 2 *): ");
        String expressao = sc.nextLine();

        int resultado = Lista1.calcularPosfixa(expressao);

        System.err.println("Resultado: " + resultado);

        sc.close();
    }
}
