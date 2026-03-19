package exercicios;

public class ex6 {
 public static void main (String[] args) {
	 int num = 51;
	
	 
	 System.out.println(ehPar(num)); 
}
 
 public static boolean ehPar(int num) {
	 boolean resposta = false;
	 
	 if(num % 2 == 0) {
		 resposta = true;
	 }
	 
	 return resposta;
 }
 
}

