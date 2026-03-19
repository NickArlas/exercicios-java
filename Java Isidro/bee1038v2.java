import java.util.Scanner;

public class bee1038v2{
    public static void main(String args[]){

        Scanner teclado = new Scanner(System.in);

        int cod = teclado.nextInt();
        int qnt = teclado.nextInt();

        switch (cod){
            case 1:
            double total = qnt * 4.00;
            System.out.println(String.format("Total: R$ %.2f", total));
            break;

            case 2:
            total = qnt * 4.50;
            System.out.println(String.format("Total: R$ %.2f", total));
            break;

            case 3:
            total = qnt * 5.00;
            System.out.println(String.format("Total: R$ %.2f", total));
            break;

            case 4:
            total = qnt * 2.00;
            System.out.println(String.format("Total: R$ %.2f", total));
            break;

            case 5:
            total = qnt * 1.50;
            System.out.println(String.format("Total: R$ %.2f", total));
            break;

        }
    }
}