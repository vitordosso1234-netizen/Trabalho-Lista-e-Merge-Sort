import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Centraliza a leitura e os dados digitados pelo usuário.
 * Quando "atual" não é null (modo edição), apertar Enter mantém o valor atual.
 */
public class Entrada {
    private final Scanner scanner;

    public Entrada(Scanner scanner) {
        this.scanner = scanner;
    }

    private String lerLinha(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String montarPrompt(String rotulo, Object atual) {
        return atual == null ? rotulo + ": " : rotulo + " [" + atual + "] (Enter mantém): ";
    }

    public int lerInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(lerLinha(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    public int lerIntEntre(String prompt, int min, int max) {
        while (true) {
            int valor = lerInt(prompt);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Digite um valor entre " + min + " e " + max + ".");
        }
    }

    public String lerTexto(String rotulo, String atual) {
        while (true) {
            String texto = lerLinha(montarPrompt(rotulo, atual));
            if (!texto.isEmpty()) {
                return texto;
            }
            if (atual != null) {
                return atual;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    public LocalDate lerData(String rotulo, LocalDate atual) {
        String atualTexto = atual == null ? null : atual.format(Jogo.FORMATO_DATA);
        while (true) {
            String texto = lerLinha(montarPrompt(rotulo, atualTexto));
            if (texto.isEmpty() && atual != null) {
                return atual;
            }
            try {
                return LocalDate.parse(texto, Jogo.FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida! Use dd/mm/aaaa com uma data que exista.");
            }
        }
    }

    public double lerPreco(String rotulo, Double atual) {
        String atualTexto = atual == null ? null : String.format("%.2f", atual);
        while (true) {
            String texto = lerLinha(montarPrompt(rotulo, atualTexto));
            if (texto.isEmpty() && atual != null) {
                return atual;
            }
            try {
                double preco = Double.parseDouble(texto.replace(',', '.'));
                if (preco >= 0) {
                    return preco;
                }
                System.out.println("O preço não pode ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número.");
            }
        }
    }

    public Prioridade lerPrioridade(Prioridade atual) {
        String rotulo = "Prioridade (1-Alta, 2-Média, 3-Baixa)";
        while (true) {
            String texto = lerLinha(montarPrompt(rotulo, atual));
            if (texto.isEmpty() && atual != null) {
                return atual;
            }
            try {
                Prioridade p = Prioridade.deCodigo(Integer.parseInt(texto));
                if (p != null) {
                    return p;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            System.out.println("Digite 1, 2 ou 3.");
        }
    }

    /** Retorna true se o Grêmio joga em casa. */
    public boolean lerMandante(Boolean atual) {
        String atualTexto = atual == null ? null : (atual ? "Casa" : "Fora");
        String rotulo = "Mando de campo (1-Casa, 2-Fora)";
        while (true) {
            String texto = lerLinha(montarPrompt(rotulo, atualTexto));
            if (texto.isEmpty() && atual != null) {
                return atual;
            }
            if (texto.equals("1")) return true;
            if (texto.equals("2")) return false;
            System.out.println("Digite 1 ou 2.");
        }
    }

    public boolean lerSimNao(String prompt) {
        while (true) {
            String texto = lerLinha(prompt).toLowerCase();
            if (texto.equals("s") || texto.equals("sim")) return true;
            if (texto.equals("n") || texto.equals("nao") || texto.equals("não")) return false;
            System.out.println("Responda com s ou n.");
        }
    }

    public int lerGols(String rotulo) {
        while (true) {
            int gols = lerInt(rotulo + ": ");
            if (gols >= 0) {
                return gols;
            }
            System.out.println("O número de gols não pode ser negativo.");
        }
    }
}
