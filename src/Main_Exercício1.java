import java.util.Scanner;

public class Main_Exercício1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Digite a expression: ");
        String expressao = sc.nextLine();
        boolean ok = Lista1.estaBalanceado(expressao);
        // System.err.println(ok?"Está balanceada!":"Não está balanceada!");
        if(ok){
            System.err.println("Está balanceada!");
        }
        else{
            System.err.println("Não está balanceada!");
        }
    }
}
