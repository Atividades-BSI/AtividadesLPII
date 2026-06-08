public class Analista extends Funcionario {
    private String especialidade;

    public Analista(String nome, double salarioBase, String especialidade) {
        super(nome, salarioBase);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String gerarRelatorio() {
        return "Analista: " + getNome() + " | Especialidade: " + especialidade + " | Salario: " + calcularSalario();
    }
}
