import java.util.Scanner;
public class Exe1 {
public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
	
	double [] [] M = { {10, 9.5, 8.4}, 
			           {9.1 ,5.9, 6.4},
			           {7.7,8,3.4}, 
			           {0,7.3,2.6},
			           {8.1,10,8.8}
			
	                      };
	
	
	String [] nomes = {"Fulano", "Beltrano", "Ciclano", "Luciano", "Juliano"};
	
	exe1_mediaAlunos(M, nomes);
	
	
	teclado.close();
}

public static void exe1_mediaAlunos(double [] [] M, String [] nomes) {
	
			for(int i = 0; i < M.length; i++) {
				
								
				double nota = 0;
				for(int j = 0; j < M[0].length; j++) {
					nota += M[i][j]; 
				}
				if(nota >= 6) {
				System.out.println(nomes[i] + "- Média: " + (nota / 3) + " Aprovado");
			} else {
				System.out.println(nomes[i] + "- Média: " + (nota / 3) + " Reprovado");
			}
	
			}			
	}
	
	
	
}

