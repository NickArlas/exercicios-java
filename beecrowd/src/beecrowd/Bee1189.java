package beecrowd;

import java.util.Scanner;

public class Bee1189 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

       
        char operacao = scanner.next().charAt(0);

        
        double[][] matriz = new double[12][12];

       
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matriz[i][j] = scanner.nextDouble();
            }
        }

        
        double somaAreaEsquerda = 0.0;
        int elementosNaArea = 0;

        for (int j_coluna = 0; j_coluna < 5; j_coluna++) { 
            for (int i_linha = j_coluna + 1; i_linha < 11 - j_coluna; i_linha++) { 
                somaAreaEsquerda += matriz[i_linha][j_coluna];
                elementosNaArea++;
            }
        }

        
        double resultado;
        if (operacao == 'S') {
            resultado = somaAreaEsquerda;
        } else {
           
            if (elementosNaArea > 0) {
                resultado = somaAreaEsquerda / elementosNaArea;
            } else {
                resultado = 0.0; 
            }
        }

       
        System.out.printf("%.1f\n", resultado);

        scanner.close();
    }
}