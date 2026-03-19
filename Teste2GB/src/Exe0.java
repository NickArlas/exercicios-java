public class Exe0 {

    public static void main(String[] args) {
        int[][] matriz = {
            { 1, 2, 3, 4, 5 },
            { 6, 7, 8, 9, 10 },
            { 11, 12, 13, 14, 15 },
            { 16, 17, 18, 19, 20 }
        };

        exe0_ampulheta(matriz);
    }

    public static void exe0_ampulheta(int[][] matriz) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;

        for (int j = 0; j < colunas; j++) {
            System.out.print(matriz[0][j] + " ");
        }
        System.out.println();

        for (int i = 1; i < linhas - 1; i++) {
            if (colunas % 2 == 1) {
                int meio = colunas / 2;
                System.out.println(matriz[i][meio]);
            } else {
                int meio1 = (colunas / 2) - 1;
                int meio2 = colunas / 2;
                System.out.println(matriz[i][meio1] + " " + matriz[i][meio2]);
            }
        }

        for (int j = 0; j < colunas; j++) {
            System.out.print(matriz[linhas - 1][j] + " ");
        }
        System.out.println();
    }
}
