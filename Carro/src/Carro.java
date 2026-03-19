
public class Carro {

	
	String marca;
	String modelo;
	int ano;
	String cor;
	double preço;
	int km;
	
	
	void exibirAnunico() {
		System.out.println("Anunio do carro: ");
		System.out.println(marca + " - " + modelo + " ("+ano+") ");
		System.out.println("Cor: " + cor + " Km : " + km + " Preço : R$: " + preço);
		System.out.println();
	}
	
	void simularSeguro(int perfil) {
		if(perfil == 0) {
			System.out.println("Perfl: Idoso - 1.5%");
			System.out.println("R$ " +preço*0.015);
		}else if(perfil == 1) {
			System.out.println("Perfl: Adulto - 2.5%");
			System.out.println("R$ " +preço*0.025);
		} else if(perfil == 2) {
			System.out.println("Perfl: Jovem - 14%");
			System.out.println("R$ " +preço*0.14);
		} else {
			System.out.println("Não temos esse perfil");
		}
	}
}
