import java.util.Scanner;

public class bee1064{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
        double media = 0;
        int nPositivos = 0;
        for(int contador =1; contador <=6; contador++){
            double valor = teclado.nextDouble();
            if(valor > 0){
            media = media + valor;
            nPositivos++;
            
            }
            
        }
        System.out.println(String.format("%d valores positivos", nPositivos));
        System.out.println(String.format("%.1f",media/nPositivos));

        teclado.close();
    }
}
