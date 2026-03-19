import java.util.Scanner;

public class bee1073{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
        int N = teclado.nextInt();
        int valor = 0;
        
    


        for(int contador = 1; contador <=N; contador++){
            
            
            if(contador % 2 == 1){
            continue;
            }
            else if (contador % 2 == 0){
                valor += 2;
                
            }
                System.out.println(String.format("%d^2 = %d", valor, (int)Math.pow(valor, 2)));
        }
            
        teclado.close();
    }
}
