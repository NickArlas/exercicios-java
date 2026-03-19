import java.util.Scanner;

public class bee1017{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        
        int A = teclado.nextInt();
        int B = teclado.nextInt();
        double C = (A*B) / 12.0;
        
        

        System.out.println(String.format("%.3f",C));
        



        teclado.close();
        }
        }