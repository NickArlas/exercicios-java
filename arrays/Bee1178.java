package beecrowd;

import java.util.Scanner;

public class Bee1178{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	Double X = teclado.nextDouble();
	
	Double [] valor = new Double [100];
	 valor[0] = X;
	 
	 
	 
	 for(int cont = 1 ; cont < 100 ; cont++) {
		valor[cont] = valor[(cont - 1)] / 2 ;
		
		
		
	 }
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		 
		 System.out.println(String.format("N["+ cont +"] = %.4f", valor[cont]));
	 }
	
	 
	
	teclado.close();
}
}