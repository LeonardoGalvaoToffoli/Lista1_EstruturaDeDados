public class Lista1 {

    //Exercicio 1 - Verificação de Parenteses
    public static boolean estaBalanceado(String expressao){
        if(expressao == null) return true;
        Pilha<Character> pilha = new PilhaVetor<>(expressao.length());
        for(int i=0;i<expressao.length();i++){
            char c = expressao.charAt(i);
            if(c == '('){
                pilha.push('(');
            } else if(c == ')'){
                if(pilha.empty()){
                    return false;
                }
                pilha.pop();
            }
        }
        return pilha.empty();
    }
    
    
    
    public static void imprimirPalavraInvertida(String palavra) {
    if (palavra == null || palavra.isEmpty()) {
        System.out.println("Palavra inválida!");
        return;
    }
    Pilha<Character> pilha = new PilhaVetor<>(palavra.length());
    for (int i = 0; i < palavra.length(); i++) {
        pilha.push(palavra.charAt(i));
    }
    while (!pilha.empty()) {
        System.out.print(pilha.pop());
    }
    System.out.println();
    }
    public static void converterDecimalParaBinario(int numero) {
        if (numero < 0) {
            System.out.println("Número inválido! Digite um valor positivo.");
            return;
        }
        if (numero == 0) {
            System.out.println("0");
            return;
        }
        Pilha<Integer> pilha = new PilhaVetor<>(32);

        while (numero > 0) {
            pilha.push(numero % 2);
            numero = numero / 2;
        }
        while (!pilha.empty()) {
            System.out.print(pilha.pop());
        }
        System.out.println();
    }
    
    
    
    public static int calcularPosfixa(String expressao) {
        if (expressao == null || expressao.trim().isEmpty()) {
            throw new IllegalArgumentException("Expressão inválida!");
        }

        String[] tokens = expressao.split(" ");
        Pilha<Integer> pilha = new PilhaVetor<>(tokens.length);

        for (String token : tokens) {
            if (token.matches("\\d+")) {
                pilha.push(Integer.parseInt(token));
            } else {
                int b = pilha.pop();
                int a = pilha.pop();
                int resultado;
                switch (token) {
                    case "+":
                        resultado = a + b;
                        break;
                    case "-":
                        resultado = a - b;
                        break;
                    case "*":
                        resultado = a * b;
                        break;
                    case "/":
                        resultado = a / b;
                        break;
                    default:
                        throw new IllegalArgumentException("Operador inválido: " + token);
                }
                pilha.push(resultado);
            }
        }
        return pilha.pop();
    }
    
    
    
    public static void adicionarOperacao(Pilha<String> pilha, String texto) {
        pilha.push(texto);
    }

    // Método para desfazer a última operação
    public static void desfazerOperacao(Pilha<String> pilha) {
        if (pilha.empty()) {
            System.out.println("Nenhuma operação para desfazer!");
        } else {
            String removido = pilha.pop();
            System.out.println("Desfeito: " + removido);
        }
    }

}




