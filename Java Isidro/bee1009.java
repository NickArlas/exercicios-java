import java.util.Scanner;

public class bee1009{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        String nome = teclado.nextLine();
        double s = teclado.nextDouble();
        double v = teclado.nextDouble();
        double TOTAL = s + (v*0.15);

        System.out.println(String.format("TOTAL = R$ %.2f",TOTAL));


        teclado.close();
    }
}