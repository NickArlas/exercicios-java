package exercicios;

public class ex011 {
 public static void main (String[] args) {
	 int[] numeros = {1,2,3,4,5};
	 
	 
	 
	 System.out.println( somaArray(numeros));
}
 
 public static int somaArray(int[] numeros) {
	 
	 int resultado = 0;
	 for(int i = 0 ; i < numeros.length; i++) 
		resultado += numeros[i];
	 
	 
	 
	 
	 return resultado;
 }
 
}

