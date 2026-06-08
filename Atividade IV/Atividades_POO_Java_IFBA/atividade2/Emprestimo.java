import java.time.LocalDate;

public class Emprestimo {
    private Exemplar exemplar;
    private Funcionario funcionario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Exemplar exemplar, Funcionario funcionario, LocalDate dataEmprestimo) {
        this.exemplar = exemplar;
        this.funcionario = funcionario;
        this.dataEmprestimo = dataEmprestimo;
        this.exemplar.setDisponivel(false);
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public void setExemplar(Exemplar exemplar) {
        this.exemplar = exemplar;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
        this.exemplar.setDisponivel(true);
    }
}
