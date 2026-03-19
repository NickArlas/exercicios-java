
public class Carro {
	private int quantPortas;
	private String marca;
	private boolean eletrico;
	
	public Carro(int quantPortas, String marca, boolean eletrico) {
		this.quantPortas = quantPortas;
		this.marca = marca;
		this.eletrico = eletrico;
	}
	
	public int getQuantPortas() {
		return quantPortas;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public boolean isEletrico() {
		return eletrico;
	}
	
	public void setQuantPortas(int quantPortas) {
		this.quantPortas = quantPortas;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public void setEletrico(boolean eletrico) {
		this.eletrico = eletrico;
	}
}









