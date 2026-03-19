public class Aquario {
    private double tamanho;
    private Peixe[] peixes;

    // Construtor sem parâmetros
    public Aquario() {
        this.tamanho = -1;
        this.peixes = new Peixe[3];
    }

    // Construtor com todos os atributos
    public Aquario(double tamanho, Peixe p1, Peixe p2, Peixe p3) {
        this.tamanho = tamanho;
        this.peixes = new Peixe[3];
        this.peixes[0] = p1;
        this.peixes[1] = p2;
        this.peixes[2] = p3;
    }

    // Construtor com 1 peixe
    public Aquario(double tamanho, Peixe p1) {
        this.tamanho = tamanho;
        this.peixes = new Peixe[3];
        this.peixes[0] = p1;
    }

    // Construtor com 2 peixes
    public Aquario(double tamanho, Peixe p1, Peixe p2) {
        this.tamanho = tamanho;
        this.peixes = new Peixe[3];
        this.peixes[0] = p1;
        this.peixes[1] = p2;
    }

    // Getters
    public double getTamanho() {
        return tamanho;
    }

    public Peixe[] getPeixes() {
        return peixes;
    }

    // toString
    @Override
    public String toString() {
        String info = "Aquário de " + tamanho + "m² com peixes: \n";
        for (Peixe p : peixes) {
            if (p != null) {
                info += "- " + p.toString() + "\n";
            }
        }
        return info;
    }

    // Verifica se o tamanho é suficiente
    public boolean tamanhoSuficiente() {
        int qtdPeixes = 0;
        for (Peixe p : peixes) {
            if (p != null) {
                qtdPeixes++;
            }
        }
        return tamanho >= qtdPeixes * 3;
    }

    // Imprime as cores dos peixes
    public void imprimeCores() {
        System.out.println("Cores dos peixes no aquário:");
        for (Peixe p : peixes) {
            if (p != null) {
                System.out.println(p.getCor());
            }
        }
    }
}
