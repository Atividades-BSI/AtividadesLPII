import java.time.LocalDate;

public class Paciente extends Pessoa {
    private String numeroConvenio;
    private Prontuario prontuario;

    public Paciente(String nome, String cpf, LocalDate dataNascimento, String numeroConvenio, String historicoClinico, String tipoSanguineo) {
        super(nome, cpf, dataNascimento);
        this.numeroConvenio = numeroConvenio;
        this.prontuario = new Prontuario(historicoClinico, tipoSanguineo);
    }

    public String getNumeroConvenio() {
        return numeroConvenio;
    }

    public void setNumeroConvenio(String numeroConvenio) {
        this.numeroConvenio = numeroConvenio;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }

    public void setProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
    }

    @Override
    public void exibirPerfil() {
        super.exibirPerfil();
        System.out.println("Convenio: " + numeroConvenio + " | Sangue: " + prontuario.getTipoSanguineo() + " | Historico: " + prontuario.getHistoricoClinico());
    }
}
