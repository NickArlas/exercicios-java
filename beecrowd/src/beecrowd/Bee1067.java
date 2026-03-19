package beecrowd;
import java.util.Scanner;
public class Bee1067 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 int impar = 0;
	 for(int cont = 1 ; cont <= n1 ; cont++) {
		 
		 impar = cont;
		 if(impar % 2 != 0) {
			 System.out.println(impar);
		 } 
	 }
	
	teclado.close();
}
}