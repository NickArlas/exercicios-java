package beecrowd;
import java.util.Scanner;
public class Bee1172{
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int [] valor = new int [10];
	 
	 
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		valor[cont] = teclado.nextInt();
		if(valor[cont] <= 0) {
			valor[cont] = 1;
		}
		
		
		
	 }
	 
	 for(int cont = 0 ; cont < valor.length ; cont++) {
		 System.out.println("X["+cont+"] = " + valor[cont]);
	 }
	 
	 
	
	teclado.close();
}
}