import java.util.Scanner;

public class PrincipalLivro {
	    public static void main(String[] args) {
	    	Scanner scan = new Scanner(System.in);
	    	
	    	System.out.println("Informe o titulo do livro: ");
	    	String titulo = scan.nextLine();
	    	System.out.println("Informe o autor do livro: ");	
	    	String autor = scan.nextLine();

	    	
			Livro livro1 = new Livro(titulo, autor);
			
			
			
			System.out.println("Informe o titulo do livro: ");
	    	 titulo = scan.nextLine();
	    	System.out.println("Informe o autor do livro: ");	
	    	 autor = scan.nextLine();

	    	
			Livro livro2 = new Livro(titulo, autor);
			System.out.println("Livro 1 - " + livro1);
			System.out.println("Livro 2 - " + livro2);

			scan.close();
		}
}
