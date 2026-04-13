package Escola;

public class Matricula {

    private Aluno aluno;
    private String curso;

    public Matricula(Aluno aluno, String curso) {
        this.aluno = aluno;
        this.curso = curso;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getCurso() {
        return curso;
    }
}