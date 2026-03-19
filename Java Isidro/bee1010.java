import java.util.Scanner;

public class bee1010{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        
        int c = teclado.nextInt();
        int n = teclado.nextInt();
        double valor = teclado.nextDouble();
        

        int c2 = teclado.nextInt();
        int n2 = teclado.nextInt();
        double valor2 = teclado.nextDouble();

        double total2 = n2 * valor2;
        double total = n * valor;
        


        System.out.println(String.format("VALOR A PAGAR: R$ %.2f",(total + total2)));


        teclado.close();
    }
}