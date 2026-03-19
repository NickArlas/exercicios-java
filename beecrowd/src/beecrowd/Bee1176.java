package beecrowd;

import java.util.Scanner;

public class Bee1176{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int X = teclado.nextInt();
	int Y = 0;
	 long [] valor = new long [61];
	 valor[0] = 0;
	 valor[1] = 1;
	 
	 
	 
	 for(int cont = 2 ; cont <= 60 ; cont++) {
		valor[cont] = (valor[cont - 1]) + (valor[cont-2]);
		
		
		
	 }
	 
	 for(int cont = 0 ; cont <= X ; cont++) {
		 Y = teclado.nextInt();
		 System.out.println("Fib["+ Y +"] = " + valor[Y]);
	 }
	
	 
	
	teclado.close();
}
}