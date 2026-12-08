import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class Elenco {
    private static final Collator COLLATOR = Collator.getInstance(Locale.forLanguageTag("pt-BR"));

    static {
        COLLATOR.setStrength(Collator.PRIMARY); 
    }

    private List<Jogador> jogadores = new ArrayList<>();
    private int proximoId = 1;

    public int gerarId() {
        return proximoId++;
    }

    public void carregarExemplos() {
        adicionar(new Jogador(gerarId(), "Weverton", "Goleiro", 1));
        adicionar(new Jogador(gerarId(), "Fabian Balbuena", "Zagueiro", 2));
        adicionar(new Jogador(gerarId(), "Kannemann", "Zagueiro", 4));
        adicionar(new Jogador(gerarId(), "João Pedro", "Lateral", 18));
        adicionar(new Jogador(gerarId(), "Marlon", "Lateral", 23));
        adicionar(new Jogador(gerarId(), "Danilo", "Meio Campista", 15));
        adicionar(new Jogador(gerarId(), "Noriega", "Meio Campista", 8));
        adicionar(new Jogador(gerarId(), "Villasanti", "Meio Campista", 20));
        adicionar(new Jogador(gerarId(), "Pavón", "Ponta", 7));
        adicionar(new Jogador(gerarId(), "Amuzu", "Ponta", 9));
        adicionar(new Jogador(gerarId(), "Carlos Vinícius", "Atacante", 95));
    }

    public void adicionar(Jogador jogador) {
        jogadores.add(jogador);
    }

    public boolean remover(int id) {
        return jogadores.removeIf(j -> j.getId() == id);
    }

    public boolean numeroEmUso(int numero) {
        for (Jogador j : jogadores) {
            if (j.getNumeroCamisa() == numero) {
                return true;
            }
        }
        return false;
    }

    public List<Jogador> getJogadores() {
        return new ArrayList<>(jogadores);
    }

    public void setJogadores(List<Jogador> novos) {
        this.jogadores = new ArrayList<>(novos);
        int maior = 0;
        for (Jogador j : jogadores) {
            maior = Math.max(maior, j.getId());
        }
        this.proximoId = maior + 1;
    }

    public List<Jogador> filtrarPorPosicao(String texto) {
        List<Jogador> resultado = new ArrayList<>();
        for (Jogador j : jogadores) {
            if (j.getPosicao().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(j);
            }
        }
        return resultado;
    }

    /** criterio: 1 = nome, 2 = número da camisa, 3 = posição */
    public void ordenar(int criterio, boolean crescente) {
        Comparator<Jogador> comparador;
        switch (criterio) {
            case 1:
                comparador = Comparator.comparing(Jogador::getNome, COLLATOR);
                break;
            case 2:
                comparador = Comparator.comparingInt(Jogador::getNumeroCamisa);
                break;
            case 3:
                comparador = Comparator.comparing(Jogador::getPosicao, COLLATOR);
                break;
            default:
                return;
        }
        if (!crescente) {
            comparador = comparador.reversed();
        }
        jogadores = MergeSort.ordenar(jogadores, comparador);
    }

    public static void exibir(List<Jogador> lista, String titulo) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum jogador encontrado.");
            return;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (Jogador j : lista) {
            System.out.println(j);
        }
        System.out.println("--------------------------------");
    }

    public void listar() {
        exibir(jogadores, "ELENCO ATUAL DO GRÊMIO");
    }
}
