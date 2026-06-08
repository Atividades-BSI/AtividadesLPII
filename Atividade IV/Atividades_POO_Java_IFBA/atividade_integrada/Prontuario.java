public class Prontuario {
    private String historicoClinico;
    private String tipoSanguineo;

    public Prontuario(String historicoClinico, String tipoSanguineo) {
        this.historicoClinico = historicoClinico;
        this.tipoSanguineo = tipoSanguineo;
    }

    public String getHistoricoClinico() {
        return historicoClinico;
    }

    public void setHistoricoClinico(String historicoClinico) {
        this.historicoClinico = historicoClinico;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }
}
