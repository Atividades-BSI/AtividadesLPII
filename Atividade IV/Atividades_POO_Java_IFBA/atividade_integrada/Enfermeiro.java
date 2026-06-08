import java.time.LocalDate;

public class Enfermeiro extends Pessoa {
    private String coren;
    private String turno;

    public Enfermeiro(String nome, String cpf, LocalDate dataNascimento, String coren, String turno) {
        super(nome, cpf, dataNascimento);
        this.coren = coren;
        this.turno = turno;
    }

    public String getCoren() {
        return coren;
    }

    public void setCoren(String coren) {
        this.coren = coren;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public void exibirPerfil() {
        super.exibirPerfil();
        System.out.println("COREN: " + coren + " | Turno: " + turno);
    }
}
