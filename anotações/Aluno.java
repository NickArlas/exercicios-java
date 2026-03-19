public class Aluno {
	private String nome, matricula;
	private int idade;
	
	public Aluno(String nome, String matricula, int idade){
		this.nome = nome;
		this.matricula = matricula;
		this.idade = idade;
	}
	
	/**Métodos: VISIBILIDADE TIPO_RETORNO NOME(PARÂMETROS) **/
	//GET
	public String getNome() {
		return nome;
	}
	
	public String getMatricula() {
		return matricula;
	}
	
	public int getIdade() {
		return idade;
	}
	
	//SET
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	
	public void realizarMatricula() {
		String mensagem = "Realizando matrícula..."; 
		System.out.println(mensagem);
	}
	
	public void imprimeInformacoes() {
		System.out.println("Nome: "+nome);
		System.out.println("Matrícula: "+matricula);
		System.out.println("Idade: "+idade);
	}
}
