package beecrowd;
import java.util.Scanner;
public class Bee1078 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 
	 
	 
	 for(int cont = 1 ; cont <= 10 ; cont++) {
		int conta = n1 * cont;
		System.out.println(cont + " x " + n1 + " = "  + conta);
		 
	 }
	
	teclado.close();
}
}