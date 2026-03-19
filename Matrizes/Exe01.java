package aulas;

public class Exe01 {
    public static void main(String[] args) {

        int[][] matriz = {
            {1,  2,  3,  4,  5},
            {6,  7,  8,  9,  10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20},
            {21, 22, 23, 24, 25}
        };

        calculaMatriz(matriz);
    }

    public static void calculaMatriz(int[][] matriz) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;

        int quantidadeImpares = 0;
        int[] somaColunas = new int[colunas];
        int[] somaLinhas = new int[linhas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                int valor = matriz[i][j];

                if (valor % 2 != 0) {
                    quantidadeImpares++;
                }

                somaColunas[j] += valor;
                somaLinhas[i] += valor;
            }
        }

        System.out.println("Quantidade de números ímpares: " + quantidadeImpares);

        System.out.println("Soma dos valores por coluna:");
        for (int j = 0; j < colunas; j++) {
            System.out.println("Coluna " + j + ": " + somaColunas[j]);
        }

        System.out.println("Soma dos valores por linha:");
        for (int i = 0; i < linhas; i++) {
            System.out.println("Linha " + i + ": " + somaLinhas[i]);
        }
    }
}
