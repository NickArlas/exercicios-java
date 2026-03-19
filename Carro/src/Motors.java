
public class Motors {
	public static void main(String[] args) {
		Carro c1, c2;
		
		c1 = new Carro();
		c2 = new Carro();		
		
		c1.ano = 2022;
		c1.cor = "Vermelho";
		c1.modelo = "12CILINDRI";
		c1.km = 0;
		c1.marca = "Ferrari";
		c1.preço = 7900000;
		
		c2.ano = 2023;
		c2.cor = "Branca";
		c2.modelo = "Cayenne";
		c2.km = 0;
		c2.marca = "Porsche";
		c2.preço = 3900000;
		
		
		c1.exibirAnunico();
		c1.simularSeguro(1);
		
		
		c2.exibirAnunico();
		c2.simularSeguro(2);
	}
}
