package Hospital;

public class Consulta {

    private Paciente paciente;
    private Medico medico;

    public Consulta(Paciente paciente, Medico medico) {
        this.paciente = paciente;
        this.medico = medico;
    }

    public <Paciente, Medico> Consulta(Paciente p, Medico m) {
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void realizar(String fraturaNoBraço) {
        System.out.println("Consulta realizada!");
    }

    public String getStatus() {
        return "";
    }
}