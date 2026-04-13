package Hospital;

public class Hospital {
    private String nome;

    public Hospital(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public <Paciente, Medico> Consulta agendarConsulta(Paciente p, Medico m) {
        return new Consulta(p, m);
    }
}