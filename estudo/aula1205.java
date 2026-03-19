import java.util.Scanner;

public class aula1205 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] Alturas = new double[7];
        
        
        for(int pos = 0; pos < Alturas.length; pos++){
            Alturas[pos] = teclado.nextDouble();
        }
        
        double resultado = mediaAltura(Alturas);
        System.out.println(String.format("A média das alturas contidas nesse Array é : %.2f",resultado));
        
        teclado.close();
        
    	
    }
    
    public static double mediaAltura(double[] Alturas){
        double soma = 0.0;
        for(int pos = 0 ; pos < Alturas.length; pos++){
            soma = soma + Alturas[pos];
        }
        double media = soma / 7;
        return media;
    }
    
}
