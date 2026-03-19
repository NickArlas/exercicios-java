public class Main {
    public static void main(String[] args) {
        // Criando um aluno com nome, matrícula, nota do trabalho e da prova
        aluno aluno1 = new aluno("Maria Souza", "20251234", 8.0, 7.5);

        // Imprimindo todas as informações do aluno
        aluno1.imprimeInfo();

        // Alterando a nota do trabalho usando o setter
        aluno1.setNotaTrabalho(9.0);
        System.out.println("\nApós alteração da nota do trabalho:");

        // Imprimindo novamente com a nota alterada
        aluno1.imprimeInfo();
    }
}
