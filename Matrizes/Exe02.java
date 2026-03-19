package aulas;
import java.util.Scanner;
import java.util.Arrays;

public class Exe02{
 public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    
    double [] [] matriz = {{1,2, 2,4, 3,3, 10,1},
    					{4,2, 5,4, 6,3, 11,1}, 
    					{7,2, 8,4, 9,3, 12,1} };
    
    
    for(double diagonal : calculaMatriz(matriz)) {
    	System.out.println(diagonal);
    }
    
   
    
    teclado.close();
}
 
 
 public static double[] calculaMatriz(double[][]matriz) {
	 double[] matrizresposta = new double [4];

	 for(int i = 0; i < matriz.length; i++) {
		 for(int j = 4; j <= 0; j--) {
			 
			 matrizresposta[i] = matriz[i][j];

	                  
             }
	     }
	 
	 return matrizresposta;
 } 
} 
	 
