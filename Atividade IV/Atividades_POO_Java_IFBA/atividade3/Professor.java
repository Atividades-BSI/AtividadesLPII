public class Professor extends Pessoa {
    private String siape;

    public Professor(String nome, String cpf, String siape) {
        super(nome, cpf);
        this.siape = siape;
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        this.siape = siape;
    }
}
