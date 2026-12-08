import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Salva e carrega os dados em arquivos CSV (separador ";") */
public class Armazenamento {
    private static final Path ARQUIVO_JOGOS = Paths.get("jogos.csv");
    private static final Path ARQUIVO_ELENCO = Paths.get("elenco.csv");

    public static boolean existemDados() {
        return Files.exists(ARQUIVO_JOGOS) || Files.exists(ARQUIVO_ELENCO);
    }

    private static String limpar(String texto) {
        return texto.replace(";", ",").replace("\n", " ").replace("\r", " ");
    }

    public static void salvar(AgendaJogos agenda, Elenco elenco) {
        try {
            List<String> linhasJogos = new ArrayList<>();
            for (Jogo j : agenda.getJogos()) {
                linhasJogos.add(String.join(";",
                        String.valueOf(j.getId()),
                        limpar(j.getRival()),
                        j.getDataJogo().toString(), // formato ISO (aaaa-mm-dd)
                        limpar(j.getCampeonato()),
                        String.valueOf(j.getPrecoIngresso()),
                        limpar(j.getEstadio()),
                        j.getPrioridade().name(),
                        String.valueOf(j.isMandante()),
                        j.temResultado() ? String.valueOf(j.getGolsGremio()) : "",
                        j.temResultado() ? String.valueOf(j.getGolsRival()) : ""));
            }
            Files.write(ARQUIVO_JOGOS, linhasJogos, StandardCharsets.UTF_8);

            List<String> linhasElenco = new ArrayList<>();
            for (Jogador j : elenco.getJogadores()) {
                linhasElenco.add(String.join(";",
                        String.valueOf(j.getId()),
                        limpar(j.getNome()),
                        limpar(j.getPosicao()),
                        String.valueOf(j.getNumeroCamisa())));
            }
            Files.write(ARQUIVO_ELENCO, linhasElenco, StandardCharsets.UTF_8);

            System.out.println("Dados salvos em jogos.csv e elenco.csv.");
        } catch (IOException e) {
            System.out.println("Não foi possível salvar os dados: " + e.getMessage());
        }
    }

    public static void carregar(AgendaJogos agenda, Elenco elenco) {
        try {
            if (Files.exists(ARQUIVO_JOGOS)) {
                List<Jogo> jogos = new ArrayList<>();
                for (String linha : Files.readAllLines(ARQUIVO_JOGOS, StandardCharsets.UTF_8)) {
                    if (linha.isBlank()) continue;
                    try {
                        String[] c = linha.split(";", -1);
                        Jogo jogo = new Jogo(Integer.parseInt(c[0]), c[1], LocalDate.parse(c[2]), c[3],
                                Double.parseDouble(c[4]), c[5], Prioridade.valueOf(c[6]),
                                Boolean.parseBoolean(c[7]));
                        if (!c[8].isEmpty() && !c[9].isEmpty()) {
                            jogo.registrarPlacar(Integer.parseInt(c[8]), Integer.parseInt(c[9]));
                        }
                        jogos.add(jogo);
                    } catch (RuntimeException e) {
                        System.out.println("Linha ignorada em jogos.csv (formato inválido): " + linha);
                    }
                }
                agenda.setJogos(jogos);
            }

            if (Files.exists(ARQUIVO_ELENCO)) {
                List<Jogador> jogadores = new ArrayList<>();
                for (String linha : Files.readAllLines(ARQUIVO_ELENCO, StandardCharsets.UTF_8)) {
                    if (linha.isBlank()) continue;
                    try {
                        String[] c = linha.split(";", -1);
                        jogadores.add(new Jogador(Integer.parseInt(c[0]), c[1], c[2], Integer.parseInt(c[3])));
                    } catch (RuntimeException e) {
                        System.out.println("Linha ignorada em elenco.csv (formato inválido): " + linha);
                    }
                }
                elenco.setJogadores(jogadores);
            }
        } catch (IOException e) {
            System.out.println("Não foi possível carregar os dados: " + e.getMessage());
        }
    }
}
