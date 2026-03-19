import java.util.Scanner;

public class bee1011{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        
        double r = teclado.nextDouble();

        double volume = (4.0/3) * 3.14159 * Math.pow(r,3);
        
        



        System.out.println(String.format("VOLUME = %.3f", volume));


        teclado.close();
    }
}