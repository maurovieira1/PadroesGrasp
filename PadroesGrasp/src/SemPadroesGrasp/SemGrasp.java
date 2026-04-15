package SemPadroesGrasp;

import java.util.ArrayList;
import java.util.List;

class Paciente {
    public String nome;
    public Paciente(String nome) { this.nome = nome; }
}

class Medico {
    public String nome;
    public double valorConsulta;

    public Medico(String nome, double valorConsulta) {
        this.nome = nome;
        this.valorConsulta = valorConsulta;
    }
}

class Consulta {
    public Paciente paciente;
    public Medico medico;
    public String data;
}

// O PROBLEMA ESTÁ AQUI:
class Main {
    public static void main(String[] args) {
        Paciente p1 = new Paciente("João");
        Medico m1 = new Medico("Dr. Silva", 200.0);

        List<Consulta> listaConsultas = new ArrayList<>();

        // 1. A Main está instanciando e montando a consulta manualmente

        Consulta c1 = new Consulta();
        c1.paciente = p1;
        c1.medico = m1;
        c1.data = "15/04/2026";

        listaConsultas.add(c1);

        // 2. A Main está vasculhando os dados para fazer o cálculo financeiro

        double faturamento = 0.0;
        for (Consulta c : listaConsultas) {
            if (c.medico.nome.equals("Dr. Silva")) {
                faturamento += c.medico.valorConsulta;
            }
        }

        System.out.println("Faturamento do Dr. Silva: R$ " + faturamento);
    }
}