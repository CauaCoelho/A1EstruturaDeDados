package A1;
public class Cliente {
    private String nome;
    private String cpf;
    private boolean prioridade;
    private int numeroSenha;

    public Cliente(String nome, String cpf, boolean prioridade, int numeroSenha) {
        this.nome = nome;
        this.cpf = cpf;
        this.prioridade = prioridade;
        this.numeroSenha = numeroSenha;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public boolean isPrioridade() {
        return prioridade;
    }

    public int getNumeroSenha() {
        return numeroSenha;
    }

}
