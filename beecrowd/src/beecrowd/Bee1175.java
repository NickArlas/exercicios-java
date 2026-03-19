package beecrowd;

import java.util.Scanner;

public class Bee1175{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int [] valor = new int [20];
	 
	 
	 
	 for(int cont = 19 ; cont >= 0 ; cont--) {
		valor[cont] = teclado.nextInt();
		
		
		
	 }
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		 System.out.println("N["+ cont +"] = " + valor[cont]);
	 }
	 
	 
	
	teclado.close();
}
}