public class Carro {
    private String marca;
    private String modelo;
    private String placa;
    private boolean eletrico;

    public Carro(String marca, String modelo, String placa, boolean eletrico) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.eletrico = eletrico;
    }

    public String getPlaca() {
        return placa;
    }

    public boolean isEletrico() {
        return eletrico;
    }

    @Override
    public String toString() {
        return marca + "/" + modelo + " (Placa: " + placa + ")";
    }
}
