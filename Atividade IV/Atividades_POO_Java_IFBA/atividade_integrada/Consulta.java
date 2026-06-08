import java.time.LocalDate;

public class Consulta {
    private LocalDate data;
    private String observacao;
    private Medico medico;
    private Paciente paciente;

    public Consulta(Medico medico, Paciente paciente) {
        this.medico = medico;
        this.paciente = paciente;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public void agendarConsulta() {
        this.data = LocalDate.now();
        this.observacao = "Consulta de rotina";
    }

    public void agendarConsulta(LocalDate data) {
        this.data = data;
        this.observacao = "Consulta sem observacoes";
    }

    public void agendarConsulta(LocalDate data, String observacao) {
        this.data = data;
        this.observacao = observacao;
    }
}
