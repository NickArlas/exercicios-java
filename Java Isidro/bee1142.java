import java.util.Scanner;

public class bee1142{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
    
        int N = teclado.nextInt();
        int qnt = 1;
        for(int cont=1 ; cont <= N ; cont++ ){
            
            System.out.println(String.format("%d %d %d PUM", qnt, qnt+1, qnt+2));
            qnt +=4;
        }
        teclado.close();
    }
    
}

