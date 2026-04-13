package Escola;

import java.util.ArrayList;
import java.util.List;

public class Escola {

    private String nome;
    private List<Aluno> alunos = new ArrayList<>();
    private List<Professor> professores = new ArrayList<>();

    public Escola(String nome) {
        this.nome = nome;
    }

    public void matricular(Aluno aluno) {
        alunos.add(aluno);
    }

    public void contratarProfessor(Professor professor) {
        professores.add(professor);
    }

    public String getNome() {
        return nome;
    }
}