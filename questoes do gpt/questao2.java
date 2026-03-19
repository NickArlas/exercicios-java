import java.util.Scanner;
public class questao2{
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um numero inteiro :");
        int n1 = teclado.nextInt();

        System.out.println("Digite outro numero inteiro :");
        int n2 = teclado.nextInt();


        soma(n1,n2);
        teclado.close();

    }

    public static void soma( int n1, int n2){

            int fim = Math.min(n1,n2);
            int escolhido = Math.max(n1, n2);
            int fixo = escolhido;
            


        for(int cont = 1; cont < fim; cont++ ){
            
            escolhido = escolhido + fixo;
        }

        System.out.println(escolhido);
    }
}