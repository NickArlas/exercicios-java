
public class Equipe {
	private String nomeEquipe, esporte;
	private Jogador[] jogadores;
	
	public Equipe (String nomeEquipe, String esporte) {
		this.esporte = esporte;
		this.nomeEquipe = nomeEquipe;
		this.jogadores = new Jogador[11];
	}

	public String getNomeEquipe() {
		return nomeEquipe;
	}

	public void setNomeEquipe(String nomeEquipe) {
		this.nomeEquipe = nomeEquipe;
	}

	public String getEsporte() {
		return esporte;
	}

	public void setEsporte(String esporte) {
		this.esporte = esporte;
	}
	
	
	public void contratarJogador(Jogador jogador) {
		for(int i = 0; i < jogadores.length; i++) {
			if(jogadores[i] == null) {
				jogadores[i] = jogador;
				break;
			}
		}
	}
	
	public String[] listarAtacantes() {
		int contador = 0;
		int j = 0;
		
		
		for(int i = 0; i < jogadores.length; i++) {
			if(jogadores[i] != null &&jogadores[i].ehAtacante()) {
				contador++;
			}
	}
		
		String[] atacantes = new String [contador];
		
		for(int i = 0; i < jogadores.length; i++) {
			if(jogadores[i] != null &&jogadores[i].ehAtacante()) {
				atacantes[j] = jogadores[i].getNome();
				j++;
			}
				
			}
		
		return atacantes;
	}
	
}
