package ComPadroesGrasp;

import java.util.ArrayList;
import java.util.List;

class Paciente {
    private String nome;
    public Paciente(String nome) { this.nome = nome; }
}

class Medico {
    private String nome;
    private double valorConsulta;

    public Medico(String nome, double valorConsulta) {
        this.nome = nome;
        this.valorConsulta = valorConsulta;
    }

    public double getValorConsulta() { return valorConsulta; }
    public boolean isMesmoMedico(Medico outro) { return this.equals(outro); }
}

class Consulta {
    private Paciente paciente;
    private Medico medico;
    private String data;

    public Consulta(Paciente paciente, Medico medico, String data) {
        this.paciente = paciente;
        this.medico = medico;
        this.data = data;
    }

    // GRASP: Information Expert

    public double getValor() {
        return medico.getValorConsulta();
    }

    public boolean isDoMedico(Medico m) {
        return medico.isMesmoMedico(m);
    }
}

// GRASP: Controller (Controlador do sistema)
class Clinica {
    private List<Consulta> consultas = new ArrayList<>();

    // APLICANDO GRASP: Creator

    public void agendarConsulta(Paciente p, Medico m, String data) {
        Consulta novaConsulta = new Consulta(p, m, data);
        consultas.add(novaConsulta);
    }

    // GRASP: Information Expert

    public double calcularFaturamentoMedico(Medico m) {
        double total = 0.0;
        for (Consulta c : consultas) {
            if (c.isDoMedico(m)) {
                total += c.getValor();
            }
        }
        return total;
    }
}

class Main {
    public static void main(String[] args) {
        Paciente p1 = new Paciente("João");
        Medico m1 = new Medico("Dr. Silva", 200.0);

        Clinica sistemaClinica = new Clinica();


        sistemaClinica.agendarConsulta(p1, m1, "15/04/2026");


        double faturamento = sistemaClinica.calcularFaturamentoMedico(m1);
        System.out.println("Faturamento do Dr. Silva: R$ " + faturamento);
    }
}