import java.util.Scanner;

public class exe2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int [8];

        
        for (int cont = 0; cont < numeros.length; cont++) {
            System.out.print("Digite o numero " + (cont + 1) + ": ");
            numeros[cont] = teclado.nextInt();
        }

        checaImpar(numeros);

        teclado.close();
    }
    
    
    public static void checaImpar(int numeros[]) {
    	int impar = 0;
    	
    	for(int cont = 0; cont < numeros.length; cont++) {
    		if (numeros[cont] % 2 != 0) {
    			impar++;
    		}
    	}
    	
    	System.out.println("A quantidade de números impares contido nesse array é : " + impar);
    	
    }
    
}
