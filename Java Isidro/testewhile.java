import java.util.Scanner;

public class testewhile{
    public static void main(String args[]){

        Scanner teclado = new Scanner(System.in);

        int valor = teclado.nextInt();
        int contador = 1;
        
        while (contador <= 10){
            int resultado = valor * contador;
            System.out.println(String.format("O resultado de %d x %d = %d", valor, contador, resultado));
            contador = contador + 1;
        }

        
        teclado.close();

    }
}