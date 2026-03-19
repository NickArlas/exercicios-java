import java.util.Scanner;

public class main{
    public static void main( String args []){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o n1: ");
        int n1 = teclado.nextInt();
        double resultado = somar_inversa(n1);


        System.out.println(resultado);

        
        teclado.close();
    }

    public static double somar_inversa(int n1){

        double soma = 0.0;
        for(int cont = 1; cont <= n1; cont++){
            soma = soma + 1.0/cont;
        }
        return soma;
    }
    
}