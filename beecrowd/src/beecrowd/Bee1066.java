package beecrowd;
import java.util.Scanner;
public class Bee1066 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	int numero[];
	numero = new int [5];
	int par = 0;
	int impar = 0;
	int positivo = 0;
	int negativo = 0;
	
	for(int cont = 0 ; cont < 5 ; cont++) {
		numero[cont] = teclado.nextInt();
		
		if(numero[cont] % 2 == 0) {
			par++;
		}
		if(numero[cont] % 2 != 0) {
			impar++;
		}
		
		if(numero[cont] > 0) {
			positivo++;
		}
		if(numero[cont] < 0) {
			negativo++;
		}
		
	 }

	System.out.println(par + " valor(es) par(es)");
	System.out.println(impar + " valor(es) impar(es)");
	System.out.println(positivo + " valor(es) positivo(s)");
	System.out.println(negativo + " valor(es) negativo(s)");
	
	teclado.close();
}
}