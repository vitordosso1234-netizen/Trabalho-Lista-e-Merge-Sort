public enum Prioridade {
    ALTA(1, "Alta"),
    MEDIA(2, "Média"),
    BAIXA(3, "Baixa");

    private final int peso;
    private final String descricao;

    Prioridade(int peso, String descricao) {
        this.peso = peso;
        this.descricao = descricao;
    }

    // Quanto menor o peso, mais importante (usado na ordenação)
    public int getPeso() {
        return peso;
    }

    public static Prioridade deCodigo(int codigo) {
        for (Prioridade p : values()) {
            if (p.peso == codigo) {
                return p;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
