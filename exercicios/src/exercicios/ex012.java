package exercicios;

public class ex012 {
 public static void main (String[] args) {
	 int num = 123;
	 
	 
	 
	 System.out.println( inverterNumero(num));
}
 
 public static int inverterNumero(int num) {
	 
	 int unidade = num % 10;
	 int dezena = (num/10) % 10;
	 int centena = num / 100;
	 
	 
	 
	 
	 return unidade * 100 + dezena * 10 + centena;
 }
 
}

