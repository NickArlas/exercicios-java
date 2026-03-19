import java.util.Scanner;
public class main{
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um numero inteiro :");
        int n1 = teclado.nextInt();


        pares(n1);
        teclado.close();

    }

    public static void pares( int n1){

        for(int cont = 2; cont <= n1; cont+=2 ){
            if(cont % 2 == 1){
                continue;

            }
            else{
                System.out.println(cont);
            }
        }
    }
}