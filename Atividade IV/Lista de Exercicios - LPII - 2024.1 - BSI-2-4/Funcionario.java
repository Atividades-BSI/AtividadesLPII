public class Funcionario {
    public String nome;
    public String cpf;
    public String numRG;
    private int matricula;
    private double salario;
    public String dataContratacao;
    private double salarioBase;
    private double horasTrabalhadas;
    private static int geraMatricula = 0;

    public Funcionario(String nome, double salarioBase, double horasTrabalhadas) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.horasTrabalhadas = horasTrabalhadas;
        geraMatricula = geraMatricula + 1;
        this.matricula = geraMatricula;
        this.dataContratacao = "07/06/2026";
    }

    public void calculaSalario() {
        Calculo calculo = new Calculo();
        calculo.calculaSalario(this.salarioBase, this.horasTrabalhadas);
        this.salario = calculo.getTotalSalario();
    }

    public double getSalario() {
        return this.salario;
    }

    public void imprimeDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF: " + this.cpf);
        System.out.println("RG: " + this.numRG);
        System.out.println("Matricula: " + this.matricula);
        System.out.println("Salario: " + this.salario);
        System.out.println("Data de Contratacao: " + this.dataContratacao);
    }
}
