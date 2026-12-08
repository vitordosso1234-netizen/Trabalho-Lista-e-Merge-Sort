public class Jogador {
    private final int id;
    private final String nome;
    private final String posicao;
    private final int numeroCamisa;

    public Jogador(int id, String nome, String posicao, int numeroCamisa) {
        this.id = id;
        this.nome = nome;
        this.posicao = posicao;
        this.numeroCamisa = numeroCamisa;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getPosicao() { return posicao; }
    public int getNumeroCamisa() { return numeroCamisa; }

    @Override
    public String toString() {
        return String.format("ID: %2d | Camisa: %2d | Nome: %-20s | Posição: %s",
                id, numeroCamisa, nome, posicao);
    }
}
