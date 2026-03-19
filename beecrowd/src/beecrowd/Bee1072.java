package beecrowd;
import java.util.Scanner;
public class Bee1072 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 
	 int in = 0;
	 int out = 0;
	 
	 for(int cont = 1 ; cont <= n1 ; cont++) {
		 int x = teclado.nextInt();
		 
		 if(x <= 20 && x >= 10) {
			 in++;
		 } else {
			 out++;
		 }
		 
	 }
	 System.out.println(in + " in");
	 System.out.println(out + " out");
	
	teclado.close();
}
}