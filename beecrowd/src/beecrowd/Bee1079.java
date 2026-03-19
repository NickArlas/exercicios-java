package beecrowd;
import java.util.Scanner;
public class Bee1079 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int fim = teclado.nextInt();
	 
	 
	 
	 for(int cont = 1 ; cont <= fim ; cont++) {
		double n1= teclado.nextDouble();
		double n2= teclado.nextDouble();
		double n3= teclado.nextDouble();
		double media = ((n1 * 2) + (n2 * 3) + (n3 * 5)) / 10;
		System.out.println(String.format("%.1f", media));
		
		 
	 }
	
	teclado.close();
}
}