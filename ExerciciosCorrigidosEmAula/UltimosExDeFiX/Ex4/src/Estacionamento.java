public class Estacionamento {
    private Vaga[] vagas;

    public Estacionamento(int totalVagas) {
        this.vagas = new Vaga[totalVagas];
        for (int i = 0; i < totalVagas; i++) {
            vagas[i] = new Vaga(i + 1);
        }
    }

    public Vaga estacionar(Carro c) {
        for (Vaga vaga : vagas) {
            if (vaga.isLivre()) {
                vaga.setCarroEstacionado(c);
                return vaga;
            }
        }
        return null;
    }

    public Vaga liberarVaga(Carro c) {
        for (Vaga vaga : vagas) {
            if (!vaga.isLivre() && vaga.getCarroEstacionado().getPlaca().equals(c.getPlaca())) {
                vaga.setCarroEstacionado(null);
                return vaga;
            }
        }
        return null;
    }

    public int quantidadeDeVagasOcupadas() {
        int contador = 0;
        for (Vaga vaga : vagas) {
            if (!vaga.isLivre()) contador++;
        }
        return contador;
    }

    public int quantidadeDeCarrosEletricosEstacionados() {
        int contador = 0;
        for (Vaga vaga : vagas) {
            if (!vaga.isLivre() && vaga.getCarroEstacionado().isEletrico()) contador++;
        }
        return contador;
    }

    public void listarVagasDisponiveis() {
        System.out.println("Vagas disponíveis:");
        for (Vaga vaga : vagas) {
            if (vaga.isLivre()) {
                System.out.println("Vaga " + vaga.getId());
            }
        }
    }
}
