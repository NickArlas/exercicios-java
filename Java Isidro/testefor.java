import java.util.Scanner;

public class testefor{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        int numero = teclado.nextInt();
        for (int contador = 1; contador <= 10; contador = contador + 1){
            int resultado = numero * contador;
            System.out.println(String.format("seu resultado é %d", resultado));
        }

        teclado.close();
    }
}