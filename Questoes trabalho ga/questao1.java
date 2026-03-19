import java.util.Scanner;

public class questao1{
    public static void main( String args []){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o n1: ");
        int n1 = teclado.nextInt();

        System.out.println("Digite o n2: ");
        int n2 = teclado.nextInt();

        primos(n1, n2);
        teclado.close();
    }

    public static void primos (int n1, int n2){

        int inicio = Math.min(n1, n2);
        int fim = Math.max(n1, n2);
        
        for (int cond = inicio; cond <= fim; cond ++){
            boolean primo = true;
            if(cond < 2){
                primo = false;
            } else {
                for (int p = 2; p < cond; p++){
                    if(cond % p == 0){
                        primo = false;
                    
                    }
                }
            }
            
            if (primo){
                System.out.println(String.format("%d", cond));
            }
        
        }
            


    }

    
}