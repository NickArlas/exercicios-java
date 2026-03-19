package pratica;
import java.util.Scanner;


public class Ex0 {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	int[] a1 = new int [5];
	int[] a2 = new int [5];
	
	for(int pos = 0; pos < 5; pos++) {
	System.out.println("Array1");
	a1[pos] = teclado.nextInt();
	System.out.println("Array2");
	a2[pos] = teclado.nextInt();
	
	}
	
	
	boolean resultado = verificaIgualdade(a1,a2);
	
	System.out.println("Os arrays são iguais? " + resultado);
	
	
	
	
	
	teclado.close();
	
}

public static boolean verificaIgualdade(int [] a1, int [] a2) {
	boolean resultado = true;
	
	
	for(int pos = 0; pos < 5; pos++) {
		if(a1[pos] != a2 [pos]) 
			resultado = false;
		
		
	}
	return resultado;
}

}
