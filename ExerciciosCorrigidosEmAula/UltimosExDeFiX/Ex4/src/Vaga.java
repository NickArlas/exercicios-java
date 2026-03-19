public class Vaga {
    private int id;
    private Carro carroEstacionado;

    public Vaga(int id) {
        this.id = id;
        this.carroEstacionado = null;
    }

    public Carro getCarroEstacionado() {
        return carroEstacionado;
    }

    public void setCarroEstacionado(Carro carroEstacionado) {
        this.carroEstacionado = carroEstacionado;
    }

    public boolean isLivre() {
        return carroEstacionado == null;
    }

    public int getId() {
        return id;
    }
}
