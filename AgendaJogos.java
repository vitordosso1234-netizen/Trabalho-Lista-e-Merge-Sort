import java.text.Collator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class AgendaJogos {
    private static final Collator COLLATOR = Collator.getInstance(Locale.forLanguageTag("pt-BR"));

    static {
        COLLATOR.setStrength(Collator.PRIMARY); // ignora maiúsculas e acentos
    }

    // Estrutura de dados escolhida: ArrayList
    private List<Jogo> jogos = new ArrayList<>();
    private int proximoId = 1;

    // ---------- Dados iniciais ----------

    public int gerarId() {
        return proximoId++;
    }

    public void carregarExemplos() {
        LocalDate hoje = LocalDate.now();
        adicionarJogo(new Jogo(gerarId(), "Internacional", hoje.plusDays(9), "Brasileirão", 120.00,
                "Beira-Rio", Prioridade.ALTA, false));
        adicionarJogo(new Jogo(gerarId(), "Flamengo", hoje.plusDays(4), "Brasileirão", 150.00,
                "Arena do Grêmio", Prioridade.MEDIA, true));
        adicionarJogo(new Jogo(gerarId(), "Palmeiras", hoje.plusDays(16), "Copa do Brasil", 100.00,
                "Allianz Parque", Prioridade.ALTA, false));
        Jogo realizado = new Jogo(gerarId(), "Juventude", hoje.minusDays(7), "Brasileirão", 80.00,
                "Arena do Grêmio", Prioridade.BAIXA, true);
        realizado.registrarPlacar(2, 1);
        adicionarJogo(realizado);
    }

    // ---------- Operações básicas (CRUD) ----------

    public void adicionarJogo(Jogo jogo) {
        jogos.add(jogo);
    }

    public boolean removerJogo(int id) {
        return jogos.removeIf(j -> j.getId() == id);
    }

    public Jogo buscarPorId(int id) {
        for (Jogo j : jogos) {
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }

    public boolean isVazia() {
        return jogos.isEmpty();
    }

    public List<Jogo> getJogos() {
        return new ArrayList<>(jogos);
    }

    public void setJogos(List<Jogo> novos) {
        this.jogos = new ArrayList<>(novos);
        int maior = 0;
        for (Jogo j : jogos) {
            maior = Math.max(maior, j.getId());
        }
        this.proximoId = maior + 1;
    }

    // ---------- Exibição ----------

    public static void exibir(List<Jogo> lista, String titulo) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum jogo encontrado.");
            return;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (Jogo j : lista) {
            System.out.println(j);
        }
        System.out.println("----------------------------------");
    }

    public void listarJogos() {
        if (jogos.isEmpty()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        exibir(jogos, "AGENDA DE JOGOS DO GRÊMIO");
    }

    // ---------- Ordenação (Merge Sort) ----------

    /** criterio: 1 = data, 2 = preço, 3 = rival, 4 = prioridade */
    public static Comparator<Jogo> comparadorPara(int criterio) {
        switch (criterio) {
            case 1:
                return Comparator.comparing(Jogo::getDataJogo);
            case 2:
                return Comparator.comparingDouble(Jogo::getPrecoIngresso);
            case 3:
                return Comparator.comparing(Jogo::getRival, COLLATOR);
            case 4:
                return Comparator.comparingInt(j -> j.getPrioridade().getPeso());
            default:
                return null;
        }
    }

    public void ordenar(int criterio, boolean crescente) {
        Comparator<Jogo> comparador = comparadorPara(criterio);
        if (comparador == null || jogos.size() <= 1) {
            return;
        }
        if (!crescente) {
            comparador = comparador.reversed();
        }
        jogos = MergeSort.ordenar(jogos, comparador);
    }

    // ---------- Buscas ----------

    public List<Jogo> buscarPorRival(String texto) {
        List<Jogo> resultado = new ArrayList<>();
        for (Jogo j : jogos) {
            if (j.getRival().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(j);
            }
        }
        return resultado;
    }

    public List<Jogo> filtrarPorCampeonato(String texto) {
        List<Jogo> resultado = new ArrayList<>();
        for (Jogo j : jogos) {
            if (j.getCampeonato().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(j);
            }
        }
        return resultado;
    }

    public List<Jogo> filtrarPorPeriodo(LocalDate inicio, LocalDate fim) {
        List<Jogo> resultado = new ArrayList<>();
        for (Jogo j : jogos) {
            if (!j.getDataJogo().isBefore(inicio) && !j.getDataJogo().isAfter(fim)) {
                resultado.add(j);
            }
        }
        return MergeSort.ordenar(resultado, comparadorPara(1));
    }

    /**
     * Busca binária por data: primeiro ordena uma CÓPIA da lista por data (Merge Sort),
     * depois procura a data com busca binária. Devolve todos os jogos daquele dia.
     */
    public List<Jogo> buscarPorData(LocalDate data) {
        List<Jogo> ordenados = MergeSort.ordenar(jogos, comparadorPara(1));
        int baixo = 0;
        int alto = ordenados.size() - 1;
        int achado = -1;

        while (baixo <= alto) {
            int meio = (baixo + alto) / 2;
            int cmp = ordenados.get(meio).getDataJogo().compareTo(data);
            if (cmp == 0) {
                achado = meio;
                break;
            } else if (cmp < 0) {
                baixo = meio + 1;
            } else {
                alto = meio - 1;
            }
        }

        if (achado == -1) {
            return new ArrayList<>();
        }

        // Pode haver mais de um jogo no mesmo dia: expande para os dois lados
        int inicio = achado;
        while (inicio > 0 && ordenados.get(inicio - 1).getDataJogo().equals(data)) {
            inicio--;
        }
        int fim = achado;
        while (fim < ordenados.size() - 1 && ordenados.get(fim + 1).getDataJogo().equals(data)) {
            fim++;
        }
        return new ArrayList<>(ordenados.subList(inicio, fim + 1));
    }

    // ---------- Próximo jogo, custos e resultados ----------

    public Jogo proximoJogo() {
        LocalDate hoje = LocalDate.now();
        List<Jogo> futuros = new ArrayList<>();
        for (Jogo j : jogos) {
            if (!j.temResultado() && !j.getDataJogo().isBefore(hoje)) {
                futuros.add(j);
            }
        }
        if (futuros.isEmpty()) {
            return null;
        }
        return MergeSort.ordenar(futuros, comparadorPara(1)).get(0);
    }

    public double custoTotal(List<Jogo> lista) {
        double total = 0;
        for (Jogo j : lista) {
            total += j.getPrecoIngresso();
        }
        return total;
    }

    public void exibirHistorico() {
        List<Jogo> realizados = new ArrayList<>();
        for (Jogo j : jogos) {
            if (j.temResultado()) {
                realizados.add(j);
            }
        }
        if (realizados.isEmpty()) {
            System.out.println("Ainda não há resultados registrados.");
            return;
        }
        realizados = MergeSort.ordenar(realizados, comparadorPara(1));
        exibir(realizados, "HISTÓRICO DE RESULTADOS");

        int vitorias = 0, empates = 0, derrotas = 0, golsPro = 0, golsContra = 0;
        for (Jogo j : realizados) {
            switch (j.getResultado()) {
                case "Vitória": vitorias++; break;
                case "Empate": empates++; break;
                default: derrotas++;
            }
            golsPro += j.getGolsGremio();
            golsContra += j.getGolsRival();
        }
        System.out.printf("Jogos: %d | Vitórias: %d | Empates: %d | Derrotas: %d | Gols pró: %d | Gols contra: %d%n",
                realizados.size(), vitorias, empates, derrotas, golsPro, golsContra);
    }
}
