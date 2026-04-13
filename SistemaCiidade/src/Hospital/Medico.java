package Hospital;

public class Medico {
    private String nome;
    private String especialidade;

    public Medico(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Medico(String nome) {
    }

    public String getNome() {
        return nome;
    }
}