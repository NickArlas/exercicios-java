import java.util.Scanner;

public class bee1037{
    public static void main(String args[]){

        Scanner teclado = new Scanner(System.in);

        double valor = teclado.nextDouble();
        
        if (valor >= 0 && valor <= 25){
            System.out.println(String.format("Intervalo[0,25]"));
        }
        else if (valor >= 25 && valor <= 50){
            System.out.println(String.format("Intervalo (25,50]"));
        }

        else if (valor >= 50.01 && valor <= 75){
            System.out.println(String.format("Intervalo (50,75]"));
        }
        else if (valor >= 75.01 && valor <= 100){
            System.out.println(String.format("Intervalo (75,100]"));
        }
        else {
            System.out.println("Fora de intervalo");
        }
        
        teclado.close();

    }
}