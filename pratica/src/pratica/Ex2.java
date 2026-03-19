package pratica;
import java.util.Scanner;


public class Ex2 {
public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	System.out.println("Digite a quantidade");
	int N = teclado.nextInt();
	String[] Strings = new String [N];
	teclado.nextLine();
	for(int pos = 0; pos < N; pos++) {
		System.out.println("Escreva as Strings: ");
		Strings[pos] = teclado.nextLine();
	}
	
	
	
	 verificaMaiorSentenca(Strings);
	
	
	
	
	
	
	
	teclado.close();
	
}

public static void verificaMaiorSentenca(String [] Strings) {
	int maior = 0;
	String maiorString = "";
	
	for(int i = 0; i < Strings.length; i++) {
		for(int j = 0; j < Strings[i].length(); j++) {
			if(Strings[i].length() > maior) {
				maior = Strings[i].length();
				maiorString = Strings[i];
			}
		}
	}
		System.out.println("A maior sentença é " + maiorString + " ,e possui " + maior + " caracteres");
}

}
