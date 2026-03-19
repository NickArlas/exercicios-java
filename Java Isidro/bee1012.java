import java.util.Scanner;

public class bee1012{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        
        double A = teclado.nextDouble();
        double B = teclado.nextDouble();
        double C = teclado.nextDouble();
        
        

        System.out.println(String.format("TRIANGULO: %.3f", (A*C)/2));
        System.out.println(String.format("CIRCULO: %.3f", 3.14159* Math.pow(C,2)));
        System.out.println(String.format("TRAPEZIO: %.3f", (A+B)*C/2));
        System.out.println(String.format("QUADRADO: %.3f", Math.pow(B,2)));
        System.out.println(String.format("RETANGULO: %.3f", A*B));



        teclado.close();
    }
}