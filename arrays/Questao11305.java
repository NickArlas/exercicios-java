import java.util.Arrays;
import java.util.Scanner;
public class Questao11305 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
	
	int[] arrayUm = {1,2,3,4,5,6,7,8,9};
	
	int[] arrayDois = {9,1,2,3};
	
	
	int[] resultado = uniaoDeArrays(arrayUm, arrayDois);
	
    System.out.println("Array unido: " + Arrays.toString(resultado));

	
	teclado.close();
}
 
 
 public static int[] uniaoDeArrays (int arrayUm[], int arrayDois[]) {
	 int[] arrayTres = new int [13];
	 
	 for(int cont = 0; cont < arrayUm.length; cont++) {
		 arrayTres[cont] = arrayUm[cont];
	 }
	 
	 for(int cont = 0; cont < arrayDois.length; cont++) {
		 arrayTres[arrayUm.length + cont] = arrayDois[cont];
	 }
	 
	 
	 
	 return arrayTres;
	 
	 
 }
}
