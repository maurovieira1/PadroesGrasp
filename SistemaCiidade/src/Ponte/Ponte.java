package Ponte;

public class Ponte {

    private String nome;
    private Estrutura estrutura;

    public Ponte(String nome, Estrutura estrutura) {
        this.nome = nome;
        this.estrutura = estrutura;
    }

    public String getNome() {
        return nome;
    }

    public Estrutura getEstrutura() {
        return estrutura;
    }
}