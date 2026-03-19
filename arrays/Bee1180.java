package beecrowd;

import java.util.Scanner;

public class Bee1180{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int X = teclado.nextInt();
	int[] valores = new int [X];
	int menor = 99999999;
	int posicao = 0;
	 
	 
	 for(int cont = 0 ; cont < valores.length ; cont++) {
		valores[cont] = teclado.nextInt();
		if( valores[cont] < menor) {
			menor = valores[cont];
			posicao = cont;
		}
		
		
	 }
	 
	 System.out.println("Menor valor: "  + menor);
	 System.out.println("Posicao: " + posicao );
	 
	 
	 
	
	teclado.close();
}
}