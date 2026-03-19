package beecrowd;
import java.util.Scanner;
public class Bee1065 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int n1 = teclado.nextInt();
	int n2 = teclado.nextInt();
	int n3 = teclado.nextInt();
	int n4 = teclado.nextInt();
	int n5 = teclado.nextInt();
	int contagem = 0;
	
	if(n1 % 2 == 0 ) {
		contagem++;
		
	} if(n2 % 2 == 0 ) {
		contagem++;
	} if(n3 % 2 == 0 ) {
		contagem++;
	} if(n4 % 2 == 0 ) {
		contagem++;
	} if(n5 % 2 == 0 ) {
		contagem++;
	}
	
	System.out.println(contagem + " valores pares");
	
	teclado.close();
}
}
