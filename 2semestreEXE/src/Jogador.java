
public class Jogador {
		private String nome, posicao;
		private int numeroCamisa;
		
		public Jogador (String nome,int numeroCamisa, String posicao) {
			this.nome = nome;
			this.numeroCamisa = numeroCamisa;
			this.posicao = posicao;
			
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public int getNumeroCamisa() {
			return numeroCamisa;
		}

		public void setNumeroCamisa(int numeroCamisa) {
			this.numeroCamisa = numeroCamisa;
		}
		
		public boolean ehAtacante() {
			if(posicao.equalsIgnoreCase("atacante")) {
				return true;
			}
			
			return  false;
		}
}
