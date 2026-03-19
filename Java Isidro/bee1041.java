import java.util.Scanner;

public class bee1041{
    public static void main(String args[]){

        Scanner teclado = new Scanner(System.in);

        double valorx = teclado.nextDouble();
        double valory = teclado.nextDouble();
        
        if (valorx > 0 && valory > 0){
            System.out.println(String.format("Q1"));
        }
        else if (valorx > 0 && valory < 0){
            System.out.println(String.format("Q4"));
        }

        else if (valorx < 0 && valory < 0){
            System.out.println(String.format("Q3"));
        }
        else if (valorx < 0 && valory > 0){
            System.out.println(String.format("Q2"));
        }
        else if (valorx == 0.0 && valory == 0.0){
            System.out.println("Origem");
        }
        else if (valorx == 0.0 && valory != 0.0){
            System.out.println("Eixo Y");
        }
        else if (valorx != 0.0 && valory == 0.0){
            System.out.println("Eixo X");
        }
        


        
        teclado.close();

    }
}