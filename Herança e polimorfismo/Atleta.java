public class Atleta {
    private String nome;
    private int idade;

    public Atleta(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }

    public void imprimeInfo() {
        System.out.println("Nome do atleta: " + nome);
        System.out.println("Idade: " + idade + " anos");
    }
}