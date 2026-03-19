package pratica;
import java.util.Scanner;
public class Questao3 {
 public static void main(String args []) {
	 Scanner teclado = new Scanner(System.in);
	 
	 int n1 = teclado.nextInt();
	 soma(n1);
	 teclado.close();
 }
 
 public static void soma(int num) {
	 int qnt = 0;
	 int soma = 0;
	 for(int cont = 1 ; cont <= num ; cont++) {
		 qnt = qnt * 10 + 3;
		 soma = soma + qnt;
		 
	 }
	 System.out.println(soma);
 }
}
