package Estrada;

public class Transito {

    public <Veiculo> void registrar(Veiculo veiculo) {
        System.out.println("Veículo registrado: " + veiculo.getClass());
    }
}