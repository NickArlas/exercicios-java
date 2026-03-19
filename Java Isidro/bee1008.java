import java.util.Scanner;

public class bee1008{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();
        int h = teclado.nextInt();
        double v = teclado.nextDouble();

        System.out.println(String.format("NUMBER = %d", n));

        System.out.println(String.format("SALARY = U$ %.2f",(h*v)));


        teclado.close();
    }
}