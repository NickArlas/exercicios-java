public class Peixe {
    private String nome;
    private Cor cor;
    private String raca;

    // Construtor
    public Peixe(String nome, Cor cor, String raca) {
        this.nome = nome;
        this.cor = cor;
        this.raca = raca;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public Cor getCor() {
        return cor;
    }

    public String getRaca() {
        return raca;
    }

    // toString
    @Override
    public String toString() {
        return "Peixe: " + nome + " | Raça: " + raca + " | Cor: " + cor.toString();
    }
}
