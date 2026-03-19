import java.util.Scanner;

public class trab2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[8];
        
        
        for(int pos = 0; pos < numeros.length; pos++){
            numeros[pos] = teclado.nextInt();
        }
        
        
        checaImpar(numeros);
        teclado.close();
        
        
    }
    
    public static void checaImpar(int[] numeros){
        int impar = 0;
        for(int pos = 0; pos < numeros.length; pos++){
            if(numeros[pos] % 2 != 0){
                impar++;
            }
        }
        System.out.println(impar);
    }
    
}
