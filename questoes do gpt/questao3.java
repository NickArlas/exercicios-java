import java.util.Scanner;
public class questao3{
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um numero inteiro :");
        int n1 = teclado.nextInt();
        fatorial(n1);


        
        teclado.close();

    }

    public static void fatorial(int n1) {
    int resultado = 1;

    for (int cont = 1; cont <= n1; cont++) {
        resultado = resultado * cont;
    }

    System.out.println("Fatorial de " + n1 + " é: " + resultado);
}

}