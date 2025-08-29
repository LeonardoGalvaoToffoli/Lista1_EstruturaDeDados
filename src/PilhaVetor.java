import java.util.NoSuchElementException;

public class PilhaVetor <T> implements Pilha<T>{
    private Object[] dados;
    private Integer topo;
    private int maxSize;

    public PilhaVetor(int tamanho) {
        if(tamanho <= 0){
            tamanho = 1;
        }
        this.maxSize = tamanho;
        this.dados = new Object[maxSize];
        this.topo = 0;
    }


    @Override
    public void push(T item) {
        if(topo == dados.length){
            System.out.println("Pilha cheia!!");
            return;
        }
        //System.out.println("Valor "+item+" empilhado!");
        dados[topo] = item;
        topo++;
    }

    @Override
    public T pop() {
        if(empty()) throw new NoSuchElementException("Pilha Vazia!!");
        T item = (T) dados[topo-1];
        --topo;
        return item;
    }

    @Override
    public T top() {
        if(empty()) throw new NoSuchElementException("Pilha Vazia!!");
        return (T) dados[topo-1];
    }

    @Override
    public Boolean empty() {
        return topo == 0;
    }

    @Override
    public Integer size() {
        return topo;
    }
}
