package Casa;

public class Contrato {

    private Morador morador;
    private double valor;

    public Contrato(Morador morador, double valor) {
        this.morador = morador;
        this.valor = valor;
    }

    public Morador getMorador() {
        return morador;
    }

    public double getValor() {
        return valor;
    }
}