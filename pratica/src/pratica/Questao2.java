package pratica;
import java.util.Scanner;
public class Questao2 {
 public static void main(String args []) {
	 Scanner teclado = new Scanner(System.in);
	 
	 int n1 = teclado.nextInt();
	 
	 System.out.println( main2(n1));
	 teclado.close();
 }
 
 public static int main2(int num) {
	 int qnt = 0;
	 
	 while ( num > 0) {
		 num = num / 10;
		 qnt++;
	 }
	 
	 
	 return qnt;
 }
}
