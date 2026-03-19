import java.util.Scanner;

public class aula1205 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] Alturas = new double[7];

        
        for (int cont = 0; cont < Alturas.length; cont++) {
            System.out.print("Digite a altura  da pessoa " + (cont + 1) + ": ");
            Alturas[cont] = teclado.nextDouble();
        }

        System.out.println(String.format("A média das alturas contidas nesse Array é : %.2f",mediaAltura(Alturas)));

        teclado.close();
    }
    
    
    public static double mediaAltura(double Alturas[]) {
    	double soma = 0;
    	
    	for(int cont = 0; cont < Alturas.length; cont++) {
    		soma += Alturas[cont];
    	}
    	
    	return soma / 7;
    	
    }
    
}
