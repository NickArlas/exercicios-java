package pratica;
import java.util.Scanner;

public class Pratica {
	public static void main(String args [] ) {
		Scanner teclado = new Scanner(System.in);
		
		int n1 = teclado.nextInt();
		int n2 = teclado.nextInt();
		
		primos(n1,n2);
		
		teclado.close();
		
	}
	
	public static void primos (int primo, int primo1) {
		int inicio = Math.min(primo, primo1);
		int fim = Math.max(primo, primo1);
		
		
		for (int cont = inicio ; cont <= fim ; cont++) {
			boolean primos = true;
			if(cont < 2) {
				primos = false;
			}else {
				for(int j = 2; j < cont; j++) {
					if(cont % j == 0) {
						primos = false;
					}
				}
				if(primos) {
					System.out.println(cont);
				}
			}
			
		}
		
	}

}
