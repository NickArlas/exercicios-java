package beecrowd;

import java.util.Scanner;

public class Bee1181 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int L = sc.nextInt();
        sc.nextLine(); 

      
        char T = sc.next().charAt(0);

       
        double[][] M = new double[12][12];

       
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                M[i][j] = sc.nextDouble();
            }
        }

       
        double soma = 0.0;
        for (int j = 0; j < 12; j++) {
            soma += M[L][j];
        }

      
        if (T == 'M') {
            soma /= 12.0;
        }

        
        System.out.printf("%.1f\n", soma);
        
        sc.close();
    }
}
