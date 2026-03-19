package beecrowd;

import java.util.Scanner;

public class Bee1185 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
      
      char T = sc.next().charAt(0);

       
        double[][] M = new double[12][12];

       
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                M[i][j] = sc.nextDouble();
            }
        }

       
        double soma = 0.0;
        int contador = 0;
       
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
              if(i + j < 11) {
            	  soma += M[i][j];
            	  contador++;
              }
            }
        }
      
        if (T == 'M') {
            soma /= contador;
        }

        
        System.out.printf("%.1f\n", soma);
        
        sc.close();
    }
}
