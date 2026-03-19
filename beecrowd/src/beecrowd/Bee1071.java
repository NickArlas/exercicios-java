package beecrowd;
import java.util.Scanner;
public class Bee1071 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	 int n1 = teclado.nextInt();
	 int n2 = teclado.nextInt();
	 
	int inicio = Math.min(n1, n2);
	int fim = Math.max(n1, n2); 
	int impar = 0;
	int soma = 0;
	 
	 for(int cont = inicio + 1  ; cont < fim ; cont++) {
		 
	 impar = cont;
		 if(impar % 2 != 0 ) {
			 
			 soma = soma + impar;
		 } 
		 
	 }
	 System.out.println(soma);
	
	teclado.close();
}
}