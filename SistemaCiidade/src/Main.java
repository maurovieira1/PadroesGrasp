import Hospital.Hospital;
import Hospital.Medico;
import Hospital.Paciente;
import Hospital.Consulta;

import Casa.Casa;
import Casa.Morador;
import Casa.Contrato;

import Escola.Escola;
import Escola.Aluno;
import Escola.Professor;
import Escola.Matricula;

import Estrada.Estrada;
import Estrada.Veiculo;
import Estrada.Transito;

import Ponte.Ponte;
import Ponte.Estrutura;
import Ponte.inspecao;

import java.util.Arrays;

public class Main {
    private static Object realizar;

    public static void main(String[] args) {

        System.out.println("===== SISTEMA CIDADE =====\n");

        // HOSPITAL
        Hospital hospital = new Hospital("Hospital Central");
        Medico medico = new Medico("Dr. Carlos", "Ortopedia");

        Paciente paciente = new Paciente("João Costa", 45);
        paciente = new Paciente("Carlos");
        medico = new Medico("Dr. Silva");

        Consulta consulta = new Consulta(paciente, medico);

        System.out.println("🏥 Hospital:");
        for (String s : Arrays.asList("Consulta de " + consulta.getPaciente().getNome()
                + " com " + consulta.getMedico().getNome()
                + " | " + consulta.getStatus(), "\n--------------------------------\n")) {
            System.out.println(s);
        }

        // CASA
        Casa casa = new Casa("Avenida Principal, 100");
        Morador morador = new Morador("Ana Ferreira", "111.222.333-44");

        casa.adicionarMorador(morador);
        Contrato contrato = casa.fecharContrato(morador, 850.50);

        System.out.println("🏠 Casa:");
        System.out.println("Endereço: " + casa.getEndereco());
        System.out.println("Morador: " + contrato.getMorador().getNome()
                + " | Contrato: R$ " + contrato.getValor());

        System.out.println("\n--------------------------------\n");

        // ESCOLA
        Escola escola = new Escola("Escola Municipal");
        Aluno aluno = new Aluno("Pedro Silva", 16);
        Professor professor = new Professor("Marcos", "Matemática");

        escola.matricular(aluno);
        escola.contratarProfessor(professor);
        Matricula matricula = new Matricula(aluno, "Informática");

        System.out.println("🎓 Escola:");
        System.out.println("Aluno: " + matricula.getAluno().getNome()
                + " | Curso: " + matricula.getCurso());

        System.out.println("\n--------------------------------\n");

        // ESTRADA
        Estrada estrada = new Estrada("BR-230");
        Veiculo veiculo = new Veiculo("ABC-1234", "Carro");
        Transito transito = new Transito();

        estrada.adicionarVeiculo(veiculo);
        transito.registrar(veiculo);

        System.out.println("🛣️ Estrada:");
        System.out.println("Estrada: " + estrada.getNome()
                + " | Veículo: " + veiculo.getModelo());

        System.out.println("\n--------------------------------\n");

        // PONTE
        Estrutura estrutura = new Estrutura("Concreto");
        Ponte ponte = new Ponte("Ponte do Rio", estrutura);
        inspecao inspecao;
        inspecao = new inspecao();

        inspecao.realizar("Estrutura estável");

        System.out.println("🌉 Ponte:");
        System.out.println("Nome: " + ponte.getNome()
                + " | Estrutura: " + ponte.getEstrutura().getMaterial());

        System.out.println("\n FIM DO SISTEMA ");
    }
}