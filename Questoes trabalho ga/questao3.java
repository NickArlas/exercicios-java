import java.util.Scanner;

public class questao3{
    public static void main( String args []){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o numero: ");
        int n1 = teclado.nextInt();
        


        digitos(n1);
        
        teclado.close();
    }

    public static void digitos (int n1){

        int contador = 0;
        int soma = 0;

        for(int cont = 1; cont <= n1 ; cont++){
            contador = contador* 10 + 3;
            soma += contador;
        }

        System.out.println(String.format("A soma da sequencia de numeros compostos por 3, indo até %d é de : %d", n1, soma));
    
            


    }

    
}