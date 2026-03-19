package pratica;
import java.util.Scanner;


public class EX1 {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int[] a1 = {1,2,3,4};
	int[] a2 = {5,6,7,8};
	
	
	
	int resultado = produtoEscalar(a1,a2);
	
	System.out.println("resultado: " + resultado);
	
	
	
	
	
	teclado.close();
	
}

public static int produtoEscalar(int [] a1, int [] a2) {
	int soma = 0;
	
	
	for(int pos = 0; pos < 4 ; pos++) {
		soma += a1[pos] * a2[pos];
	}
	
	return soma;
}

}
