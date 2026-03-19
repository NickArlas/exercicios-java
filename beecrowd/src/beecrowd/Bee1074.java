package beecrowd;
import java.util.Scanner;
public class Bee1074 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 
	 
	 
	 for(int cont = 1 ; cont <= n1 ; cont++) {
		 int x = teclado.nextInt();
		 
		 if(x > 0 & x % 2 == 0) {
			System.out.println("EVEN POSITIVE");
		 } else if(x > 0 & x % 2 != 0) {
			 System.out.println("ODD POSITIVE");
		 } else if (x < 0 & x % 2 == 0 ) {
			 System.out.println("EVEN NEGATIVE");
		 } else if (x < 0 & x % 2 != 0) {
			 System.out.println("ODD NEGATIVE");
		 } else {
                System.out.println("NULL");
		 }
		 
	 }
	
	teclado.close();
}
}