import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final AgendaJogos agenda = new AgendaJogos();
    private static final Elenco elenco = new Elenco();
    private static Entrada entrada;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        entrada = new Entrada(scanner);

        if (Armazenamento.existemDados()) {
            Armazenamento.carregar(agenda, elenco);
        } else {
            agenda.carregarExemplos();
            elenco.carregarExemplos();
        }

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            opcao = entrada.lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1: cadastrarJogo(); break;
                case 2: editarJogo(); break;
                case 3: removerJogo(); break;
                case 4: agenda.listarJogos(); break;
                case 5: ordenarAgenda(); break;
                case 6: menuBuscas(); break;
                case 7: mostrarProximoJogo(); break;
                case 8: mostrarCustos(); break;
                case 9: registrarPlacar(); break;
                case 10: agenda.exibirHistorico(); break;
                case 11: menuElenco(); break;
                case 0:
                    Armazenamento.salvar(agenda, elenco);
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== GERENCIADOR DO GRÊMIO ===");
        System.out.println("1.  Adicionar próximo jogo");
        System.out.println("2.  Editar jogo");
        System.out.println("3.  Remover jogo");
        System.out.println("4.  Listar todos os jogos");
        System.out.println("5.  Ordenar agenda de jogos (Merge Sort)");
        System.out.println("6.  Buscar / filtrar jogos");
        System.out.println("7.  Próximo jogo (contagem regressiva)");
        System.out.println("8.  Custo dos ingressos");
        System.out.println("9.  Registrar placar de um jogo");
        System.out.println("10. Histórico de resultados");
        System.out.println("11. Elenco");
        System.out.println("0.  Sair (salva os dados)");
    }

    // ---------- Mexer nos jogos ----------

    private static void cadastrarJogo() {
        String rival = entrada.lerTexto("Nome do rival", null);
        LocalDate data = entrada.lerData("Data da partida (dd/mm/aaaa)", null);

        if (data.isBefore(LocalDate.now())
                && !entrada.lerSimNao("Essa data já passou. Cadastrar mesmo assim? (s/n): ")) {
            System.out.println("Cadastro cancelado.");
            return;
        }

        String campeonato = entrada.lerTexto("Campeonato (ex: Brasileirão, Libertadores)", null);
        double preco = entrada.lerPreco("Preço do ingresso (R$)", null);
        String estadio = entrada.lerTexto("Estádio", null);
        Prioridade prioridade = entrada.lerPrioridade(null);
        boolean mandante = entrada.lerMandante(null);

        agenda.adicionarJogo(new Jogo(agenda.gerarId(), rival, data, campeonato, preco, estadio,
                prioridade, mandante));
        System.out.println("Partida adicionada à agenda com sucesso!");
    }

    private static void editarJogo() {
        if (agenda.isVazia()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        agenda.listarJogos();
        int id = entrada.lerInt("Digite o ID do jogo a ser editado: ");
        Jogo jogo = agenda.buscarPorId(id);
        if (jogo == null) {
            System.out.println("Jogo com ID " + id + " não encontrado.");
            return;
        }

        System.out.println("Editando o jogo (pressione Enter para manter o valor atual):");
        jogo.setRival(entrada.lerTexto("Rival", jogo.getRival()));
        jogo.setDataJogo(entrada.lerData("Data (dd/mm/aaaa)", jogo.getDataJogo()));
        jogo.setCampeonato(entrada.lerTexto("Campeonato", jogo.getCampeonato()));
        jogo.setPrecoIngresso(entrada.lerPreco("Preço do ingresso (R$)", jogo.getPrecoIngresso()));
        jogo.setEstadio(entrada.lerTexto("Estádio", jogo.getEstadio()));
        jogo.setPrioridade(entrada.lerPrioridade(jogo.getPrioridade()));
        jogo.setMandante(entrada.lerMandante(jogo.isMandante()));
        System.out.println("Jogo atualizado com sucesso!");
    }

    private static void removerJogo() {
        if (agenda.isVazia()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        agenda.listarJogos();
        int id = entrada.lerInt("Digite o ID do jogo a ser removido: ");
        if (agenda.removerJogo(id)) {
            System.out.println("Jogo removido da agenda!");
        } else {
            System.out.println("Jogo com ID " + id + " não encontrado.");
        }
    }

    private static void ordenarAgenda() {
        if (agenda.isVazia()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        System.out.println("\nEscolha o critério de ordenação:");
        System.out.println("1. Por Data do Jogo");
        System.out.println("2. Por Preço do Ingresso");
        System.out.println("3. Por Rival (ordem alfabética)");
        System.out.println("4. Por Prioridade (Alta -> Baixa)");
        int criterio = entrada.lerIntEntre("Critério: ", 1, 4);

        System.out.println("1. Crescente");
        System.out.println("2. Decrescente");
        boolean crescente = entrada.lerIntEntre("Ordem: ", 1, 2) == 1;

        agenda.ordenar(criterio, crescente);
        System.out.println("Agenda ordenada com sucesso!");
        agenda.listarJogos();
    }

    private static void menuBuscas() {
        System.out.println("\n1. Buscar por rival");
        System.out.println("2. Filtrar por campeonato");
        System.out.println("3. Filtrar por período");
        System.out.println("4. Buscar por data (busca binária)");
        int opcao = entrada.lerIntEntre("Opção: ", 1, 4);

        switch (opcao) {
            case 1:
                String rival = entrada.lerTexto("Rival (ou parte do nome)", null);
                AgendaJogos.exibir(agenda.buscarPorRival(rival), "RESULTADO DA BUSCA");
                break;
            case 2:
                String camp = entrada.lerTexto("Campeonato (ou parte do nome)", null);
                AgendaJogos.exibir(agenda.filtrarPorCampeonato(camp), "JOGOS DO CAMPEONATO");
                break;
            case 3:
                LocalDate inicio = entrada.lerData("Data inicial (dd/mm/aaaa)", null);
                LocalDate fim = entrada.lerData("Data final (dd/mm/aaaa)", null);
                if (fim.isBefore(inicio)) {
                    System.out.println("A data final não pode ser anterior à inicial.");
                } else {
                    AgendaJogos.exibir(agenda.filtrarPorPeriodo(inicio, fim), "JOGOS NO PERÍODO");
                }
                break;
            case 4:
                LocalDate data = entrada.lerData("Data (dd/mm/aaaa)", null);
                AgendaJogos.exibir(agenda.buscarPorData(data), "JOGOS NA DATA");
                break;
            default:
                break;
        }
    }

    private static void mostrarProximoJogo() {
        Jogo proximo = agenda.proximoJogo();
        if (proximo == null) {
            System.out.println("Não há próximos jogos na agenda.");
            return;
        }
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), proximo.getDataJogo());
        System.out.println("\nPróximo jogo:");
        System.out.println(proximo);
        if (dias == 0) {
            System.out.println("É HOJE!");
        } else if (dias == 1) {
            System.out.println("Falta 1 dia.");
        } else {
            System.out.println("Faltam " + dias + " dias.");
        }
    }

    private static void mostrarCustos() {
        if (agenda.isVazia()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        System.out.printf("Custo total de todos os ingressos da agenda: R$ %.2f%n",
                agenda.custoTotal(agenda.getJogos()));

        if (entrada.lerSimNao("Deseja ver o custo de um campeonato específico? (s/n): ")) {
            String camp = entrada.lerTexto("Campeonato (ou parte do nome)", null);
            List<Jogo> doCampeonato = agenda.filtrarPorCampeonato(camp);
            if (doCampeonato.isEmpty()) {
                System.out.println("Nenhum jogo encontrado para esse campeonato.");
            } else {
                System.out.printf("Custo dos %d jogo(s) de \"%s\": R$ %.2f%n",
                        doCampeonato.size(), camp, agenda.custoTotal(doCampeonato));
            }
        }
    }

    private static void registrarPlacar() {
        if (agenda.isVazia()) {
            System.out.println("A agenda de jogos está vazia.");
            return;
        }
        agenda.listarJogos();
        int id = entrada.lerInt("Digite o ID do jogo: ");
        Jogo jogo = agenda.buscarPorId(id);
        if (jogo == null) {
            System.out.println("Jogo com ID " + id + " não encontrado.");
            return;
        }
        if (jogo.getDataJogo().isAfter(LocalDate.now())) {
            System.out.println("Esse jogo ainda não aconteceu, não dá para registrar o placar.");
            return;
        }
        int golsGremio = entrada.lerGols("Gols do Grêmio");
        int golsRival = entrada.lerGols("Gols do " + jogo.getRival());
        jogo.registrarPlacar(golsGremio, golsRival);
        System.out.println("Placar registrado: " + jogo.getResultado() + "!");
    }

    // ---------- Mexer no elenco ----------

    private static void menuElenco() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- ELENCO ---");
            System.out.println("1. Listar elenco");
            System.out.println("2. Listar por posição");
            System.out.println("3. Ordenar elenco (Merge Sort)");
            System.out.println("4. Adicionar jogador");
            System.out.println("5. Remover jogador");
            System.out.println("0. Voltar");
            opcao = entrada.lerInt("Opção: ");

            switch (opcao) {
                case 1:
                    elenco.listar();
                    break;
                case 2:
                    String posicao = entrada.lerTexto("Posição (ex: Zagueiro, Meio)", null);
                    Elenco.exibir(elenco.filtrarPorPosicao(posicao), "JOGADORES - " + posicao.toUpperCase());
                    break;
                case 3:
                    System.out.println("1. Por nome  2. Por número da camisa  3. Por posição");
                    int criterio = entrada.lerIntEntre("Critério: ", 1, 3);
                    System.out.println("1. Crescente  2. Decrescente");
                    boolean crescente = entrada.lerIntEntre("Ordem: ", 1, 2) == 1;
                    elenco.ordenar(criterio, crescente);
                    elenco.listar();
                    break;
                case 4:
                    adicionarJogador();
                    break;
                case 5:
                    elenco.listar();
                    int id = entrada.lerInt("Digite o ID do jogador a ser removido: ");
                    System.out.println(elenco.remover(id)
                            ? "Jogador removido do elenco!"
                            : "Jogador com ID " + id + " não encontrado.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void adicionarJogador() {
        String nome = entrada.lerTexto("Nome do jogador", null);
        String posicao = entrada.lerTexto("Posição", null);
        int numero = entrada.lerIntEntre("Número da camisa (1-99): ", 1, 99);
        if (elenco.numeroEmUso(numero)) {
            System.out.println("Esse número de camisa já está em uso.");
            return;
        }
        elenco.adicionar(new Jogador(elenco.gerarId(), nome, posicao, numero));
        System.out.println("Jogador adicionado ao elenco!");
    }
}
