package beecrowd;
import java.util.Scanner;
public class Bee1075 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 
	 
	 
	 for(int cont = 1 ; cont <= 10000 ; cont++) {
		
		if(cont % n1 == 2) {
			System.out.println(cont);
		}
		 
	 }
	
	teclado.close();
}
}