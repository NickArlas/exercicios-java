package provaGA;
import java.util.Scanner;

public class provaGA {
	public static void main(String args[]) {
		Scanner teclado = new Scanner(System.in);
		int qntJr=0, qntPl=0, qntSr=0, qntEsp=0;
		int opcao;
		
		do {
			
			System.out.println("Menu");
			System.out.println("1 – Adicionar dev. Jr. – Valor hora: R$ 30");
			System.out.println("2 – Adicionar dev. Pl. – Valor hora: R$ 50");
			System.out.println("3 – Adicionar dev. Sr. – Valor hora: R$ 70");
			System.out.println("4 – Adicionar dev. Esp. – Valor hora: R$ 100");
			System.out.println("5 – Fazer orçamento");
			System.out.println("9 – Sair");
			opcao = teclado.nextInt();
			switch(opcao) {
			
			case 1:
				qntJr = InsereDev(teclado, "Junior" );
				break;
			case 2:
				qntPl = InsereDev(teclado, "Pleno" );
				break;
			case 3:
				qntSr = InsereDev(teclado, "Senior" );
				break;
			case 4:
				qntEsp = InsereDev(teclado, "Especialista" );
				break;
			case 5:
				if(qntJr + qntPl + qntSr + qntEsp ==0) {
					System.out.println("Infelizmente, não é possivel fazer um orçamento sem antes ter adicionado ao menos um desenvolvedor");
				}else {
					calculaOrcamento(qntJr, qntPl, qntSr,qntEsp);
				}
				break;
			case 9:
				System.out.println("A FakeIT agrade sua visita!");
				break;
			
			default:
				System.out.println("Opção inválida. Tente novamente");
				
			}
		
		}while(opcao != 9);
	}
	
	public static int InsereDev(Scanner teclado, String tipo) {
		
		System.out.println("Digite quantos Devs " + tipo + " Você quer");
		int num = teclado.nextInt();
		return num;
	}
	
	public static void calculaOrcamento(int qntJr, int qntSr,int qntPl,int qntEsp) {
		int junior = qntJr * 30 * 160;
		int pleno = qntPl * 50 * 160;
		int senior = qntSr * 70 * 160;
		int especialista = qntEsp * 100 * 160;
		int totalM = junior + pleno + senior + especialista;
		
		int juniorL = qntJr * 45 * 160;
		int plenoL = qntPl * 75 * 160;
		int seniorL = qntSr * 140 * 160;
		int especialistaL = qntEsp * 250 * 160;
		int totalL = juniorL + plenoL + seniorL + especialistaL;
		int lucroE = totalL - totalM;
		
		System.out.println("Seu Gasto mensal será de: " + totalM);
		System.out.println("Total de lucro da empresa FakeIT será de: " + lucroE);
	}
}
