package Hospital;

public class Paciente {

    private String nome;
    private int idade;

    public Paciente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Paciente(String carlos) {
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}