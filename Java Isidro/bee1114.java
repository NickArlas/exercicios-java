import java.util.Scanner;

public class bee1114{
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
        int senhaC = 2002;
        int senhaT = 0;
        

        while (senhaT != senhaC){
            senhaT = teclado.nextInt();
            if ( senhaT == senhaC){
            System.out.println("Acesso Permitido");
        }
        else if (senhaT != senhaC){
            System.out.println("Senha Invalida");
        }
            
        
    }
    teclado.close();
}
}
