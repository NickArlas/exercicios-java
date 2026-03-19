import java.util.Scanner;

public class bee1021{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        
        
        double valorI = teclado.nextDouble();
        
        int valor = (int)valorI / 100;
        
        System.out.println("NOTAS: ");

        System.out.println(String.format("%d nota (s) de R$ 100.00", valor));
        valorI = valorI % 100.0;
        
        valor = (int)valorI / 50;
        System.out.println(String.format("%d nota (s) de R$ 50.00", valor));

        valorI = valorI % 50.0;
        
        valor = (int)valorI / 20;
        System.out.println(String.format("%d nota (s) de R$ 20.00", valor));

        valorI = valorI % 20.0;
        
        valor = (int)valorI / 10;
        System.out.println(String.format("%d nota (s) de R$ 10.00", valor));

        valorI = valorI % 10.0;
        
        valor = (int)valorI / 5;
        System.out.println(String.format("%d nota (s) de R$ 5.00", valor));


        valorI = valorI % 5.0;
        
        valor = (int)valorI / 2;
        System.out.println(String.format("%d nota (s) de R$ 2.00", valor));

        System.out.println("MOEDAS: ");


        valorI = valorI * 100.0;
        
        valor = (int)valorI / 100;
        System.out.println(String.format("%d moeda (s) de R$ 1.00", valor));

        valorI = valorI % 100.0;
        
        valor = (int)valorI / 50;
        System.out.println(String.format("%d moeda (s) de R$ 0.50", valor));

        valorI = valorI % 50.0;
        
        valor = (int)valorI / 25;
        System.out.println(String.format("%d moeda (s) de R$ 0.25", valor));


        valorI = valorI % 25.0;
        
        valor = (int)valorI / 10;
        System.out.println(String.format("%d moeda (s) de R$ 0.10", valor));

        valorI = valorI % 10.0;
        
        valor = (int)valorI / 5;
        System.out.println(String.format("%d moeda (s) de R$ 0.05", valor));


        valorI = valorI % 5.0;
        
        valor = (int)valorI / 1;
        System.out.println(String.format("%d moeda (s) de R$ 0.01", valor));


        teclado.close();
        }
        }