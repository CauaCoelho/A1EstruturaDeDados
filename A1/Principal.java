package A1;
public class Principal {
    public static void main(String[] args) {
        // Criando uma fila de atendimento com capacidade para 5 clientes
        FilaAtendimento fila = new FilaAtendimento(5);
        
        // Testando se a fila está vazia
        System.out.println("Fila vazia? " + fila.estaVazia());
        
        // Adicionando clientes na fila
        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00", false, 1);
        Cliente cliente2 = new Cliente("Maria Santos", "987.654.321-00", true, 2);
        Cliente cliente3 = new Cliente("Pedro Costa", "456.789.123-00", false, 3);
        
        fila.adicionarCliente(cliente1);
        fila.adicionarCliente(cliente2);
        fila.adicionarCliente(cliente3);
        
        // Mostrando informações da fila
        System.out.println("Tamanho da fila: " + fila.tamanho());
        System.out.println("Fila cheia? " + fila.estaCheia());
        
        // Consultando próximo cliente
        Cliente proximo = fila.consultarProximo();
        if (proximo != null) {
            System.out.println("Próximo cliente: " + proximo.getNome());
        }
        
        // Atendendo clientes (removendo da fila)
        while (!fila.estaVazia()) {
            Cliente clienteAtendido = fila.atenderCliente();
            System.out.println("Atendendo: " + clienteAtendido.getNome() + 
                             " - Senha: " + clienteAtendido.getNumeroSenha() +
                             " - Prioridade: " + (clienteAtendido.isPrioridade() ? "Sim" : "Não"));
        }
        
        // Testando fila vazia novamente
        System.out.println("Fila vazia após atendimentos? " + fila.estaVazia());
        
        // Tentando atender quando não há clientes
        Cliente clienteInexistente = fila.atenderCliente();
        if (clienteInexistente == null) {
            System.out.println("Não há clientes para atender!");
        }
    }
}