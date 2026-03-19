public class Corredor extends Atleta {
    private double peso;
    private Competicao competicao;

    public Corredor(String nome, int idade, double peso, Competicao competicao) {
        super(nome, idade);
        this.peso = peso;
        this.competicao = competicao;
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public Competicao getCompeticao() { return competicao; }

    public void imprimeCompeticao() {
        System.out.println("Competição: " + competicao.getNome());
        competicao.imprimeData();
    }

    @Override
    public void imprimeInfo() {
        System.out.println("Nome do atleta: " + getNome());
        System.out.println("Idade: " + getIdade() + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("--- Informações da competição ---");
        imprimeCompeticao();
    }
}