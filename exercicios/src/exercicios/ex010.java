package exercicios;

public class ex010 {
 public static void main (String[] args) {
	 int n1 = 5;
	 
	 
	 System.out.println(fatorial(n1));
}
 
 public static int fatorial(int n1) {
	 
	 int resultado = 1;
	 for(int i = n1 ; i >= 1; i--) 
		resultado *= i;
	 
	 
	 
	 
	 return resultado;
 }
 
}

