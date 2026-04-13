package Casa;

import java.util.ArrayList;
import java.util.List;

public class Casa {

    private String endereco;
    private List<Morador> moradores = new ArrayList<>();

    public Casa(String endereco) {
        this.endereco = endereco;
    }

    public void adicionarMorador(Morador morador) {
        moradores.add(morador);
    }

    public Contrato fecharContrato(Morador morador, double valor) {
        return new Contrato(morador, valor);
    }

    public String getEndereco() {
        return endereco;
    }
}