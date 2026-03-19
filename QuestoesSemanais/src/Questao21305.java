
import java.util.Scanner;
public class Questao21305 {
 public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
	
	String[] nomes;
	
	System.out.println("Quantos nomes você quer no Array ?");
	int numero = teclado.nextInt();
	
	nomes = new String [numero];
	
	for(int cont = 0; cont < nomes.length; cont++) {
		System.out.println("Digite o " + (cont+1) + " nome: ");
		nomes[cont] = teclado.next();
	}
	
	
	teclado.close();
}
 
public static void verificaNomesRepetidos(String nomes[]) {
	  boolean encontrouRepetido = false;

      System.out.println("Nomes repetidos:");

      for (int i = 0; i < nomes.length; i++) {
          for (int j = i + 1; j < nomes.length; j++) {
              if (nomes[i].equals(nomes[j])) {
                 
                  boolean jaImpresso = false;
                  for (int k = 0; k < i; k++) {
                      if (nomes[i].equals(nomes[k])) {
                          jaImpresso = true;
                          break;
                      }
                  }
                  if (!jaImpresso) {
                      System.out.println(nomes[i]);
                      encontrouRepetido = true;
                  }
              }
          }
      }

      if (!encontrouRepetido) {
          System.out.println("Nenhum nome repetido foi encontrado.");
      }
}
 
}
