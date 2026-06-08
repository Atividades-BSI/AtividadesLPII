public class Estagiario extends Funcionario {
    private double auxilioTransporte;

    public Estagiario(String nome, double salarioBase, double auxilioTransporte) {
        super(nome, salarioBase);
        this.auxilioTransporte = auxilioTransporte;
    }

    public double getAuxilioTransporte() {
        return auxilioTransporte;
    }

    public void setAuxilioTransporte(double auxilioTransporte) {
        this.auxilioTransporte = auxilioTransporte;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + auxilioTransporte;
    }

    @Override
    public String gerarRelatorio() {
        return "Estagiario: " + getNome() + " | Bolsa: " + getSalarioBase() + " | Auxilio Transporte: " + auxilioTransporte + " | Total: " + calcularSalario();
    }
}
