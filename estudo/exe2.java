import java.util.HashSet;
import java.util.Scanner;
public class exe2 {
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
	
	verificaNomesRepetidos(nomes);
	
	
	teclado.close();
}
 
public static void verificaNomesRepetidos(String nomes[]) {
	  HashSet<String> Repetidos =new HashSet <>();
	  HashSet<String> Unicos =new HashSet <>();
	  
	  
	  for(String nome : nomes){
	  if(!Unicos.add(nome)){
	      Repetidos.add(nome);
           }
      }
      
      if(Repetidos.isEmpty()){
          System.out.println("Nenhum nome repetido foi encontrado.");
      }else{
          for(String nome: Repetidos){
              System.out.println(nome);
          }
      }
	  
}
 
}
