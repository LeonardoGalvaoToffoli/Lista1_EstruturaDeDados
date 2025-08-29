//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       PilhaVetor<Integer> pilha = new PilhaVetor<Integer>(10);
       pilha.push(5);
       pilha.push(6);
       pilha.push(7);
       System.out.println("Topo: "+pilha.top());
       System.out.println("Desempilhou: "+pilha.pop());
       System.out.println("Topo: "+pilha.top());
       pilha.push(1);
       System.out.println("Topo: "+pilha.top());



    }
}