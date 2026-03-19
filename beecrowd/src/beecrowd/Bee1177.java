package beecrowd;

import java.util.Scanner;

public class Bee1177{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int X = teclado.nextInt();
	
	int [] valor = new int [1000];
	 
	 
	 
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		valor[cont] = cont % X;
		
		
		
	 }
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		 
		 System.out.println("N["+ cont +"] = " + valor[cont]);
	 }
	
	 
	
	teclado.close();
}
}