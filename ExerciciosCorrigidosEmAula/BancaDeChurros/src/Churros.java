public class Churros {
    private String sabor;
    private double preco;

    // Construtor 1 - padrão
    public Churros() {
        this.sabor = "Desconhecido";
        this.preco = 0.0;
    }

    // Construtor 2 - apenas sabor
    public Churros(String sabor) {
        this.sabor = sabor;
        this.preco = 5.0; // preço padrão
    }

    // Construtor 3 - sabor e preço
    public Churros(String sabor, double preco) {
        this.sabor = sabor;
        this.preco = preco;
    }

    // Getters e Setters
    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    // toString
    @Override
    public String toString() {
        return "Churros de " + sabor + " - R$ " + preco;
    }
}
