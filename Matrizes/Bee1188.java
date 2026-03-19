package beecrowd;

import java.util.Scanner;

public class Bee1188 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char O = sc.next().charAt(0);  // 'S' ou 'M'

        double[][] M = new double[12][12];

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                M[i][j] = sc.nextDouble();
            }
        }

        double soma = 0.0;
        int contador = 0;

        for (int i = 7; i <= 11; i++) {
            for (int j = 12 - i; j <= i - 1; j++) {
                soma += M[i][j];
                contador++;
            }
        }

        if (O == 'M') {
            soma /= contador;
        }

        System.out.printf("%.1f\n", soma);

        sc.close();
    }
}
