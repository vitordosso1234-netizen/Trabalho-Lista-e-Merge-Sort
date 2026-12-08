import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class Jogo {
    // rejeita datas inexistentes como 31/02/2026
    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final int id;
    private String rival;
    private LocalDate dataJogo;
    private String campeonato;
    private double precoIngresso;
    private String estadio;
    private Prioridade prioridade;
    private boolean mandante; // true = Grêmio joga em casa
    private Integer golsGremio;
    private Integer golsRival;

    public Jogo(int id, String rival, LocalDate dataJogo, String campeonato,
                double precoIngresso, String estadio, Prioridade prioridade, boolean mandante) {
        this.id = id;
        this.rival = rival;
        this.dataJogo = dataJogo;
        this.campeonato = campeonato;
        this.precoIngresso = precoIngresso;
        this.estadio = estadio;
        this.prioridade = prioridade;
        this.mandante = mandante;
    }

    public int getId() { return id; }
    public String getRival() { return rival; }
    public LocalDate getDataJogo() { return dataJogo; }
    public String getCampeonato() { return campeonato; }
    public double getPrecoIngresso() { return precoIngresso; }
    public String getEstadio() { return estadio; }
    public Prioridade getPrioridade() { return prioridade; }
    public boolean isMandante() { return mandante; }
    public Integer getGolsGremio() { return golsGremio; }
    public Integer getGolsRival() { return golsRival; }

    public void setRival(String rival) { this.rival = rival; }
    public void setDataJogo(LocalDate dataJogo) { this.dataJogo = dataJogo; }
    public void setCampeonato(String campeonato) { this.campeonato = campeonato; }
    public void setPrecoIngresso(double precoIngresso) { this.precoIngresso = precoIngresso; }
    public void setEstadio(String estadio) { this.estadio = estadio; }
    public void setPrioridade(Prioridade prioridade) { this.prioridade = prioridade; }
    public void setMandante(boolean mandante) { this.mandante = mandante; }

    public void registrarPlacar(int golsGremio, int golsRival) {
        this.golsGremio = golsGremio;
        this.golsRival = golsRival;
    }

    public boolean temResultado() {
        return golsGremio != null && golsRival != null;
    }

    public String getResultado() {
        if (!temResultado()) {
            return "-";
        }
        if (golsGremio > golsRival) return "Vitória";
        if (golsGremio < golsRival) return "Derrota";
        return "Empate";
    }

    @Override
    public String toString() {
        String confronto;
        if (temResultado()) {
            confronto = mandante
                    ? "Grêmio " + golsGremio + " x " + golsRival + " " + rival
                    : rival + " " + golsRival + " x " + golsGremio + " Grêmio";
        } else {
            confronto = mandante ? "Grêmio x " + rival : rival + " x Grêmio";
        }
        return String.format(
                "ID: %d | %-32s | Data: %s | %-14s | Prioridade: %-5s | Ingresso: R$ %.2f | Estádio: %s",
                id, confronto, dataJogo.format(FORMATO_DATA), campeonato, prioridade, precoIngresso, estadio);
    }
}
