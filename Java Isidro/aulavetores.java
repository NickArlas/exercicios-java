import java.util.Scanner;

public class aulavetores{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
    
        
        double notas[];
        notas = new double[5];
        
        for (int pos = 0; pos < 5 ; pos++){
            System.out.println("Digite a nota do aluno " + pos);
            notas[pos] = teclado.nextDouble();
        }

        for(int pos = 0; pos < 5 ; pos++){
            System.out.println("a nota do aluno " + pos + " é = " + notas[pos]);
        }
        
            
        teclado.close();
    }
}
