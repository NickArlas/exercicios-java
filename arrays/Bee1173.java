package beecrowd;

import java.util.Scanner;

public class Bee1173{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int [] valor = new int [10];
	 
	 valor[0] = teclado.nextInt();
	 
	 for(int cont = 0 ; cont <= 8 ; cont++) {
		valor[cont+1] = valor[cont] * 2;
		
		
		
	 }
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		 System.out.println("N["+ cont +"] = " + valor[cont]);
	 }
	 
	 
	
	teclado.close();
}
}