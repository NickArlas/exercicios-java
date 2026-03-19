public class Pessoa {

    private String nomePessoa;
    private Telesena[] listaTelesenas;
    private double valorGanho;

    public String getNomePessoa() {
        return nomePessoa;
    }

    public void setNomePessoa(String nomePessoa) {
        this.nomePessoa = nomePessoa;
    }

    public Telesena[] getListaTelesenas() {
        return listaTelesenas;
    }

    public void setListaTelesenas(Telesena[] listaTelesenas) {
        this.listaTelesenas = listaTelesenas;
    }

    public double getValorGanho() {
        return valorGanho;
    }

    public void setValorGanho(double valorGanho) {
        this.valorGanho = valorGanho;
    }
}
