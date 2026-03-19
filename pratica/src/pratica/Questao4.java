package pratica;
import java.util.Scanner;
public class Questao4 {
 public static void main(String args []) {
	 Scanner teclado = new Scanner(System.in);
	 
	 int n1 = teclado.nextInt();
	 
	 System.out.println(somar_inversa(n1));
	 teclado.close();
 }
 
 public static double somar_inversa(double n) {
	 double resultado = 0;
	 
	 for(int cont = 1; cont <= n ; cont++) {
		 double soma = 1.0/cont;
		 resultado = resultado + soma;
		 
	 }
	 
	 
	 return resultado;
 }
}
