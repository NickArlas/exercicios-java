import java.util.Scanner;

public class bee1038{
    public static void main(String arsgs []){
        Scanner teclado = new Scanner(System.in);

        int cod = teclado.nextInt();
        int qnt = teclado.nextInt();

        

        if (cod == 1){
            double Total = 4.00 * qnt;
            System.out.println(String.format("Total: R$ %.2f", Total));
        }
        else if (cod == 2){
            double Total = 4.50 * qnt;
            System.out.println(String.format("Total: R$ %.2f", Total));
        }
        else if (cod == 3){
            double Total = 5.00 * qnt;
            System.out.println(String.format("Total: R$ %.2f", Total));
        }
        else if (cod == 4){
            double Total = 2.00 * qnt;
            System.out.println(String.format("Total: R$ %.2f", Total));
        }
        else if (cod == 5){
            double Total = 1.50 * qnt;
            System.out.println(String.format("Total: R$ %.2f", Total));
        }
        else{
            System.out.println("Digite um código válido.");
        }


        teclado.close();
    }
}