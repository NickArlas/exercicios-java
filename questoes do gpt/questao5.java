import java.util.Scanner;

public class questao5{

    public static void main(String args []){
        Scanner teclado = new Scanner(System.in);

        int n1 = teclado.nextInt();

        abc(n1);
        teclado.close();
    }

    public static void abc(int n1){
            int primo = 0;
        for(int cont = 1; cont <= n1; cont++){
            
            
            if(cont % 2 != 0){
                primo += cont;
            }
        }
        System.out.println(primo);
    }
}
