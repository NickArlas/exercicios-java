import java.util.Scanner;

public class questao2{
    public static void main( String args []){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o numero: ");
        int n1 = teclado.nextInt();
        int quantidade = digitos(n1);
        System.out.println(String.format("O seu %d é composto por %d digitos", n1, quantidade));


        
        teclado.close();
    }

    public static int digitos (int n1){

        int contador = 0;
        
        while(n1>0){
        n1 = n1 / 10;
        contador++;
        
        } 
        return contador;
    
            


    }

    
}