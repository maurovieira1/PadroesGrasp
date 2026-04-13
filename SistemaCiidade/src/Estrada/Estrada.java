package Estrada;

import java.util.ArrayList;
import java.util.List;

public class Estrada {

    private String nome;
    private List<Object> veiculos = new ArrayList<Object>();

    public Estrada(String nome) {
        this.nome = nome;
    }

    public <Veiculo> void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }

    public String getNome() {
        return nome;
    }
}