
public class Principal {
	public static void main(String[] args) {
		Aluno a1 = new Aluno("Mateus", "98755", 22);
		a1.imprimeInformacoes();
		a1.setIdade(25);
		a1.imprimeInformacoes();
		System.out.println("--> Matrícula: "+a1.getMatricula());
		
		Aluno a2 = new Aluno("Pedro", "87467", 37);
		a2.imprimeInformacoes();
		
		Carro c = new Carro(4, "BYD", true);
		c.setEletrico(false);
		
		//IMPRIMIR --> "O carro X é elétrico" OU "O carro X não é elétrico"
		if(c.isEletrico())
			System.out.println("O carro "+c.getMarca()+" é elétrico");
		else
			System.out.println("O carro "+c.getMarca()+" não é elétrico");
		
		System.out.println(c.isEletrico() ? "O carro "+c.getMarca()+" é elétrico" : "O carro "+c.getMarca()+" não é elétrico");
		System.out.println("O carro "+c.getMarca()+ (c.isEletrico() ? "" : " não ") + "é elétrico");
	}
}









