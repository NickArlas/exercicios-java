public class Competicao {
    private String nome;
    private Data data;

    public Competicao(String nome, Data data) {
        this.nome = nome;
        this.data = data;
    }

    public String getNome() { return nome; }
    public Data getData() { return data; }

    public void imprimeData() {
        System.out.print("Data da competição: ");
        data.imprimeData();
    }
}