package A1;

import java.util.ArrayList;

public class FilaAtendimento {
    // Diz respeito ao máximo de clientes que podem estar na fila.
    private int capacidade;
    private int quantidadeNaFila;
    private ArrayList<Cliente> fila;

    // Ao criar a fila é decidido a capacidade máxima.
    // Nesse momento, não há nenhum cliente adicionado.
    // É só o "espaço do local"
    public FilaAtendimento(int capacidade) {
        this.capacidade = capacidade;
        this.quantidadeNaFila = 0;
        this.fila = new ArrayList<>();
    }

    public void adicionarCliente(Cliente cliente) {
        if (quantidadeNaFila < capacidade) {
            fila.add(cliente);
            quantidadeNaFila++;
        }
    }

    public Cliente atenderCliente() {
        //isEmpty() é método nativo de arrayList assim como remove()
        if (!fila.isEmpty()) {
            Cliente cliente = fila.remove(0);
            quantidadeNaFila--;
            return cliente;
        }
        return null;
    }

    // Se a fila estiver vazia, retorna null,
    // caso contrário, retorna o primeiro cliente da fila
    public Cliente consultarProximo() {
        return fila.isEmpty() ? null : fila.get(0);
    }

    //Os métodos estaCheia e estaVazia poderiam ser 
    //diminuídos para um só, já que a princípio fazem o mesmo.
    public boolean estaCheia() {
        return quantidadeNaFila == capacidade;
    }

    public boolean estaVazia() {
        return quantidadeNaFila == 0;
    }

    public int tamanho() {
        return quantidadeNaFila;
    }
}
