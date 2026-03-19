public class aluno {
    private String nome;
    private String matricula;
    private double notaTrabalho;
    private double notaProva;

    // Construtor
    public aluno(String nome, String matricula, double notaTrabalho, double notaProva) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaTrabalho = notaTrabalho;
        this.notaProva = notaProva;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getNotaTrabalho() {
        return notaTrabalho;
    }

    public double getNotaProva() {
        return notaProva;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setNotaTrabalho(double notaTrabalho) {
        this.notaTrabalho = notaTrabalho;
    }

    public void setNotaProva(double notaProva) {
        this.notaProva = notaProva;
    }

    // Método para calcular a média final
    public double calculaMediaFinal() {
        return (notaTrabalho * 0.33) + (notaProva * 0.67);
    }

    // Método para imprimir as informações do aluno
    public void imprimeInfo() {
        System.out.println("----- Informações do Aluno -----");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota do Trabalho: " + notaTrabalho);
        System.out.println("Nota da Prova: " + notaProva);
        System.out.printf("Média Final: %.2f\n", calculaMediaFinal());
        System.out.println("--------------------------------");
    }
}
