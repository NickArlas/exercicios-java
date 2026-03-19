import java.util.Scanner;
public class Exe2 {
public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
	
	int [] [] M = { {1,2,3,4}, 
			           {5,6,7,8},
			           {9,10,11,12}, 
			           {13,14,15,16},
			          
			
	                      };
	
	
	System.out.println("Digite um numero :");
	int numero = teclado.nextInt();
	
	System.out.println(String.format("O numero %d se encontra na matriz ? %b", numero, exe2_procuraNumero(M, numero) ));
	
	
	
	
	teclado.close();
}

public static boolean exe2_procuraNumero(int [] [] M, int numero){
			boolean resultado = false;
	
			for(int i = 0; i < M.length; i++) {					
				
				for(int j = 0; j < M[0].length; j++) {
					if(M[i][j] == numero) {
						resultado = true;
						break;
					} 
				}
	
			}	
			
			return resultado;
	}
	
	
	
}

