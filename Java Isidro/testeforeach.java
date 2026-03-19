import java.util.Scanner;

public class testeforeach{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
    
        
        double A[] = new double[10];
        
        for (int i = 0; i < A.length ; i++){
            
            A[i] = teclado.nextDouble();
            
        }
        
        for (double elemtento : A){
            
            System.out.println("Elemento do vetor = " + elemtento);
            
        }


        
        teclado.close();
    }
}
